package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage {
    public CartPage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }



    @FindBy(xpath = "//div[@data-test=\"item-quantity\"]")
    public List<WebElement> itemQuantityBoxes;

    @FindBy(xpath = "//div[@class=\"inventory_item_name\"]")
    public List<WebElement> itemTitles;

    @FindBy(xpath = "//button[@class=\"btn btn_secondary btn_small cart_button\"]")
    public List<WebElement> removeButtons;

    @FindBy(id = "continue-shopping")
    public WebElement continueShoppingBtn;

    @FindBy(id = "checkout")
    public WebElement checkoutBtn;

    @FindBy(xpath = "//div[@class=\"inventory_item_price\"]")
    public List<WebElement> itemPriceElements;








}
