# Test Case Example
- **Test Case ID:** TC-01
- **Test Title:** Verify login functionality with valid credentials
- **Prerequisites:** User should have valid credentials.
- **Test Steps:**
    1. Navigate to **saucedemo** login page     **Data:** `saucedemo.com`
    2. Enter valid username     **Data:** `standard_user`
    3. Enter valid password     **Data:** `secret_sauce`
    4. Click the Login button
- **Expected Result**: The user is directed to the products page
- **Test Type**: `Smoke`

-------------------------------------
- **Test Case ID:** TC-02
- **Test Title:** Verify login functionality with invalid credentials
- **Prerequisites:** User should have valid and invalid credentials
- **Test Steps:**
    1. Navigate to **saucedemo** login page     **Data:** `saucedemo.com`
    2. Enter username     | **Data:** | `standard_user` | `incorrectusername` | `incorrectusername` |
    3. Enter password     | **Data:** | `secret_sauce1` | `secret_sauce`      | `incorrectpassword` |
    4. Click the Login button
- **Expected Result**: The user should stay in the same page and
  `Epic sadface: Username and password do not match any user in this service` message is displayed.
- **Test Type**: `Smoke`
-------------------------------------
- **Test Case ID:** TC-03
- **Test Title:** Verify login page elements
- **Prerequisites:**
- **Test Steps:**
    1. Navigate to **saucedemo** login page     **Data:** `saucedemo.com`
    2. Verify the color of login button  **Data**: `#3ddc91`
    3. Verify the title of the page. **Data**: `SwagLabs`
    4. Verify the header text above the login form **Data**: `Swag Labs Login`
- **Expected Result**: All elements match their expected properties.
- **Test Type**: `Regression`
-------------------------------------
- **Test Case ID:** TC-04
- **Test Title:** Verify login functionality with no inputs
- **Prerequisites:** N/A
- **Test Steps:**
    1. Navigate to **saucedemo** login page     **Data:** `saucedemo.com`
    2. Enter valid/invalid password
    3. Click the Login button      | Validate Message1
    4. Implement Step 1
    5. Leave password and username field empty
    6. Implement Step 3      |    Validate Message1
    7. Implement Step 1
    8. Enter valid/invalid username
    9. Implement Step 3  | validate Message 2
- **Expected Result**:  The user should stay in the same page and
  Message1 -> `Epic sadface: Username is required`
  Message2 -> `Epic sadface: Password is required`message is displayed.
- **Test Type**: `Regression`

    





