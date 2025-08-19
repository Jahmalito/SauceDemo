# Test Cases For Products Page
- **Test Case ID:** TC-05
- **Test Title:** Verify All Items Have Correct Information
- **Prerequisites:** User should have valid credentials.
- **Test Steps:**
    1. Call To Test `TC-01`
    2. All products should have
        - `Title`
        - `Description`
        - `Price`
        - `Image`
        - `Add To Cart`
- **Test Type**: `Smoke`

-------------------------------------
- **Test Case ID:** TC-06
- **Test Title:** Verify All Item and Image Boxes are the Same Size
- **Prerequisites:** User should have valid credentials.
- **Test Steps:**
    1. Call To Test `TC-01`
    2. Get The Size Of The Item Container   | Validate It is same through out all products
    3. Get The Size Of the Image For An Item  | Validate it is same through out all products
- **Test Type**: `Regression`
-------------------------------------

- **Test Case ID:** TC-07
- **Test Title:** Verify Product Sorting 
- **Prerequisites:** User should have valid credentials.
- **Test Steps:**a
    1. Call To Test `TC-01`
    2. Validate Following Sorting Options are available:
        - Name (A-Z)
        - Name (Z-A)
        - Price (low to high)
        - Price (high to low)
    3. Make sure for each sorting type products are displayed in correct order
- **Test Type**: `Regression`
-------------------------------------
- **Test Case ID:** TC-08
- **Test Title:** Verify Add to Cart/Remove Cart button is working
- **Prerequisites:** User should have valid credentials.
- **Test Steps:**
    1. Call To Test `TC-01`
    2. User clicks on the add to cart then validates:
        - `Add to cart` text should be converted to `Remove` with red color.
        - On top of the cart button `number of items` bubble is displayed
        - Number on the bubble is reflecting the correct number
    3. User clicks on the `Remove` button and validates
        - `Remove` text should be converted to `Add to cart` with black color.
        - If the cart still has other items:
          * On top of the cart button `number of items` bubble is displayed()
          * Number on the bubble is reflecting the correct number
        - If the cart doesn't have any items:
            * No bubble should be displayed on top of the cart
- **Test Type**: `Smoke`