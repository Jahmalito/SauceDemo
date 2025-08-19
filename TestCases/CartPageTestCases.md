# Cart Page Test Cases
- **Test Case ID:** TC-09
- **Test Title:** Verify Selected Items Are in The Cart
- **Prerequisites:** User should have valid credentials.
- **Test Steps:**
    1. Call To Test `TC-01`
    2. User adds items to cart on products page
    3. User clicks the cart symbol on top right
    4. Verifies correct title for items are displayed
    5. Each item has the correct quantity number
- **Test Type**: `Smoke`
---
- **Test Case ID:** TC-10
- **Test Title:** User can modify the items in the cart
- **Prerequisites:** User should have valid credentials.
- **Test Steps:**
    1. Call To Test `TC-09`
    2. User clicks on the remove button on the product box
    3. The product should be removed from the cart
    4. And the number on the shopping cart page should change
- **Test Type**: `Smoke`

---
- **Test Case ID:** TC-11
- **Test Title:** User can add more items to the cart
- **Prerequisites:** User should have valid credentials.
- **Test Steps:**
    1. Call To Test `TC-09`
    2. User clicks on the continue shopping button
    3. User is taken to the products page
    4. And user adds another product to the shopping cart
    5. And the number on the shopping cart page should change
    6. User clicks on the cart symbol on top right 
    7. User should be taken to the carts page
    8. User should see the product at the end of items in the cart 
- **Test Type**: `Regression`

---
