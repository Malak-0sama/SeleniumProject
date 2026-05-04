package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

/**
 * LoginPage - Page Object Model for the Login page.
 * URL: http://demowebshop.tricentis.com/login
 *
 * Covers Test Cases: TC6 (valid login), TC7 (invalid login), TC8 (empty fields)
 */
public class LoginPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // ──────────────────────────────────────────────────────────────────────────
    // Locators
    // ──────────────────────────────────────────────────────────────────────────

    // Email input field on login page
    @FindBy(id = "Email")
    private WebElement emailInput;

    // Password input field on login page
    @FindBy(id = "Password")
    private WebElement passwordInput;

    // Login submit button
    @FindBy(css = ".login-button")
    private WebElement loginButton;

    // Error message block shown for invalid credentials
    @FindBy(css = ".validation-summary-errors")
    private WebElement loginErrorMessage;

    // The username/email validation error (empty field)
    @FindBy(id = "Email-error")
    private WebElement emailError;

    // The password validation error (empty field)
    @FindBy(id = "Password-error")
    private WebElement passwordError;

    // Account navigation link shown when logged in (top bar "My Account")
    @FindBy(css = ".account")
    private WebElement accountLink;

    // Logout link — used to confirm user is logged in (logged-in state)
    @FindBy(css = ".ico-logout")
    private WebElement logoutLink;

    /**
     * Constructor — initializes PageFactory elements.
     *
     * @param driver - active WebDriver from test class
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Action Methods
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Types the email address into the email field.
     *
     * @param email - email address to enter
     */
    public void enterEmail(String email) {
        wait.waitForVisibility(emailInput);
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    /**
     * Types the password into the password field.
     *
     * @param password - password to enter
     */
    public void enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    /**
     * Clicks the Login button to submit credentials.
     */
    public void clickLogin() {
        wait.waitForClickability(loginButton);
        loginButton.click();
    }

    /**
     * Completes the full login flow.
     * Convenience method: enters credentials and submits.
     *
     * @param email    - user's email
     * @param password - user's password
     */
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    /**
     * Submits the login form without entering any credentials.
     * Used for TC8 — empty fields validation.
     */
    public void submitEmptyLoginForm() {
        wait.waitForClickability(loginButton);
        loginButton.click();
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Getter Methods — for assertions in test classes
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Gets the login error message text.
     * Shown when credentials are invalid (TC7).
     *
     * @return error message text in lowercase
     */
    public String getLoginErrorText() {
        wait.waitForVisibility(loginErrorMessage);
        return loginErrorMessage.getText().toLowerCase();
    }

    /**
     * Checks if the error message block is displayed.
     *
     * @return true if error is visible
     */
    public boolean isLoginErrorDisplayed() {
        try {
            wait.waitForVisibility(loginErrorMessage);
            return loginErrorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if the user is currently logged in.
     * Verified by checking if the logout link is visible in the nav bar.
     *
     * @return true if user is logged in
     */
    public boolean isUserLoggedIn() {
        try {
            wait.waitForVisibility(logoutLink);
            return logoutLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the account link text (shows logged-in username).
     * Used to confirm successful login (TC6).
     *
     * @return account link text
     */
    public String getAccountLinkText() {
        wait.waitForVisibility(accountLink);
        return accountLink.getText();
    }

    /**
     * Checks if any validation errors appeared (empty fields — TC8).
     *
     * @return true if email error is visible
     */
    public boolean isEmailErrorDisplayed() {
        try {
            return emailError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if password field error appeared.
     *
     * @return true if password error is visible
     */
    public boolean isPasswordErrorDisplayed() {
        try {
            return passwordError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}