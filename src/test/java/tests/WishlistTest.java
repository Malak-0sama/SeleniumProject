package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.WishlistPage;
import utils.TestData;

import java.time.Duration;
import java.util.List;

public class WishlistTest extends BaseTest {

    private WishlistPage  wishlistPage;
    private WebDriverWait wait;

    private static final String BOOKS_CATEGORY_URL =
            "https://demowebshop.tricentis.com/books";

    // ─── Setup ────────────────────────────────────────────────────────────────

    @BeforeClass
    public void loginBeforeTests() {
        navigateToPath(TestData.LOGIN_URL);
        new LoginPage(driver).login(TestData.LOGIN_EMAIL, TestData.LOGIN_PASSWORD);
        System.out.println("✔ Logged in successfully before WishlistTests.");
    }

    @BeforeMethod
    public void setupPage() {
        wait         = new WebDriverWait(driver, Duration.ofSeconds(15));
        wishlistPage = new WishlistPage(driver);
    }

    // ─── TC19: Empty Wishlist ─────────────────────────────────────────────────

    @Test(priority = 1, description = "TC19 - Empty Wishlist shows correct message")
    public void testEmptyWishlistMessage() {
        System.out.println("▶ TC19: Verify empty wishlist message");

        navigateToPath(TestData.WISHLIST_URL);
        wishlistPage.clearWishlistIfNotEmpty();

        boolean isEmpty = wishlistPage.isWishlistEmpty();

        Assert.assertTrue(
                isEmpty,
                "TC19 FAILED: Wishlist is not empty. Item count: "
                        + wishlistPage.getWishlistItemCount()
        );

        System.out.println(" TC19 Passed: Empty wishlist confirmed.");
    }

    // ─── TC16: Add to Wishlist ────────────────────────────────────────────────

    @Test(priority = 2, description = "TC16 - Add product to Wishlist")
    public void testAddProductToWishlist() {
        System.out.println(" TC16: Add product to Wishlist");


        navigateToPath(TestData.WISHLIST_URL);
        wishlistPage.clearWishlistIfNotEmpty();

        driver.get(BOOKS_CATEGORY_URL);
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("h2.product-title a")));

        List<WebElement> productLinks =
                driver.findElements(By.cssSelector("h2.product-title a"));

        Assert.assertFalse(
                productLinks.isEmpty(),
                "TC16 PRE-CONDITION FAILED: No products found in books category."
        );


        java.util.List<String> hrefs = new java.util.ArrayList<>();
        for (WebElement link : productLinks) {
            hrefs.add(link.getAttribute("href"));
        }


        String workingProductUrl = null;
        for (String href : hrefs) {
            driver.get(href);
            if (wishlistPage.isAddToWishlistButtonPresent()) {
                workingProductUrl = href;
                System.out.println(" Found product with Wishlist button: " + href);
                break;
            }
            System.out.println(" No Wishlist button on: " + href + " — trying next...");
        }

        Assert.assertNotNull(
                workingProductUrl,
                "TC16 PRE-CONDITION FAILED: No simple product found with Wishlist button."
        );


        wishlistPage.clickAddToWishlist();
        wishlistPage.waitForWishlistSuccessMessage();


        navigateToPath(TestData.WISHLIST_URL);
        int itemCount = wishlistPage.getWishlistItemCount();

        Assert.assertTrue(
                itemCount > 0,
                "TC16 FAILED: Wishlist shows 0 items after adding a product."
        );

        System.out.println("TC16 Passed: Product added. Item count = " + itemCount);
    }

    // ─── TC17: Remove from Wishlist ───────────────────────────────────────────

    @Test(
            priority         = 3,
            description      = "TC17 - Remove product from Wishlist",
            dependsOnMethods = "testAddProductToWishlist"
    )
    public void testRemoveProductFromWishlist() {
        System.out.println(" TC17: Remove product from Wishlist");

        navigateToPath(TestData.WISHLIST_URL);

        int countBefore = wishlistPage.getWishlistItemCount();
        Assert.assertTrue(
                countBefore > 0,
                "TC17 PRE-CONDITION FAILED: Wishlist is empty — TC16 must pass first."
        );

        wishlistPage.removeFirstWishlistItem();

        boolean empty = wishlistPage.isWishlistEmpty();
        Assert.assertTrue(
                empty,
                "TC17 FAILED: Wishlist is NOT empty after removing the item."
        );

        System.out.println(" TC17 Passed: Item removed; wishlist is now empty.");
    }
}