package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {

    public CheckOutPage(WebDriver driver) {
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "first-name")
    public WebElement firstNameField;

    @FindBy(id = "last-name")
    public WebElement lastNameField;

    @FindBy(id = "postal-code")
    public WebElement zipCodeField;

    @FindBy(xpath = "//h3[@data-test=\"error\"]")
    public WebElement errorMessage;

    @FindBy(id = "continue")
    public WebElement continueBtn;

    @FindBy(id = "finish")
    public WebElement finishBtn;

    @FindBy(id = "cancel")
    public WebElement cancelBtn;

    @FindBy(xpath = "//div[@class=\"summary_subtotal_label\"]")
    public WebElement itemPriceTotal;

    @FindBy(xpath = "//div[@class=\"summary_tax_label\"]")
    public WebElement taxElement;

    @FindBy(xpath = "//div[@class=\"summary_total_label\"]")
    public WebElement taxItemPriceTotal;





    //











}
