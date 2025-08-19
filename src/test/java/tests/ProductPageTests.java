package tests;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.ProductsPage;
import utils.SauceUtils;

import java.util.List;



public class ProductPageTests extends Base{

    @Test(testName = "TC-05",
          description = "Verify All Items Have Correct Information",
          groups = {"Smoke"})
    public void itemValidation(){


        SauceUtils.loginToSauceDemo(driver);
        // Let's learn the number of items on Products page
        // Find the size of the item box list
        ProductsPage productsPage = new ProductsPage(driver);

        int numberOfItems = productsPage.itemBoxElements.size();
        // Number of the name elements,
        // Number of the description elements,
        // number of the price elements,
        // number of the add_remove cart elements
        // number of item image elements,
        // are the same size as number of items.
        Assert.assertEquals(productsPage.itemNameElements.size(),numberOfItems);
        Assert.assertEquals(productsPage.itemDescriptionElements.size(),numberOfItems);
        Assert.assertEquals(productsPage.itemPriceElements.size(),numberOfItems);
        Assert.assertEquals(productsPage.item_add_or_remove_elements.size(),numberOfItems);
        Assert.assertEquals(productsPage.itemImageElements.size(),numberOfItems);

        for(int i =0 ; i < numberOfItems ; i++){
            Assert.assertFalse(productsPage.itemNameElements.get(i).getText().isEmpty());
            Assert.assertFalse(productsPage.itemDescriptionElements.get(i).getText().isEmpty());
            // All prices Must Start with dollar sign
           Assert.assertTrue( productsPage.itemPriceElements.get(i).getText().startsWith("$"));
           // Since I have not add any product yet, all buttons for add_or_remove element
            // must be `Add to cart`
            Assert.assertEquals(productsPage.item_add_or_remove_elements.get(i).getText(),
                                "Add to cart" );
            // Let's validate image is displayed
            Assert.assertTrue(productsPage.itemImageElements.get(i).isDisplayed());

        }
    }

    @Test(testName = "TC-08",
            description = "Verify Add to Cart/Remove Cart button is working",
            groups = {"Smoke"})
    public void add_remove_cart_validation(){

        SauceUtils.loginToSauceDemo(driver);
        ProductsPage productsPage = new ProductsPage(driver);

        int expectedNumberInBubble = 0;
        String expectedRgbValueForRemove = "rgba(226, 35, 26, 1)";
        // Every time you call the elements it will find it again so you could avoid stale element
        // exception

       List<WebElement> addRemoveButtons = productsPage.item_add_or_remove_elements;


       for (int i = 0 ; i < addRemoveButtons.size() ; i++){
           addRemoveButtons.get(i).click();
           Assert.assertEquals(addRemoveButtons.get(i).getCssValue("color"),
                                       expectedRgbValueForRemove);
           expectedNumberInBubble++;
           Assert.assertTrue(productsPage.shoppingCartBadge.isDisplayed());
           // It is easier to convert int to string
           String expectedNumber = expectedNumberInBubble + "";
           Assert.assertEquals(productsPage.shoppingCartBadge.getText(),expectedNumber);
       }

       expectedRgbValueForRemove = "rgba(19, 35, 34, 1)";

        for (int i = 0 ; i < addRemoveButtons.size() ; i++){
            addRemoveButtons.get(i).click();
            // it will remove the product
            Assert.assertEquals(addRemoveButtons.get(i).getCssValue("color"),
                    expectedRgbValueForRemove);
            expectedNumberInBubble--;
            if(expectedNumberInBubble == 0){
                // it is expected that the code below is going to give no such element exception
                Assert.assertThrows(NoSuchElementException.class,
                        () ->
                        { productsPage.shoppingCartBadge.isDisplayed();} );

            }else{
            Assert.assertTrue(productsPage.shoppingCartBadge.isDisplayed());
            // It is easier to convert int to string
            String expectedNumber = expectedNumberInBubble + "";
            Assert.assertEquals(productsPage.shoppingCartBadge.getText(),expectedNumber);
            }
        }




    }

















}
