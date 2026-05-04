package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NavigationPage;
import utils.TestData;

/**
 * NavigationTest - Test class covering System and Navigation test cases.
 *
 * Maps to Test Cases:
 *  TC25 - Logout from system (secure logout)
 *  TC26 - Navigate through categories
 *  TC27 - Open product details page
 *  TC28 - Logout successfully (session ends — Bug #9 scenario)
 */
public class NavigationTest extends BaseTest {

    private NavigationPage navigationPage;

    /**
     * @BeforeClass: Login before running navigation tests.
     * TC25 and TC28 require the user to be logged in first.
     */
    @BeforeClass
    public void loginForNavigationTests() {
        navigateToPath(TestData.LOGIN_URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestData.LOGIN_EMAIL, TestData.LOGIN_PASSWORD);
        System.out.println(" Logged in for NavigationTests.");
    }

    /**
     * @BeforeMethod: Navigate to home and initialize page object before each test.
     */
    @BeforeMethod
    public void initNavigationPage() {
        navigateTo(BASE_URL);
        navigationPage = new NavigationPage(driver);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC26 — Navigate through categories
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC26: Verifies that a user can navigate through product categories
     * using the navigation menu.
     *
     * Preconditions: Home page is open.
     * Steps:
     *  1. Open a category from the navigation menu
     *
     * Expected Result: The selected category page should open successfully.
     */
    @Test(priority = 1, description = "TC26 - Navigate through categories")
    public void testNavigateThroughCategories() {
        System.out.println(" Running TC26: Navigate through categories");

        String firstCategoryName = navigationPage.getFirstCategoryName();
        System.out.println("   Clicking category: " + firstCategoryName);

        navigationPage.clickFirstCategory();

        String pageTitle = navigationPage.getPageTitle();
        Assert.assertFalse(
                pageTitle.isEmpty(),
                "TC26 FAILED: Category page title is empty after navigation"
        );

        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(
                currentUrl.equals(BASE_URL),
                "TC26 FAILED: URL did not change after clicking category. Still at: " + currentUrl
        );

        System.out.println("TC26 Passed: Navigated to category: '" + pageTitle + "'. URL: " + currentUrl);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC27 — Open product details page
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC27: Verifies that clicking on a product opens its detail page correctly.
     *
     * Preconditions: Products are available in a listing.
     * Steps:
     *  1. Open any product from a product listing
     *
     * Expected Result: Product details page should display correctly.
     */
    @Test(priority = 2, description = "TC27 - Open product details page")
    public void testOpenProductDetailsPage() {
        System.out.println(" Running TC27: Open product details page");

        navigateTo("http://demowebshop.tricentis.com/books");

        navigationPage.clickFirstProduct();

        String productName = navigationPage.getProductDetailName();
        Assert.assertFalse(
                productName.isEmpty(),
                "TC27 FAILED: Product name is empty on the details page"
        );

        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(
                currentUrl.contains("/books") || currentUrl.equals(BASE_URL),
                "TC27 FAILED: URL did not change to a product detail page. URL: " + currentUrl
        );

        System.out.println(" TC27 Passed: Product detail page opened. Product: '" + productName + "'");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC25 — Secure logout from system
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC25: Verifies that the user can log out from the system securely.
     *
     * Preconditions: User is logged in.
     * Steps:
     *  1. Click the "Log out" link
     *
     * Expected Result: User should be logged out successfully.
     */
    @Test(priority = 3, description = "TC25 - Secure logout")
    public void testLogoutFromSystem() {
        System.out.println(" Running TC25: Secure logout from system");

        boolean isLoggedIn = navigationPage.isLogoutLinkVisible();
        if (!isLoggedIn) {
            // Re-login if session was lost in previous tests
            navigateToPath(TestData.LOGIN_URL);
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(TestData.LOGIN_EMAIL, TestData.LOGIN_PASSWORD);
            navigateTo(BASE_URL);
        }

        navigationPage.clickLogout();

        boolean isLoginLinkVisible = navigationPage.isLoginLinkVisible();
        Assert.assertTrue(
                isLoginLinkVisible,
                "TC25 FAILED: Login link is not visible after logout — user may still be logged in"
        );

        // Also verify logout link is gone
        boolean isLogoutLinkGone = !navigationPage.isLogoutLinkVisible();
        Assert.assertTrue(
                isLogoutLinkGone,
                "TC25 FAILED: Logout link is still visible — user session may not have ended"
        );

        System.out.println("TC25 Passed: User logged out. Login link visible, Logout link gone.");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC28 — Logout successfully and verify session ends
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC28: Verifies that logging out ends the user's session so that
     * protected pages cannot be accessed after logout.
     *
     * Steps:
     *  1. Click logout
     *  2. Send logout request (attempt to access protected page)
     *
     * Expected Result: User should logout successfully and be redirected
     * to login or home page when trying to access protected resources.
     *
     * NOTE: Related to Bug #9 — "Logout does not end user session properly".
     */
    @Test(priority = 4, description = "TC28 - Logout ends session properly (Bug #9 scenario)")
    public void testLogoutEndsSessionProperly() {
        System.out.println("▶ Running TC28: Logout ends session properly (Bug #9)");

        navigateToPath(TestData.LOGIN_URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestData.LOGIN_EMAIL, TestData.LOGIN_PASSWORD);
        navigateTo(BASE_URL);

        navigationPage.clickLogout();

        navigateTo("http://demowebshop.tricentis.com/customer/info");

        String currentUrl = driver.getCurrentUrl().toLowerCase();
        boolean redirectedToLogin = currentUrl.contains("login");

        Assert.assertTrue(
                redirectedToLogin,
                "TC28 FAILED (Bug #9 confirmed): After logout, user can STILL access protected page! " +
                        "Expected redirect to login page, but got: " + currentUrl
        );

        System.out.println(" TC28 Passed: Session ended properly. Redirected to: " + currentUrl);
    }
}