package tests;


import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductsPage;
import utils.SauceUtils;



public class CartPageTests extends Base{

    @Test( testName = "TC-09",
           description = "Verify Selected Items Are in The Cart",
           groups = {"Smoke"}
    )
    public void testItemsInCart(){


        SauceUtils.loginToSauceDemo(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Let's add first 3 items to the cart
        productsPage.item_add_or_remove_elements.get(0).click();
        productsPage.item_add_or_remove_elements.get(1).click();
        productsPage.item_add_or_remove_elements.get(2).click();

        // What are the names of items that I have added to cart
        String firstProductName = productsPage.itemNameElements.get(0).getText();
        String secondProductName = productsPage.itemNameElements.get(1).getText();
        String thirdProductName = productsPage.itemNameElements.get(2).getText();

        productsPage.shoppingCartLink.click(); // Navigate to the products page

        // Items are displayed in correct order
        String firstItemNameInCart = cartPage.itemTitles.get(0).getText();
        String secondItemNameInCart = cartPage.itemTitles.get(1).getText();
        String thirdItemNameInCart = cartPage.itemTitles.get(2).getText();

        softAssert.assertEquals(firstProductName,firstItemNameInCart);
        softAssert.assertEquals(secondProductName,secondItemNameInCart);
        softAssert.assertEquals(thirdProductName,thirdItemNameInCart);

        // All quantity of the items should be 1 because we add them to the cart only once

       for(WebElement itemQuantityElement:cartPage.itemQuantityBoxes){
           softAssert.assertEquals(itemQuantityElement.getText(),"1");
       }


    }

    @Test( testName = "TC-10",
            description = "Verify Items In The Cart Modifiable",
            groups = {"Smoke"}
    )
    public void removeItemsFromCart(){


        SauceUtils.loginToSauceDemo(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Let's add first 3 items to the cart
        productsPage.item_add_or_remove_elements.get(0).click();
        productsPage.item_add_or_remove_elements.get(1).click();
        productsPage.item_add_or_remove_elements.get(2).click();

        productsPage.shoppingCartLink.click(); // Navigate to the products page

        // Items are displayed
        String firstItemNameInCart = cartPage.itemTitles.get(0).getText();
        String secondItemNameInCart = cartPage.itemTitles.get(1).getText();
        String thirdItemNameInCart = cartPage.itemTitles.get(2).getText();

        // If I remove the first element then secondItem should be displayed first
        // removing the first element
        cartPage.removeButtons.get(0).click();
        Assert.assertEquals(productsPage.shoppingCartBadge.getText(),"2");
        // find the new displayed first item name
        String changedFirstItemName = cartPage.itemTitles.get(0).getText();
        Assert.assertEquals(changedFirstItemName,secondItemNameInCart);

        // removing the first element again original third element should become the first
        cartPage.removeButtons.get(0).click();
        Assert.assertEquals(productsPage.shoppingCartBadge.getText(),"1");

        // find the new displayed first item name
         changedFirstItemName = cartPage.itemTitles.get(0).getText();
        Assert.assertEquals(changedFirstItemName,thirdItemNameInCart);

        // if I remove one more time no title should be displayed so
        cartPage.removeButtons.get(0).click();
        Assert.assertTrue(cartPage.itemTitles.isEmpty());


    }
}
