package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import utils.TestData;

import java.time.Duration;

public class CheckoutTest extends BaseTest {

    private CartPage      cart;
    private CheckoutPage  checkout;
    private WebDriverWait wait;

    private static final String PRODUCT_URL =
            "https://demowebshop.tricentis.com/black-white-diamond-heart";

    @BeforeMethod
    public void setup() {
        wait     = new WebDriverWait(driver, Duration.ofSeconds(15));
        cart     = new CartPage(driver);
        checkout = new CheckoutPage(driver);

        navigateToPath(TestData.CART_URL);
        try { cart.removeAllItems(); } catch (Exception ignored) {}
    }

    @Test
    public void testCompleteCheckout() {

        // 1. Login
        navigateToPath(TestData.LOGIN_URL);
        new LoginPage(driver).login(TestData.LOGIN_EMAIL, TestData.LOGIN_PASSWORD);

        // 2. Add product
        navigateTo(PRODUCT_URL);
        cart.clickAddToCart();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".bar-notification.success")));

        // 3. Go to cart
        navigateToPath(TestData.CART_URL);

        // 4. Accept terms if shown
        try {
            WebElement terms = driver.findElement(By.id("termsofservice"));
            if (!terms.isSelected()) terms.click();
        } catch (Exception ignored) {}

        // 5. Click checkout
        cart.clickCheckout();
        wait.until(ExpectedConditions.urlContains("checkout"));

        // Step 1 - Billing Address
        checkout.fillBilling(
                "Test", "User",
                TestData.LOGIN_EMAIL,
                "United States",
                "New York",
                "123 Main St",
                "10001",
                "0100000000"
        );
        checkout.continueBilling();

        // Step 2 - Shipping Address
        checkout.continueShippingAddress();

        // Step 3 - Shipping Method
        checkout.selectShippingMethod();

        // Step 4 - Payment Method
        checkout.selectPayment();

        // Step 5 - Payment Information (COD → Continue)
        checkout.continuePaymentInfo();

        // Step 6 - Confirm Order
        checkout.confirmOrder();

        // Assert
        Assert.assertTrue(
                checkout.isOrderSuccess(),
                "Order completion page was not displayed after confirming order."
        );
    }
}