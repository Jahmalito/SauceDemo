package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductsPage {

    public ProductsPage(WebDriver driver) {
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//span[@class='title']")
    public WebElement productsTitle;

    @FindBy(xpath = "//select[@class=\"product_sort_container\"]")
    public WebElement selectSorting;

    @FindBy(xpath = "//a[@class=\"shopping_cart_link\"]")
    public WebElement shoppingCartLink;

    @FindBy(xpath = "//span[@class=\"shopping_cart_badge\"]")
    public WebElement shoppingCartBadge;

    @FindBy(xpath = "//div[@class=\"pricebar\"]//button")
    public List<WebElement> item_add_or_remove_elements;

    @FindBy(xpath = "//div[@class=\"inventory_item\"]")
    public List<WebElement> itemBoxElements;

    @FindBy(xpath = "//div[@class=\"inventory_item_img\"]")
    public List<WebElement> itemImageElements;

    @FindBy(xpath = "//div[@class=\"inventory_item_name \"]")
    public List<WebElement> itemNameElements;

    @FindBy(xpath = "//div[@class=\"inventory_item_desc\"]")
    public List<WebElement> itemDescriptionElements;

    @FindBy(xpath = "//div[@class=\"inventory_item_price\"]")
    public List<WebElement> itemPriceElements;


}
