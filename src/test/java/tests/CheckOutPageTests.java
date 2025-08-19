package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckOutPage;
import pages.ProductsPage;
import utils.SauceUtils;

import java.time.Duration;

public class CheckOutPageTests extends Base{

    @DataProvider(name = "invalidCheckoutInformation")
    public Object[][] invalidCheckoutInformation(){
        return new Object[][]{
                {"","Doe","60000","Error: First Name is required"},
                {"John","","60000","Error: Last Name is required"},
                {"John","Doe","","Error: Postal Code is required"}
        };

    }

    @Test(  testName = "TC-12",
            description = "User should not be able to checkout without First/Last and Zipcode",
            groups = {"Smoke"},
            dataProvider = "invalidCheckoutInformation")
    public void checkOutError(String firstName, String lastName,String zipCode, String expectedErrorMessage){

        SauceUtils.loginToSauceDemo(driver);

        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckOutPage checkOutPage = new CheckOutPage(driver);

        // Let's add first 3 items to the cart
        productsPage.item_add_or_remove_elements.get(0).click();
        productsPage.item_add_or_remove_elements.get(1).click();
        productsPage.item_add_or_remove_elements.get(2).click();

        productsPage.shoppingCartLink.click(); // Navigate to the products page

        cartPage.checkoutBtn.click();

        checkOutPage.firstNameField.sendKeys(firstName);
        checkOutPage.lastNameField.sendKeys(lastName);
        checkOutPage.zipCodeField.sendKeys(zipCode);

        checkOutPage.continueBtn.click();

        String displayedErrorMessage = checkOutPage.errorMessage.getText();


        Assert.assertEquals(displayedErrorMessage,expectedErrorMessage);

    }
    @Test(  testName = "TC-13",
            description = "User should see checkout overview after entering checkout information",
            groups = {"Smoke"})
    public void validCheckOut(){


        SauceUtils.loginToSauceDemo(driver);

        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckOutPage checkOutPage = new CheckOutPage(driver);

        // Let's add first 3 items to the cart
        productsPage.item_add_or_remove_elements.get(0).click();
        productsPage.item_add_or_remove_elements.get(1).click();
        productsPage.item_add_or_remove_elements.get(2).click();

        String firstItemPrice = productsPage.itemPriceElements.get(0).getText();
        String secondItemPrice = productsPage.itemPriceElements.get(1).getText();
        String thirdItemPrice = productsPage.itemPriceElements.get(2).getText();

        productsPage.shoppingCartLink.click(); // Navigate to the products page

        cartPage.checkoutBtn.click();

        checkOutPage.firstNameField.sendKeys("firstName");
        checkOutPage.lastNameField.sendKeys("lastName");
        checkOutPage.zipCodeField.sendKeys("zipCode");

        checkOutPage.continueBtn.click();

        softAssert.assertEquals(cartPage.itemPriceElements.get(0).getText(),firstItemPrice);
        softAssert.assertEquals(cartPage.itemPriceElements.get(1).getText(),secondItemPrice);
        softAssert.assertEquals(cartPage.itemPriceElements.get(2).getText(),thirdItemPrice);

        // But the data type of item price is string and to be able to find sum I need double
        // We will convert string to double value
        // How could i get rid of the dollar sign from the string
        // you could either replace dollar sign with empty string OR
        // you could remove the first element from the string as dollar sign is going to be first element.
        // String text = "$15.99" if you  want to remove first element you could do
        // text = text.substring(1);
        // OR
        // text = text.replace("$","");
        firstItemPrice = firstItemPrice.replace("$","");
        secondItemPrice = secondItemPrice.replace("$","");
        thirdItemPrice = thirdItemPrice.replace("$","");

        // Now you have string values that can be converted to double
        double firstPrice = Double.parseDouble(firstItemPrice);
        double secondPrice = Double.parseDouble(secondItemPrice);
        double thirdPrice = Double.parseDouble(thirdItemPrice);


        // to find the sum
        double TotalItemPrice = firstPrice + secondPrice + thirdPrice;
        String expectedItemTotalPrice = "Item total: $" + TotalItemPrice;

        softAssert.assertEquals(checkOutPage.itemPriceTotal.getText(),expectedItemTotalPrice);

        double taxValue = Double.parseDouble(checkOutPage.taxElement.
                getText().replace("Tax: $",""));

        double TotalWIthTax = taxValue + TotalItemPrice;

        String expectedTotalWithTax = "Total: $" + TotalWIthTax;

        softAssert.assertEquals(checkOutPage.taxItemPriceTotal.getText(), expectedTotalWithTax);



    }



}
