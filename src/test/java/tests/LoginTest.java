package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.TestData;

/**
 * LoginTest - Test class covering all Login test cases.
 *
 * Maps to Test Cases:
 *  TC6  - Login with valid credentials
 *  TC7  - Login with invalid credentials
 *  TC8  - Login with empty fields
 *
 * PREREQUISITE:
 *  Before running TC6, ensure the account below exists on the site:
 *  Email:    automation.tester@test.com
 *  Password: Test@1234
 *
 *  You can create it by running RegisterTest TC1 first, then update
 *  TestData.LOGIN_EMAIL with the email you registered.
 */
public class LoginTest extends BaseTest {


    private LoginPage loginPage;

    /**
     * @BeforeMethod: Navigates to the Login page before each test.
     * Ensures every test starts fresh on the login page.
     */
    @BeforeMethod
    public void navigateToLoginPage() {
        navigateToPath(TestData.LOGIN_URL);
        loginPage = new LoginPage(driver);
        System.out.println("Navigated to Login page for test.");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC6 — Login with valid credentials
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC6: Verifies that a user can log in successfully with valid credentials.
     *
     * Steps:
     *  1. Enter a valid registered email address
     *  2. Enter the correct password
     *  3. Click Login
     *
     * Expected Result: User should login successfully.
     * Verification: Logout link appears in navigation (confirms logged-in state).
     */
    @Test(priority = 1, description = "TC6 - Login with valid credentials")
    public void testLoginWithValidCredentials() {
        System.out.println(" Running TC6: Login with valid credentials");

        loginPage.login(TestData.LOGIN_EMAIL, TestData.LOGIN_PASSWORD);

        boolean isLoggedIn = loginPage.isUserLoggedIn();
        Assert.assertTrue(
                isLoggedIn,
                "TC6 FAILED: User is NOT logged in after providing valid credentials. " +
                        "Ensure the account [" + TestData.LOGIN_EMAIL + "] exists on the site."
        );

        System.out.println(" TC6 Passed: User logged in successfully.");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC7 — Login with invalid credentials
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC7: Verifies that login fails with invalid credentials.
     *
     * Steps:
     *  1. Enter an invalid email or password (either wrong email or wrong password)
     *  2. Click Login
     *
     * Expected Result: System should display a login error message.
     */
    @Test(priority = 2, description = "TC7 - Login with invalid credentials")
    public void testLoginWithInvalidCredentials() {
        System.out.println(" Running TC7: Login with invalid credentials");

        // Attempt login with non-existent email and wrong password
        loginPage.login(TestData.INVALID_LOGIN_EMAIL, TestData.INVALID_PASSWORD);

        // Assertion: An error message should appear
        boolean isErrorDisplayed = loginPage.isLoginErrorDisplayed();
        Assert.assertTrue(
                isErrorDisplayed,
                "TC7 FAILED: No error message shown for invalid credentials"
        );

        String errorText = loginPage.getLoginErrorText();
        Assert.assertTrue(
                !errorText.isEmpty(),
                "TC7 FAILED: Error message text is empty"
        );

        System.out.println(" TC7 Passed: Login error displayed for invalid credentials: " + errorText);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC8 — Login with empty fields
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC8: Verifies that validation messages appear when login fields are empty.
     *
     * Steps:
     *  1. Leave both Email and Password fields empty
     *  2. Click Login
     *
     * Expected Result: Validation messages should appear for empty fields.
     */
    @Test(priority = 3, description = "TC8 - Login with empty fields")
    public void testLoginWithEmptyFields() {
        System.out.println("Running TC8: Login with empty fields");

        loginPage.submitEmptyLoginForm();

        boolean emailErrorShown    = loginPage.isEmailErrorDisplayed();
        boolean passwordErrorShown = loginPage.isPasswordErrorDisplayed();
        boolean generalErrorShown  = loginPage.isLoginErrorDisplayed();

        Assert.assertTrue(
                emailErrorShown || passwordErrorShown || generalErrorShown,
                "TC8 FAILED: No validation message appeared for empty login fields"
        );

        System.out.println("TC8 Passed: Validation appeared for empty fields.");
        System.out.println("   Email error:   " + emailErrorShown);
        System.out.println("   Password error:" + passwordErrorShown);
        System.out.println("   General error: " + generalErrorShown);
    }
}
