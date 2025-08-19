package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Driver {
    private static WebDriver driver;
    // Since we don't want people to create an object out of this class
    private Driver(){
    }
    public static WebDriver getDriver(){
        // We should initialize the driver with correct browser and
        // we should initialize only if the driver is not initialized before
        // we only want to execute switch statement below if the driver
        // is not instantiated or session is empty
        if(driver == null  || ((RemoteWebDriver)driver).getSessionId() == null){
        switch (ConfigReader.getProperty("browser").toLowerCase()){
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "safari":
                driver = new SafariDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            default:
                driver = new ChromeDriver();
                break;
        }}

        return driver;
    }
    // Any time that we need a driver in this project we will use Driver.getDriver()


}
