package utils;

import org.openqa.selenium.WebDriver;
import pages.LoginPage;


public class SauceUtils {
    public static void loginToSauceDemo(WebDriver driver){

        // Create an object for Login page
        LoginPage loginPage = new LoginPage(driver);

        driver.get(ConfigReader.getProperty("url"));

        loginPage.usernameField.sendKeys(ConfigReader.getProperty("username"));
        loginPage.passwordField.sendKeys(ConfigReader.getProperty("password"));
        loginPage.loginBtn.click();
    }
}
