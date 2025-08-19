package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    // To be able to use the page object model we have to use page factory
    public LoginPage(WebDriver driver){

        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "user-name")
    public WebElement usernameField;

    @FindBy(id = "password")
    public WebElement passwordField;

    @FindBy(id = "login-button")
    public WebElement loginBtn;

    @FindBy(xpath = "//h3[@data-test='error']")
    public WebElement errorElement;

    @FindBy(xpath = "//div[@class=\"login_logo\"]")
    public WebElement swagLabsHeader;

    @FindBy(xpath = "//button[@class=\"error-button\"]")
    public WebElement closeErrorMessage;

















}
