package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import utils.Driver;

import java.time.Duration;

public class Base {
    protected WebDriver driver;
    // protected access modifier is accessible anywhere in the package,
    // and only accessible to child classes outside the package.
    protected SoftAssert softAssert;

    // I have to initialize this driver before the `class` tag in the xml file.
    @BeforeClass(groups = {"Smoke"})
    public void setDriver(){
        driver = Driver.getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        softAssert = new SoftAssert();
    }

    @AfterTest(groups = {"Smoke"})
    public void tearDown(){
        driver.quit();
        softAssert.assertAll();
    }





}
