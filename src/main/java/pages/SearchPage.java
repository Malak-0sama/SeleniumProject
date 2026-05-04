package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

import java.util.List;

/**
 * SearchPage - Page Object Model for the Search functionality.
 *
 * The search bar is accessible from any page (it's in the header).
 * This page object handles both the search input in the header AND
 * the search results page.
 *
 * Covers Test Cases: TC9 (valid search), TC10 (invalid search), TC11 (empty search)
 */
public class SearchPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // ──────────────────────────────────────────────────────────────────────────
    // Locators
    // ──────────────────────────────────────────────────────────────────────────

    // Search input field in the header (present on all pages)
    @FindBy(id = "small-searchterms")
    private WebElement searchInput;

    // Search submit button in the header
    @FindBy(css = ".search-box-button")
    private WebElement searchButton;

    // Advanced search input on the dedicated search page
    @FindBy(id = "q")
    private WebElement advancedSearchInput;

    // Search button on the dedicated search page
    @FindBy(css = ".search-input button[type='submit']")
    private WebElement advancedSearchButton;

    // List of product items in search results
    @FindBy(css = ".product-item")
    private List<WebElement> searchResultItems;

    // "No results" message shown when search returns nothing
    @FindBy(className = "search-results")
    private WebElement noResultsMessage;

    // Search results page title (h1)
    @FindBy(css = ".page-title h1")
    private WebElement pageTitle;

    // Product titles in search results — used to verify relevant results appear
    @FindBy(css = ".product-title a")
    private List<WebElement> productTitles;

    /**
     * Constructor — initializes PageFactory elements.
     *
     * @param driver - active WebDriver from test class
     */
    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Action Methods
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Searches using the header search box (available on all pages).
     * Clears the field, types the search term, and clicks Search.
     *
     * @param searchTerm - the term to search for
     */
    public void searchFromHeader(String searchTerm) {
        wait.waitForVisibility(searchInput);
        searchInput.clear();
        searchInput.sendKeys(searchTerm);
        wait.waitForClickability(searchButton);
        searchButton.click();
    }

    /**
     * Searches using the dedicated search page's search input.
     *
     * @param searchTerm - the term to search for
     */
    public void searchFromSearchPage(String searchTerm) {
        wait.waitForVisibility(advancedSearchInput);
        advancedSearchInput.clear();
        advancedSearchInput.sendKeys(searchTerm);
        wait.waitForClickability(advancedSearchButton);
        advancedSearchButton.click();
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Getter Methods
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Gets the number of search result items returned.
     * Used in TC9 to verify results appeared (count > 0).
     *
     * @return number of product items in results
     */
    public int getSearchResultsCount() {
        try {
            wait.waitForVisibility(searchResultItems.get(0));
        } catch (Exception e) {
            // If no results found, list will be empty — return 0
            return 0;
        }
        return searchResultItems.size();
    }

    /**
     * Gets the "no results" message text.
     * Used in TC10 — invalid product search.
     *
     * @return no-results message text in lowercase
     */
    public String getNoResultsMessage() {
        wait.waitForVisibility(noResultsMessage);
        return noResultsMessage.getText().toLowerCase();
    }

    /**
     * Checks if the no-results message is displayed.
     * Used to verify TC10 — invalid product gives no results.
     *
     * @return true if "no results" message is visible
     */
    public boolean isNoResultsMessageDisplayed() {
        try {
            wait.waitForVisibility(noResultsMessage);
            return noResultsMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the current page title text.
     * Used to confirm we're on the search results page.
     *
     * @return page title text
     */
    public String getPageTitle() {
        wait.waitForVisibility(pageTitle);
        return pageTitle.getText();
    }

    /**
     * Gets the text of the first product title in results.
     * Used in TC9 to verify results are related to the search term.
     *
     * @return first product title text in lowercase
     */
    public String getFirstProductTitle() {
        if (!productTitles.isEmpty()) {
            return productTitles.get(0).getText().toLowerCase();
        }
        return "";
    }

    /**
     * Checks if search results are displayed (at least 1 result).
     *
     * @return true if results are present
     */
    public boolean areResultsDisplayed() {
        return getSearchResultsCount() > 0;
    }
}