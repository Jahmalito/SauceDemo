package tests;


import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;

public class LoginPageTests extends Base{



    @Test(  testName = "TC-01",
            description = "Verify login functionality with valid credentials",
            groups = {"Smoke"})
    public void verifyValidLogin(){



        // Create an object for Login page
        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = new ProductsPage(driver);

        driver.get(ConfigReader.getProperty("url"));

        loginPage.usernameField.sendKeys(ConfigReader.getProperty("username"));
        loginPage.passwordField.sendKeys(ConfigReader.getProperty("password"));
        loginPage.loginBtn.click();

        Assert.assertTrue(productsPage.productsTitle.isDisplayed());
    }

    @Test(testName = "TC-02",
            description = "Verify login functionality with invalid credentials",
            groups = {"Smoke"})
    public void testInvalidLogin() {



        // Create an object for Login page
        LoginPage loginPage = new LoginPage(driver);

        driver.get(ConfigReader.getProperty("url"));
        loginPage.usernameField.sendKeys("invalid");
        loginPage.passwordField.sendKeys("secret_sauce");
        loginPage.loginBtn.click();

        Assert.assertTrue(loginPage.errorElement.isDisplayed());
        String expectedErrorMessage = "Epic sadface: Username and password do not match any user in this service";
        Assert.assertEquals(loginPage.errorElement.getText(),expectedErrorMessage);
        loginPage.closeErrorMessage.click();

        // -------------- SECOND TIME

        loginPage.usernameField.clear();
        loginPage.passwordField.clear();
        loginPage.usernameField.sendKeys("standard_user");
        loginPage.passwordField.sendKeys("secret_sauce1");
        loginPage.loginBtn.click();

        Assert.assertTrue(loginPage.errorElement.isDisplayed());
        Assert.assertEquals(loginPage.errorElement.getText(),expectedErrorMessage);
        loginPage.closeErrorMessage.click();

        loginPage.usernameField.clear();
        loginPage.passwordField.clear();

        // -------------- THIRD TIME

        loginPage.usernameField.sendKeys("ser");
        loginPage.passwordField.sendKeys("secret_sauce1");
        loginPage.loginBtn.click();

        Assert.assertTrue(loginPage.errorElement.isDisplayed());
        Assert.assertEquals(loginPage.errorElement.getText(),expectedErrorMessage);
        loginPage.closeErrorMessage.click();

    }









    @DataProvider(name = "invalidCredentials")
    public Object[][] getInvalidCreds(){
        Object[][] invCred = new Object[][]{
                {ConfigReader.getProperty("username"),"secret_sauce1"},
                {"incorrectusername",ConfigReader.getProperty("password")},
                {"incorrectusername","incorrectpassword"}
        };
        return invCred;
    }

    @Test(  testName = "TC-02-DP",
            description = "Verify login functionality with invalid credentials",
            groups = {"Smoke"},
            dataProvider = "invalidCredentials"
    )
    public void testInvalidLoginWDataProvider(String userName, String password) {




        // Create an object for Login page
        LoginPage loginPage = new LoginPage(driver);

        driver.get("https://www.saucedemo.com/");
        loginPage.usernameField.sendKeys(userName);
        loginPage.passwordField.sendKeys(password);
        loginPage.loginBtn.click();

        Assert.assertTrue(loginPage.errorElement.isDisplayed());
        String expectedErrorMessage = "Epic sadface: Username and password do not match any user in this service";
        Assert.assertEquals(loginPage.errorElement.getText(),expectedErrorMessage);
    }

    @DataProvider(name = "emptyCreds")
    public Object[][] getEmptyCreds(){
        Object[][] invCred = new Object[][]{
                {ConfigReader.getProperty("username"),""},
                {"",""},
                {"","incorrectpassword"}
        };
        return invCred;
    }

    @Test( testName = "TC-04",
            description = "Verify login functionality with no inputs",
            groups = {"Regression"},
            dataProvider = "emptyCreds"
    )
    public void testEmptyInputs(String username, String password){



        driver.get(ConfigReader.getProperty("url"));
        LoginPage loginPage = new LoginPage(driver);

        // send username and password and validate input,
        // If there is no username sent -> `Epic sadface: Username is required`
        // If there is no password -> `Epic sadface: Password is required`
        // If there is no username and no password -> `Epic sadface: Username is required`
        String expectedMessage;
        if(username.isEmpty()){
            loginPage.passwordField.sendKeys(password);
            expectedMessage = "Epic sadface: Username is required";
        }else{
            loginPage.usernameField.sendKeys(username);
            expectedMessage = "Epic sadface: Password is required";
        }
        loginPage.loginBtn.click();
        Assert.assertTrue(loginPage.errorElement.isDisplayed());
        Assert.assertEquals(loginPage.errorElement.getText(),expectedMessage);
    }










}
