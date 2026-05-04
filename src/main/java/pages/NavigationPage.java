package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

import java.util.List;

/**
 * NavigationPage - Page Object Model for site-wide navigation elements.
 *
 * This page class covers elements shared across all pages:
 *  - Top navigation bar (login, logout, cart, wishlist links)
 *  - Category navigation
 *  - Product listing / product detail page
 *
 * Covers Test Cases:
 *  TC25 - Logout from system
 *  TC26 - Navigate through categories
 *  TC27 - Open product details page
 *  TC28 - Logout successfully (session ends)
 */
public class NavigationPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // ──────────────────────────────────────────────────────────────────────────
    // Locators — Top Navigation Bar
    // ──────────────────────────────────────────────────────────────────────────

    // "Log out" link in the top right navigation bar
    @FindBy(css = ".ico-logout")
    private WebElement logoutLink;

    // "Log in" link in the top navigation bar (only visible when logged out)
    @FindBy(css = ".ico-login")
    private WebElement loginLink;

    // "My account" link (top right) — only visible when logged in
    @FindBy(css = ".ico-account")
    private WebElement myAccountLink;

    // Cart link in top navigation (shows item count)
    @FindBy(css = ".ico-cart")
    private WebElement cartLink;

    // Wishlist link in top navigation
    @FindBy(css = ".ico-wishlist")
    private WebElement wishlistLink;

    // ──────────────────────────────────────────────────────────────────────────
    // Locators — Category Navigation (left-side or top menu)
    // ──────────────────────────────────────────────────────────────────────────

    // Category menu items in the top navigation
    @FindBy(css = ".top-menu li > a")
    private List<WebElement> categoryMenuItems;

    // First category link in the top navigation
    @FindBy(css = ".top-menu li:first-child > a")
    private WebElement firstCategoryLink;

    // ──────────────────────────────────────────────────────────────────────────
    // Locators — Product Listing Page
    // ──────────────────────────────────────────────────────────────────────────

    // Product items shown in any listing (search results, category page)
    @FindBy(css = ".product-item")
    private List<WebElement> productItems;

    // First product title link in any product listing
    @FindBy(css = ".product-title a")
    private List<WebElement> productTitleLinks;

    // ──────────────────────────────────────────────────────────────────────────
    // Locators — Product Detail Page
    // ──────────────────────────────────────────────────────────────────────────

    // Product name / title on the product detail page
    @FindBy(css = ".product-name h1")
    private WebElement productDetailName;

    // Product price on detail page
    @FindBy(css = ".product-price span")
    private WebElement productDetailPrice;

    // Product description on detail page
    @FindBy(css = ".full-description")
    private WebElement productDescription;

    // ──────────────────────────────────────────────────────────────────────────
    // Locators — Page Title (reusable across pages)
    // ──────────────────────────────────────────────────────────────────────────

    @FindBy(css = ".page-title h1")
    private WebElement pageTitle;

    /**
     * Constructor — initializes PageFactory elements.
     *
     * @param driver - active WebDriver from test class
     */
    public NavigationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Navigation Action Methods
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Clicks the "Log out" link in the navigation bar.
     * Used in TC25 and TC28 — Logout from system.
     */
    public void clickLogout() {
        wait.waitForClickability(logoutLink);
        logoutLink.click();
    }

    /**
     * Clicks the first category in the navigation menu.
     * Used in TC26 — Navigate through categories.
     */
    public void clickFirstCategory() {
        wait.waitForClickability(firstCategoryLink);
        firstCategoryLink.click();
    }

    /**
     * Gets the text of the first category link.
     * Used to verify category navigation worked (TC26).
     *
     * @return category name
     */
    public String getFirstCategoryName() {
        wait.waitForVisibility(firstCategoryLink);
        return firstCategoryLink.getText();
    }

    /**
     * Clicks the first product in any product listing.
     * Used in TC27 — Open product details page.
     */
    public void clickFirstProduct() {
        wait.waitForVisibility(productTitleLinks.get(0));
        productTitleLinks.get(0).click();
    }

    /**
     * Navigates to the cart page via the top navigation cart link.
     */
    public void clickCartLink() {
        wait.waitForClickability(cartLink);
        cartLink.click();
    }

    /**
     * Navigates to the wishlist page via the top navigation wishlist link.
     */
    public void clickWishlistLink() {
        wait.waitForClickability(wishlistLink);
        wishlistLink.click();
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Getter / Verification Methods
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Checks if the logout link is visible (indicates user IS logged in).
     *
     * @return true if logout link is present (user is logged in)
     */
    public boolean isLogoutLinkVisible() {
        try {
            wait.waitForVisibility(logoutLink);
            return logoutLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if the login link is visible (indicates user is NOT logged in).
     *
     * @return true if login link is visible (user is logged out)
     */
    public boolean isLoginLinkVisible() {
        try {
            wait.waitForVisibility(loginLink);
            return loginLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the page title (h1) from any page.
     * Used to confirm navigation to category page (TC26).
     *
     * @return page title text
     */
    public String getPageTitle() {
        wait.waitForVisibility(pageTitle);
        return pageTitle.getText();
    }

    /**
     * Gets the product name from the product detail page.
     * Used in TC27 to confirm the product details page loaded correctly.
     *
     * @return product name text
     */
    public String getProductDetailName() {
        wait.waitForVisibility(productDetailName);
        return productDetailName.getText();
    }

    /**
     * Checks if the product description section is visible on the detail page.
     * Used in TC27 to verify the product detail page loaded properly.
     *
     * @return true if description is visible
     */
    public boolean isProductDescriptionVisible() {
        try {
            return productDescription.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the number of products visible in the current listing.
     *
     * @return product count
     */
    public int getProductListingCount() {
        try {
            wait.waitForVisibility(productItems.get(0));
            return productItems.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Gets the current URL of the browser.
     * Used in multiple tests to verify redirects (e.g., TC19 - redirect to login).
     *
     * @return current URL string
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}