# Cart Page Test Cases
- **Test Case ID:** TC-12
- **Test Title:** Verify User Can't Check Out Without First/Last Name or Zip Code
- **Prerequisites:** User should have valid credentials.
- **Test Steps:**
    1. Call To Test `TC-09`
    2. User clicks check out
    3. User will be asked FirstName, LastName, Zip code
    4. If user leaves empty field
    5. Error message should be displayed
- **Test Type**: `Smoke`
---
- **Test Case ID:** TC-13
- **Test Title:** Verify user can see the summary of shopping
- **Prerequisites:** User should have valid credentials.
- **Test Steps:**
    1. Call To Test `TC-09`
    2. User clicks check out
    3. User will be asked FirstName, LastName, Zip code
    4. If user fills every field
    5. User clicks on continue
    6. User should be in checkout overview
    7. User should be able to see items in the cart
    8. User should be able to see the correct total price
- **Test Type**: `Smoke`