package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

import java.util.List;

/**
 * CartPage - Page Object Model for the Shopping Cart page.
 * URL: http://demowebshop.tricentis.com/cart
 *
 * Covers Test Cases:
 *  TC12 - Add product to cart
 *  TC13 - Remove product from cart
 *  TC14 - Update cart quantity
 *  TC15 - Add same product multiple times
 */
public class CartPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // ──────────────────────────────────────────────────────────────────────────
    // Locators
    // ──────────────────────────────────────────────────────────────────────────

    // "Add to Cart" button on a product detail page
    @FindBy(css = "input[id^='add-to-cart-button']")
    private WebElement addToCartButton;
    // Shopping cart item rows
    @FindBy(css = ".cart-item-row")
    private List<WebElement> cartItems;

    // Remove checkbox next to each cart item (check to mark for removal)
    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/form/table/tbody/tr/td[1]/input")
    private List<WebElement> removeCheckboxes;

    // Quantity input fields for each cart item
    @FindBy(css = ".qty-input")
    private List<WebElement> quantityInputs;

    // "Update Shopping Cart" button
    @FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/form/div[1]/div/input[1]")
    private WebElement updateCartButton;

    // Cart subtotal/total amount
    @FindBy(css = ".order-subtotal .product-price")
    private WebElement cartSubtotal;

    // "Shopping cart is empty" message
    @FindBy(css = ".no-data")
    private WebElement emptyCartMessage;

    // Cart quantity displayed in the top navigation bar
    @FindBy(css = ".cart-qty")
    private WebElement cartQtyBadge;

    // "Proceed to Checkout" button inside the cart
    @FindBy(id = "checkout")
    private WebElement proceedToCheckoutButton;

    // Success notification bar that appears after adding to cart
    @FindBy(css = "#bar-notification .content")
    private WebElement notificationBar;

    /**
     * Constructor — initializes PageFactory elements.
     *
     * @param driver - active WebDriver from test class
     */
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Action Methods
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Clicks "Add to Cart" on the current product page.
     * Works for most simple products that have a direct Add to Cart button.
     */
    public void clickAddToCart() {
        wait.waitForClickability(addToCartButton);
        addToCartButton.click();

        try {
            wait.waitForVisibility(notificationBar);
        } catch (Exception ignored) {}
    }
    public void removeAllItems() {
        if (removeCheckboxes.size() > 0) {
            for (WebElement checkbox : removeCheckboxes) {
                wait.waitForClickability(checkbox);
                checkbox.click();
            }
            clickUpdateCart();
        }
    }



    public void clickCheckout() {
        wait.waitForClickability(proceedToCheckoutButton);
        proceedToCheckoutButton.click();
    }
    /**
     * Marks the first item in cart for removal by clicking its remove checkbox.
     * Used in TC13 — Remove product from cart.
     */
    public void removeFirstCartItem() {
        wait.waitForVisibility(removeCheckboxes.get(0));
        removeCheckboxes.get(0).click();
    }

    /**
     * Clicks the "Update Shopping Cart" button.
     * Triggers the cart to refresh with updated quantities or removals.
     */
    public void clickUpdateCart() {
        wait.waitForClickability(updateCartButton);
        updateCartButton.click();
    }

    /**
     * Updates the quantity of the first item in the cart.
     * Clears the current value and types the new quantity.
     *
     * @param quantity - new quantity to set (as String)
     */
    public void updateFirstItemQuantity(String quantity) {
        wait.waitForVisibility(quantityInputs.get(0));
        quantityInputs.get(0).clear();
        quantityInputs.get(0).sendKeys(quantity);
    }

    /**
     * Gets the current quantity value of the first item in cart.
     * Used in TC14 and TC15 to verify quantity was updated correctly.
     *
     * @return quantity as integer
     */
    public int getFirstItemQuantity() {
        wait.waitForVisibility(quantityInputs.get(0));
        String qtyValue = quantityInputs.get(0).getAttribute("value");
        return Integer.parseInt(qtyValue);
    }

    /**
     * Clicks "Proceed to Checkout" from the cart page.
     * Used in the checkout flow tests.
     */
    public void clickProceedToCheckout() {
        wait.waitForClickability(proceedToCheckoutButton);
        proceedToCheckoutButton.click();
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Getter / Verification Methods
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Gets the number of items currently in the cart.
     * Used in TC12 to confirm an item was added.
     *
     * @return count of cart item rows
     */
    public int getCartItemCount() {
        try {
            wait.waitForVisibility(cartItems.get(0));
            return cartItems.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Gets the text of the empty cart message.
     * Used in TC24 — Checkout with empty cart.
     *
     * @return empty cart message text in lowercase
     */
    public String getEmptyCartMessage() {
        wait.waitForVisibility(emptyCartMessage);
        return emptyCartMessage.getText().toLowerCase();
    }

    /**
     * Checks if the cart is currently empty.
     *
     * @return true if empty cart message is displayed
     */
    public boolean isCartEmpty() {
        try {
            wait.waitForVisibility(emptyCartMessage);
            return emptyCartMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the cart quantity badge number from the navigation bar.
     * e.g., "(2)" means 2 items in cart.
     *
     * @return cart quantity as shown in nav bar
     */
    public String getCartBadgeText() {
        wait.waitForVisibility(cartQtyBadge);
        return cartQtyBadge.getText();
    }

    /**
     * Gets the add-to-cart notification text.
     *
     * @return notification bar text
     */
    public String getNotificationText() {
        try {
            wait.waitForVisibility(notificationBar);
            return notificationBar.getText().toLowerCase();
        } catch (Exception e) {
            return "";
        }
    }
}