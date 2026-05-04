package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RegisterPage;
import utils.TestData;

/**
 * RegisterTest - Test class covering all Registration test cases.
 *
 * Maps to Test Cases:
 *  TC1  - Register with valid data
 *  TC2  - Register with existing email
 *  TC3  - Register with empty fields
 *  TC4  - Register with invalid email format
 *  TC5  - Password and confirm password mismatch
 *
 * Test Execution Order: Controlled by @Test(priority = N)
 *  - Priority 1 = runs first (valid registration — creates the account)
 *  - Priority 2, 3... run after
 */
public class RegisterTest extends BaseTest {

    private RegisterPage registerPage;

    /**
     * @BeforeMethod: Runs BEFORE EACH test method in this class.
     */
    @BeforeMethod
    public void navigateToRegisterPage() {
        navigateToPath(TestData.REGISTER_URL);
        registerPage = new RegisterPage(driver);
        System.out.println(" Navigated to Register page for test.");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC1 — Register with valid data
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC1: Verifies that a user can register successfully with valid data.
     *
     * Steps:
     *  1. Enter valid first name
     *  2. Enter valid last name
     *  3. Enter valid (unique) email
     *  4. Enter valid password
     *  5. Confirm password correctly
     *  6. Click Register
     *
     * Expected Result: User should be registered successfully.
     * Verification: A success message appears on screen.
     */
    @Test(priority = 1, description = "TC1 - Register with valid data")
    public void testRegisterWithValidData() {
        System.out.println("Running TC1: Register with valid data");

        String uniqueEmail = "testuser" + System.currentTimeMillis() + "@test.com";

        // Perform all registration steps
        registerPage.registerUser(
                TestData.VALID_FIRST_NAME,
                TestData.VALID_LAST_NAME,
                uniqueEmail,
                TestData.VALID_PASSWORD,
                TestData.VALID_PASSWORD
        );

        String resultText = registerPage.getRegistrationResultText().toLowerCase();
        Assert.assertTrue(
                resultText.contains("your registration completed"),
                "TC1 FAILED: Registration success message not found. Actual: " + resultText
        );


        System.out.println(" TC1 Passed: Registration was successful. Message: " + resultText);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC2 — Register with existing email
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC2: Verifies that registration fails when using an already-registered email.
     *
     * Steps:
     *  1. Enter valid data
     *  2. Enter an email address that is already registered
     *  3. Click Register
     *
     * Expected Result: System should display an error message for existing email.
     *
     * NOTE: This test uses a hardcoded email. You must first manually register
     * "existing.user@test.com" once, or update TestData.EXISTING_EMAIL
     * to an already-registered email on the site.
     */
    @Test(priority = 2, description = "TC2 - Register with existing email")
    public void testRegisterWithExistingEmail() {
        System.out.println(" Running TC2: Register with existing email");

        registerPage.registerUser(
                TestData.VALID_FIRST_NAME,
                TestData.VALID_LAST_NAME,
                TestData.EXISTING_EMAIL,  // Email that already exists in the system
                TestData.VALID_PASSWORD,
                TestData.VALID_PASSWORD
        );

        // Assertion: An error message should appear mentioning the email already exists
        boolean isErrorDisplayed = registerPage.isValidationErrorDisplayed();
        Assert.assertTrue(
                isErrorDisplayed,
                "TC2 FAILED: No error displayed for existing email registration"
        );

        String errorText = registerPage.getValidationErrorText();
        Assert.assertTrue(
                errorText.contains("already") || errorText.contains("exists"),
                "TC2 FAILED: Error message does not mention duplicate email. Actual: " + errorText
        );

        System.out.println(" TC2 Passed: Error displayed for existing email: " + errorText);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC3 — Register with empty fields
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC3: Verifies that validation messages appear when required fields are empty.
     *
     * Steps:
     *  1. Leave all required fields empty
     *  2. Click Register
     *
     * Expected Result: Validation messages appear for required fields.
     */
    @Test(priority = 3, description = "TC3 - Register with empty fields")
    public void testRegisterWithEmptyFields() {
        System.out.println(" Running TC3: Register with empty required fields");

        registerPage.submitEmptyForm();

        // Assertion: At least one field-level error should appear
        boolean firstNameError  = registerPage.isFirstNameErrorDisplayed();
        boolean lastNameError   = registerPage.isLastNameErrorDisplayed();
        boolean emailError      = registerPage.isEmailErrorDisplayed();
        boolean passwordError   = registerPage.isPasswordErrorDisplayed();

        Assert.assertTrue(
                firstNameError || lastNameError || emailError || passwordError,
                "TC3 FAILED: No validation messages appeared for empty fields"
        );

        System.out.println(" TC3 Passed: Validation messages appeared for empty fields.");
        System.out.println("   First Name error: " + firstNameError);
        System.out.println("   Last Name error:  " + lastNameError);
        System.out.println("   Email error:      " + emailError);
        System.out.println("   Password error:   " + passwordError);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC4 — Register with invalid email format
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC4: Verifies that the system rejects registration with an invalid email format.
     *
     * Steps:
     *  1. Enter invalid email format (e.g., "invalidemail.com" — missing @ symbol)
     *  2. Fill in other fields correctly
     *  3. Click Register
     *
     * Expected Result: System should display invalid email format message.
     */
    @Test(priority = 4, description = "TC4 - Register with invalid email format")
    public void testRegisterWithInvalidEmailFormat() {
        System.out.println(" Running TC4: Register with invalid email format");

        registerPage.enterFirstName(TestData.VALID_FIRST_NAME);
        registerPage.enterLastName(TestData.VALID_LAST_NAME);
        registerPage.enterEmail(TestData.INVALID_EMAIL_NO_AT);  // No @ symbol
        registerPage.enterPassword(TestData.VALID_PASSWORD);
        registerPage.enterConfirmPassword(TestData.VALID_PASSWORD);
        registerPage.clickRegister();

        boolean emailErrorDisplayed = registerPage.isEmailErrorDisplayed();
        Assert.assertTrue(
                emailErrorDisplayed,
                "TC4 FAILED: No email format error shown for invalid email: "
                        + TestData.INVALID_EMAIL_NO_AT
        );

        System.out.println(" TC4 Passed: Email format validation error was displayed.");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC5 — Password and confirm password mismatch
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC5: Verifies the system rejects registration when password and confirm
     * password do not match.
     *
     * Steps:
     *  1. Enter a valid password
     *  2. Enter a DIFFERENT value in the confirm password field
     *  3. Click Register
     *
     * Expected Result: System should display a password mismatch message.
     */
    @Test(priority = 5, description = "TC5 - Password and confirm password mismatch")
    public void testPasswordAndConfirmPasswordMismatch() {
        System.out.println(" Running TC5: Password and confirm password mismatch");

        String uniqueEmail = "mismatch" + System.currentTimeMillis() + "@test.com";

        registerPage.enterFirstName(TestData.VALID_FIRST_NAME);
        registerPage.enterLastName(TestData.VALID_LAST_NAME);
        registerPage.enterEmail(uniqueEmail);
        registerPage.enterPassword(TestData.VALID_PASSWORD);
        registerPage.enterConfirmPassword(TestData.DIFFERENT_PASSWORD);  // Intentionally different
        registerPage.clickRegister();

        String confirmError = registerPage.getConfirmPasswordErrorText();
        Assert.assertTrue(
                !confirmError.isEmpty(),
                "TC5 FAILED: No password mismatch error message shown"
        );

        Assert.assertTrue(
                confirmError.contains("password") || confirmError.contains("match"),
                "TC5 FAILED: Error message doesn't mention password mismatch. Actual: " + confirmError
        );

        System.out.println(" TC5 Passed: Password mismatch error displayed: " + confirmError);
    }
}