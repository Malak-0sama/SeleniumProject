package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

/**
 * RegisterPage - Page Object Model for the Registration page.
 * URL: http://demowebshop.tricentis.com/register
 *
 * This class contains:
 *  - ALL locators for elements on the registration page
 *  - ALL actions (methods) that can be performed on this page
 *
 * IMPORTANT: This class does NOT contain any test assertions.
 * Assertions belong in the test classes only.
 */
public class RegisterPage extends BaseTest {

    private final WebDriver driver;
    private final WaitUtils wait;

    // ──────────────────────────────────────────────────────────────────────────
    // Locators — Using @FindBy annotation (PageFactory pattern)
    // Preference order: id > name > css > xpath
    // ──────────────────────────────────────────────────────────────────────────

    // Gender radio buttons
    @FindBy(id = "gender-male")
    private WebElement maleRadio;

    // First Name input field
    @FindBy(id = "FirstName")
    private WebElement firstNameInput;

    // Last Name input field
    @FindBy(id = "LastName")
    private WebElement lastNameInput;

    // Email input field
    @FindBy(id = "Email")
    private WebElement emailInput;

    // Password input field
    @FindBy(id = "Password")
    private WebElement passwordInput;

    // Confirm Password input field
    @FindBy(id = "ConfirmPassword")
    private WebElement confirmPasswordInput;

    // Register submit button
    @FindBy(id = "register-button")
    private WebElement registerButton;

    // Success title shown after successful registration
    @FindBy(css = ".result")
    private WebElement registrationResult;

    // Error message container (appears for validation errors)
    @FindBy(css = ".validation-summary-errors")
    private WebElement validationSummaryErrors;

    // First Name error
    @FindBy(xpath = "//span[text()='First name is required.']")
    private WebElement firstNameError;

    // Last Name error
    @FindBy(xpath = "//span[text()='Last name is required.']")
    private WebElement lastNameError;

    // Email error
    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div[4]/span[2]/span")
    private WebElement emailError;

    // Password error
    @FindBy(xpath = "//span[text()='Password is required.']")
    private WebElement passwordError;

    // Confirm Password error
    @FindBy(xpath = "//span[text()='The password and confirmation password do not match.']")
    private WebElement confirmPasswordError;

    // Page title — used to confirm we're on the register page
    @FindBy(css = ".page-title h1")
    private WebElement pageTitle;

    /**
     * Constructor — Initializes PageFactory to wire @FindBy elements.
     *
     * @param driver - active WebDriver instance passed from the test class
     */
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        // PageFactory.initElements links @FindBy annotations to actual DOM elements
        PageFactory.initElements(driver, this);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Action Methods
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Enters the user's first name.
     *
     * @param firstName - value to type in the First Name field
     */
    public void enterFirstName(String firstName) {
        wait.waitForVisibility(firstNameInput);
        firstNameInput.clear();
        firstNameInput.sendKeys(firstName);
    }

    /**
     * Enters the user's last name.
     *
     * @param lastName - value to type in the Last Name field
     */
    public void enterLastName(String lastName) {
        lastNameInput.clear();
        lastNameInput.sendKeys(lastName);
    }

    /**
     * Enters the email address.
     *
     * @param email - email to type in the Email field
     */
    public void enterEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    /**
     * Enters the password.
     *
     * @param password - password to type in the Password field
     */
    public void enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    /**
     * Enters the confirm password.
     *
     * @param confirmPassword - password to type in the Confirm Password field
     */
    public void enterConfirmPassword(String confirmPassword) {
        confirmPasswordInput.clear();
        confirmPasswordInput.sendKeys(confirmPassword);
    }

    /**
     * Clicks the Register button to submit the form.
     */
    public void clickRegister() {
        wait.waitForClickability(registerButton);
        registerButton.click();
    }

    /**
     * Completes the full valid registration flow.
     * Convenience method that fills in all fields and submits.
     *
     * @param firstName       - first name
     * @param lastName        - last name
     * @param email           - email address
     * @param password        - password
     * @param confirmPassword - confirm password
     */
    public void registerUser(String firstName, String lastName, String email,
                             String password, String confirmPassword) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPassword(password);
        enterConfirmPassword(confirmPassword);
        clickRegister();
    }

    /**
     * Submits the registration form without filling in any fields.
     * Used to test empty field validation (TC3).
     */
    public void submitEmptyForm() {
        wait.waitForClickability(registerButton);
        registerButton.click();
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Getter Methods — Return elements/text for assertions in test classes
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Gets the registration success/result message text.
     * Used to verify successful registration (TC1).
     *
     * @return text content of the result element
     */
    public String getRegistrationResultText() {
        wait.waitForVisibility(registrationResult);
        return registrationResult.getText();
    }

    /**
     * Gets the validation summary error message.
     * Displayed when email already exists or other form-level errors (TC2).
     *
     * @return text content of the validation summary error block
     */
    public String getValidationErrorText() {
        wait.waitForVisibility(validationSummaryErrors);
        return validationSummaryErrors.getText().toLowerCase();
    }

    /**
     * Gets the First Name field-specific error message.
     *
     * @return error text for the First Name field
     */
    public String getFirstNameErrorText() {
        wait.waitForVisibility(firstNameError);
        return firstNameError.getText();
    }

    /**
     * Gets the Last Name field-specific error message.
     *
     * @return error text for the Last Name field
     */
    public String getLastNameErrorText() {
        wait.waitForVisibility(lastNameError);
        return lastNameError.getText();
    }

    /**
     * Gets the Email field-specific error message.
     *
     * @return error text for the Email field
     */
    public String getEmailErrorText() {
        wait.waitForVisibility(emailError);
        return emailError.getText();
    }

    /**
     * Gets the Password field-specific error message.
     *
     * @return error text for the Password field
     */
    public String getPasswordErrorText() {
        wait.waitForVisibility(passwordError);
        return passwordError.getText();
    }

    /**
     * Gets the Confirm Password field-specific error message.
     * Used to verify password mismatch validation (TC5).
     *
     * @return error text for the Confirm Password field
     */
    public String getConfirmPasswordErrorText() {
        wait.waitForVisibility(confirmPasswordError);
        return confirmPasswordError.getText().toLowerCase();
    }

    /**
     * Checks if the validation summary error block is displayed.
     *
     * @return true if error summary is visible, false otherwise
     */
    public boolean isValidationErrorDisplayed() {
        try {
            return validationSummaryErrors.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if the First Name error message is displayed.
     *
     * @return true if visible, false otherwise
     */
    public boolean isFirstNameErrorDisplayed() {
        try {
            wait.waitForVisibility(firstNameError);
            return firstNameError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if the Last Name error message is displayed.
     *
     * @return true if visible, false otherwise
     */
    public boolean isLastNameErrorDisplayed() {
        try {
            wait.waitForVisibility(lastNameError);
            return lastNameError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if the Email error message is displayed.
     *
     * @return true if visible, false otherwise
     */
    public boolean isEmailErrorDisplayed() {
        try {
            wait.waitForVisibility(emailError);
            return emailError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if the Password error message is displayed.
     *
     * @return true if visible, false otherwise
     */
    public boolean isPasswordErrorDisplayed() {
        try {
            wait.waitForVisibility(passwordError);
            return passwordError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}