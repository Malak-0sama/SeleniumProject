package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SearchPage;
import utils.TestData;

/**
 * SearchTest - Test class covering all Search test cases.
 *
 * Maps to Test Cases:
 *  TC9  - Search for a valid product (results should appear)
 *  TC10 - Search for an invalid product (no results)
 *  TC11 - Search with empty spaces (system rejects or shows no results)
 */
public class SearchTest extends BaseTest {

    private SearchPage searchPage;

    /**
     * @BeforeMethod: Navigates to the Home page before each search test.
     * The search box is in the header, accessible from the home page.
     */
    @BeforeMethod
    public void navigateToHomePage() {
        navigateTo(BASE_URL);
        searchPage = new SearchPage(driver);
        System.out.println(" Navigated to Home page for search test.");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC9 — Search for a valid product
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC9: Verifies that searching for a valid product name returns results.
     *
     * Preconditions: Home page is open.
     * Steps:
     *  1. Enter a valid product name in the search field
     *  2. Click the search button
     *
     * Expected Result: Related products should appear in search results.
     */
    @Test(priority = 1, description = "TC9 - Search for valid product")
    public void testSearchValidProduct() {
        System.out.println(" Running TC9: Search for valid product — '" + TestData.VALID_PRODUCT_NAME + "'");

        searchPage.searchFromHeader(TestData.VALID_PRODUCT_NAME);

        int resultsCount = searchPage.getSearchResultsCount();
        Assert.assertTrue(
                resultsCount > 0,
                "TC9 FAILED: No search results returned for valid product: '"
                        + TestData.VALID_PRODUCT_NAME + "'"
        );

        System.out.println(" TC9 Passed: " + resultsCount + " result(s) found for '"
                + TestData.VALID_PRODUCT_NAME + "'.");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC10 — Search for an invalid product
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC10: Verifies that searching for a non-existent product shows no results.
     *
     * Preconditions: Home page is open.
     * Steps:
     *  1. Enter an invalid (non-existent) product name
     *  2. Click the search button
     *
     * Expected Result: System should display a "no results" message.
     */
    @Test(priority = 2, description = "TC10 - Search for invalid product")
    public void testSearchInvalidProduct() {
        System.out.println("Running TC10: Search for invalid product — '"
                + TestData.INVALID_PRODUCT_NAME + "'");

        searchPage.searchFromHeader(TestData.INVALID_PRODUCT_NAME);

        boolean noResultsShown = searchPage.isNoResultsMessageDisplayed();
        Assert.assertTrue(
                noResultsShown,
                "TC10 FAILED: 'No results' message not shown for invalid product: '"
                        + TestData.INVALID_PRODUCT_NAME + "'"
        );

        String noResultsText = searchPage.getNoResultsMessage();
        System.out.println(" TC10 Passed: No results message shown: " + noResultsText);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC11 — Search with empty spaces
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * TC11: Verifies that searching with only empty spaces is rejected or shows no results.
     *
     * Preconditions: Home page is open.
     * Steps:
     *  1. Enter only whitespace characters in the search field
     *  2. Click the search button
     *
     * Expected Result: System should reject the empty search or display no results.
     *
     * NOTE: This test is associated with Bug #1 from the defects list.
     * The actual behavior may be that the search loads with an empty query
     * instead of rejecting it — the test documents both scenarios.
     */
    @Test(priority = 3, description = "TC11 - Search with empty spaces (Bug #1)")
    public void testSearchWithEmptySpaces() {
        System.out.println(" Running TC11: Search with empty spaces (Bug #1 scenario)");

        searchPage.searchFromHeader(TestData.EMPTY_SPACES);

        boolean noResultsShown    = searchPage.isNoResultsMessageDisplayed();
        int resultsCount          = searchPage.getSearchResultsCount();

        boolean behaviorIsCorrect = noResultsShown || resultsCount == 0;

        Assert.assertTrue(
                behaviorIsCorrect,
                "TC11 FAILED (Bug #1 confirmed): System returned " + resultsCount
                        + " result(s) for empty spaces search. Expected rejection or 0 results."
        );

        System.out.println(" TC11 Passed: Empty search handled correctly.");
        System.out.println("   No results message shown: " + noResultsShown);
        System.out.println("   Results count: " + resultsCount);
    }
}
