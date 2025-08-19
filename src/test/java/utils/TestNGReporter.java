package utils;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.devtools.v131.domstorage.model.Item;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.Base;

import java.io.File;

public class TestNGReporter implements ITestListener{
    private static ExtentReports extent;
    private static ExtentTest test;

    @Override
    public void onStart(ITestContext context){
        // To create an html report
        ExtentSparkReporter sparkReporter
                = new ExtentSparkReporter("test-output/SauceDemoReport.html");
        // If you want to change the theme of your report
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setReportName("Sauce Automation Report");
        sparkReporter.config().setDocumentTitle("Test Results");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Tester","YourName");
        extent.setSystemInfo("Environment","Stg");
        extent.setSystemInfo("Browser","Chrome");
    }

    @Override
    public void onTestStart(ITestResult result){
        test = extent.createTest(result.getMethod().getMethodName());
        test.info("Test Is Started.");
        test.info("Test Case ID: " + result.getTestName());
        test.info("Test Description: " + result.getMethod().getDescription());

    }

    @Override
    public void onTestFailure(ITestResult result){
        test.fail("Test Failed: " + result.getMethod().getMethodName());
        test.fail(result.getThrowable());
       // We would like to add the screen shot on the results
        String screenShotPath = "/" + takeScreenShot(result.getMethod().getMethodName());
        test.fail("Test failed check the screenshot above.").
                addScreenCaptureFromPath(screenShotPath);

    }

    @Override
    public void onTestSuccess(ITestResult result){
        test.pass("Test Passed: " + result.getMethod().getDescription());
        long executionTime = result.getEndMillis() - result.getStartMillis();
        test.info("Execution Time: " + executionTime);

    }

    @Override
    public void onFinish(ITestContext context){
        extent.flush();
    }

    public String takeScreenShot(String testName){
        TakesScreenshot ts = (TakesScreenshot) Driver.getDriver();
        File srcFile = ts.getScreenshotAs(OutputType.FILE);
        String destPath = "test-output/" + testName + ".png";
        File destFile = new File(destPath);

        // We are going to save the srcFile to the destination file
        try {
            FileUtils.copyFile(srcFile, destFile);
        }catch (Exception e){
            System.out.println("Failed to save screenshot");
        }
        return destPath;


    }





}
