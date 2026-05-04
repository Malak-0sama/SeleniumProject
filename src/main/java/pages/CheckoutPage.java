package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CheckoutPage {

    private WebDriver     driver;
    private WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ── Step 1: Billing Address ───────────────────────────────────────────────

    @FindBy(id = "billing-address-select")
    private WebElement billingAddressDropdown;

    @FindBy(id = "BillingNewAddress_FirstName")
    private WebElement firstName;

    @FindBy(id = "BillingNewAddress_LastName")
    private WebElement lastName;

    @FindBy(id = "BillingNewAddress_Email")
    private WebElement email;

    @FindBy(id = "BillingNewAddress_CountryId")
    private WebElement countryDropdown;

    @FindBy(id = "BillingNewAddress_City")
    private WebElement city;

    @FindBy(id = "BillingNewAddress_Address1")
    private WebElement address;

    @FindBy(id = "BillingNewAddress_ZipPostalCode")
    private WebElement zip;

    @FindBy(id = "BillingNewAddress_PhoneNumber")
    private WebElement phone;

    @FindBy(css = "input.button-1.new-address-next-step-button")
    private WebElement continueBillingBtn;

    // ── Step 2: Shipping Address ──────────────────────────────────────────────

    @FindBy(css = "#shipping-buttons-container input.button-1")
    private WebElement continueShippingAddressBtn;

    // ── Step 3: Shipping Method ───────────────────────────────────────────────

    @FindBy(css = "input[name='shippingoption']")
    private List<WebElement> shippingOptions;

    @FindBy(css = "input.button-1.shipping-method-next-step-button")
    private WebElement continueShippingMethodBtn;

    // ── Step 4: Payment Method ────────────────────────────────────────────────

    @FindBy(css = "input[name='paymentmethod']")
    private List<WebElement> paymentOptions;

    @FindBy(css = "input.button-1.payment-method-next-step-button")
    private WebElement continuePaymentMethodBtn;

    // ── Step 5: Payment Information (COD - بس Continue) ──────────────────────

    @FindBy(css = "#payment-info-buttons-container input.button-1")
    private WebElement continuePaymentInfoBtn;

    // ── Step 6: Confirm Order ─────────────────────────────────────────────────

    @FindBy(css = "input.button-1.confirm-order-next-step-button")
    private WebElement confirmOrderBtn;

    @FindBy(css = ".section.order-completed .title")
    private WebElement successTitle;

    // =========================================================================
    // ACTIONS
    // =========================================================================

    // ── Step 1 ────────────────────────────────────────────────────────────────

    private void selectNewAddressIfDropdownExists() {
        try {
            wait.until(ExpectedConditions.visibilityOf(billingAddressDropdown));
            Select select = new Select(billingAddressDropdown);
            List<WebElement> options = select.getOptions();
            select.selectByIndex(options.size() - 1);
        } catch (Exception ignored) {}
    }

    public void fillBilling(String fn, String ln, String em,
                            String country, String c,
                            String addr, String z, String ph) {
        selectNewAddressIfDropdownExists();

        waitAndClear(firstName);   firstName.sendKeys(fn);
        waitAndClear(lastName);    lastName.sendKeys(ln);
        waitAndClear(email);       email.sendKeys(em);

        wait.until(ExpectedConditions.elementToBeClickable(countryDropdown));
        new Select(countryDropdown).selectByVisibleText(country);

        wait.until(ExpectedConditions.visibilityOf(city));
        waitAndClear(city);    city.sendKeys(c);
        waitAndClear(address); address.sendKeys(addr);
        waitAndClear(zip);     zip.sendKeys(z);
        waitAndClear(phone);   phone.sendKeys(ph);
    }

    public void fillBilling(String fn, String ln, String em,
                            String c, String addr, String z, String ph) {
        fillBilling(fn, ln, em, "United States", c, addr, z, ph);
    }

    public void continueBilling() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBillingBtn));
        continueBillingBtn.click();
    }

    // ── Step 2 ────────────────────────────────────────────────────────────────

    public void continueShippingAddress() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(continueShippingAddressBtn));
            continueShippingAddressBtn.click();
        } catch (Exception ignored) {}
    }

    // ── Step 3 ────────────────────────────────────────────────────────────────

    public void selectShippingMethod() {
        wait.until(ExpectedConditions.visibilityOfAllElements(shippingOptions));
        if (!shippingOptions.isEmpty()) {
            WebElement option = shippingOptions.get(0);
            wait.until(ExpectedConditions.elementToBeClickable(option));
            if (!option.isSelected()) option.click();
        }
        wait.until(ExpectedConditions.elementToBeClickable(continueShippingMethodBtn));
        continueShippingMethodBtn.click();
    }

    // ── Step 4 ────────────────────────────────────────────────────────────────

    public void selectPayment() {
        wait.until(ExpectedConditions.visibilityOfAllElements(paymentOptions));
        if (!paymentOptions.isEmpty()) {
            WebElement option = paymentOptions.get(0);
            wait.until(ExpectedConditions.elementToBeClickable(option));
            if (!option.isSelected()) option.click();
        }
        wait.until(ExpectedConditions.elementToBeClickable(continuePaymentMethodBtn));
        continuePaymentMethodBtn.click();
    }

    // ── Step 5: Payment Information → Continue بس ────────────────────────────

    public void continuePaymentInfo() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(continuePaymentInfoBtn));
            continuePaymentInfoBtn.click();
        } catch (Exception ignored) {}
    }

    // ── Step 6 ────────────────────────────────────────────────────────────────

    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderBtn));
        confirmOrderBtn.click();
    }

    public boolean isOrderSuccess() {
        try {
            wait.until(ExpectedConditions.visibilityOf(successTitle));
            return successTitle.isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    // ── Helper ────────────────────────────────────────────────────────────────

    private void waitAndClear(WebElement el) {
        wait.until(ExpectedConditions.visibilityOf(el));
        wait.until(ExpectedConditions.elementToBeClickable(el));
        el.clear();
    }
}