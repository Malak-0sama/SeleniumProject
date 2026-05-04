package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import utils.TestData;

/** Test Cases:
 *  TC12 - Add product to cart
 *  TC13 - Remove product from cart
 *  TC14 - Update cart quantity
 *  TC15 - Add same product multiple times (Bug #2 and #3 scenario)
 */
public class CartTest extends BaseTest {

    private CartPage cartPage;

    // Direct URL to a book
    private static final String SIMPLE_PRODUCT_URL =
            "http://demowebshop.tricentis.com/fiction";

    private static final String PRODUCT_PAGE_URL =
            "https://demowebshop.tricentis.com/141-inch-laptop";

    /**
     * @BeforeClass: Log in once before all cart tests run.
     */
    @BeforeClass
    public void loginBeforeCartTests() {
        // Navigate to login page and log in
        navigateToPath(TestData.LOGIN_URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestData.LOGIN_EMAIL, TestData.LOGIN_PASSWORD);
        System.out.println(" Logged in before CartTests.");
    }

    /**
     * @BeforeMethod: Initialize CartPage before each test.
     */
    @BeforeMethod
    public void initCartPage() {
        cartPage = new CartPage(driver);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC12 — Add product to cart
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC12: Verifies that a product can be added to the shopping cart.
     * Preconditions: Product page is open.
     * Steps:
     *  1. Open a product page
     *  2. Click "Add to Cart"
     * Expected Result: Product should be added successfully to the cart.
     */
    @Test(priority = 1, description = "TC12 - Add product to cart")
    public void testAddProductToCart() {
        System.out.println(" Running TC12: Add product to cart");

        navigateTo(PRODUCT_PAGE_URL);
        cartPage.clickAddToCart();
        navigateToPath(TestData.CART_URL);
        int cartItemCount = cartPage.getCartItemCount();
        Assert.assertTrue(
                cartItemCount > 0,
                "TC12 FAILED: No items in cart after clicking Add to Cart. Count: " + cartItemCount
        );

        System.out.println(" TC12 Passed: Product added to cart. Items in cart: " + cartItemCount);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC13 — Remove product from cart
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC13: Verifies that a product can be removed from the shopping cart.
     * Preconditions: Cart contains at least one product (TC12 must run first).
     * Steps:
     *  1. Open the cart
     *  2. Select remove checkbox for the item
     *  3. Click "Update Cart"
     * Expected Result: Selected product should be removed from the cart.
     * NOTE: This test depends on TC12 having added an item.
     * priority=2 ensures it runs after TC12.
     */
    @Test(priority = 2, description = "TC13 - Remove product from cart", dependsOnMethods = "testAddProductToCart")
    public void testRemoveProductFromCart() {

        System.out.println(" Running TC13: Remove product from cart");


        navigateToPath(TestData.CART_URL);
        int initialCount = cartPage.getCartItemCount();
        System.out.println("Initial cart count: " + initialCount);
        if (initialCount == 0) {

            System.out.println("Cart is empty → adding product first...");

            navigateTo("https://demowebshop.tricentis.com/14-1-inch-laptop");
            cartPage.clickAddToCart();

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            navigateToPath(TestData.CART_URL);

            initialCount = cartPage.getCartItemCount();
            System.out.println("Cart count after adding: " + initialCount);

            Assert.assertTrue(initialCount > 0,
                    "TC13 FAILED: Product was not added to cart");
        }

        Assert.assertTrue(cartPage.getCartItemCount() > 0,
                "TC13 FAILED: No items in cart to remove");

        cartPage.removeFirstCartItem();
        cartPage.clickUpdateCart();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        int finalCount = cartPage.getCartItemCount();
        System.out.println("Final cart count: " + finalCount);

        Assert.assertEquals(
                finalCount,
                0,
                "TC13 FAILED: Cart is not empty after removal"
        );

        System.out.println(" TC13 Passed: Product removed successfully");
    }
    // ──────────────────────────────────────────────────────────────────────────
    // TC14 — Update cart quantity
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC14: Verifies that the product quantity in the cart can be updated.
     * Preconditions: Cart contains at least one product.
     * Steps:
     *  1. Change the quantity value in the cart
     *  2. Click "Update Cart"
     * Expected Result: Cart quantity and total should update successfully.
     * NOTE: Related to Bug #2 — "Cart quantity not updated correctly".
     */
    @Test(priority = 3, description = "TC14 - Update cart quantity (Bug #2 scenario)")
    public void testUpdateCartQuantity() {
        System.out.println(" Running TC14: Update cart quantity");

        navigateTo(PRODUCT_PAGE_URL);
        cartPage.clickAddToCart();
        navigateToPath(TestData.CART_URL);

        cartPage.updateFirstItemQuantity("2");
        cartPage.clickUpdateCart();

        navigateToPath(TestData.CART_URL);

        int updatedQty = cartPage.getFirstItemQuantity();
        Assert.assertEquals(
                updatedQty,
                2,
                "TC14 FAILED (Bug #2): Cart quantity was NOT updated. " +
                        "Expected 2, but found: " + updatedQty
        );

        System.out.println(" TC14 Passed: Cart quantity updated to: " + updatedQty);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC15 — Add same product multiple times
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC15: Verifies that adding the same product multiple times correctly
     * increases its quantity (instead of creating a duplicate separate entry).
     * Preconditions: The product is available.
     * Steps:
     *  1. Add the same product to the cart multiple times
     * Expected Result: Product quantity should increase — NOT a separate new item row.
     * NOTE: Related to Bug #3 — "Duplicate product added separately in cart".
     */
    @Test(priority = 4, description = "TC15 - Add same product multiple times (Bug #3 scenario)")
    public void testAddSameProductMultipleTimes() {
        System.out.println(" Running TC15: Add same product multiple times");

        navigateToPath(TestData.CART_URL);

        navigateTo(PRODUCT_PAGE_URL);
        cartPage.clickAddToCart();

        navigateTo(PRODUCT_PAGE_URL);
        cartPage.clickAddToCart();

        navigateToPath(TestData.CART_URL);
        int itemRowCount = cartPage.getCartItemCount();

        // NOTE: If this assertion FAILS, it confirms Bug #3
        Assert.assertEquals(
                itemRowCount,
                1,
                "TC15 FAILED (Bug #3 confirmed): Same product appears as " + itemRowCount
                        + " separate row(s) in cart instead of 1 row with quantity 2."
        );

        if (itemRowCount == 1) {
            int quantity = cartPage.getFirstItemQuantity();
            Assert.assertTrue(
                    quantity >= 2,
                    "TC15 FAILED: Expected quantity >= 2 for repeated product, but got: " + quantity
            );
            System.out.println(" TC15 Passed: Same product consolidated into 1 row with qty: " + quantity);
        }
    }
}