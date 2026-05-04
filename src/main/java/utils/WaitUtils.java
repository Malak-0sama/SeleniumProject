package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * WaitUtils - Centralized utility class for all Explicit Wait operations.
 *
 * WHY EXPLICIT WAITS?
 * - Web pages are dynamic; elements load at different times
 * - Explicit waits are smarter than Thread.sleep() — they stop as soon
 *   as the condition is met, rather than sleeping for the full duration
 * - Using this class keeps wait logic in one place (DRY principle)
 */
public class WaitUtils {

    // The WebDriverWait object — responsible for polling until condition is met
    private final WebDriverWait wait;

    /**
     * Constructor — creates a WebDriverWait with specified timeout.
     *
     * @param driver  - active WebDriver instance
     * @param timeout - max seconds to wait before throwing TimeoutException
     */
    public WaitUtils(WebDriver driver, int timeout) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    /**
     * Constructor with default timeout of 15 seconds.
     *
     * @param driver - active WebDriver instance
     */
    public WaitUtils(WebDriver driver) {
        this(driver, 15);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Visibility Waits
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Waits until a WebElement is VISIBLE on the page.
     * Visible = element is in DOM AND displayed (not hidden).
     *
     * @param element - WebElement to wait for
     * @return the element once visible
     */
    public WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Waits until an element located by the given By locator is VISIBLE.
     *
     * @param locator - By locator strategy (id, xpath, css, etc.)
     * @return the visible WebElement
     */
    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Clickability Waits
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Waits until a WebElement is CLICKABLE.
     * Clickable = visible AND enabled (not disabled).
     *
     * @param element - WebElement to wait for
     * @return the element once clickable
     */
    public WebElement waitForClickability(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Waits until an element located by the given locator is CLICKABLE.
     *
     * @param locator - By locator
     * @return the clickable WebElement
     */
    public WebElement waitForClickability(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Text / URL Condition Waits
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Waits until the page URL CONTAINS the specified text.
     * Useful after navigation or redirects.
     *
     * @param urlFragment - partial URL string to check for
     */
    public void waitForUrlContains(String urlFragment) {
        wait.until(ExpectedConditions.urlContains(urlFragment));
    }

    /**
     * Waits until a specific element CONTAINS the expected text.
     *
     * @param element      - WebElement to check
     * @param expectedText - text the element should contain
     */
    public void waitForTextInElement(WebElement element, String expectedText) {
        wait.until(ExpectedConditions.textToBePresentInElement(element, expectedText));
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Presence Waits
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Waits until an element is PRESENT in the DOM (may not be visible).
     * Useful for hidden elements or elements that are used for data only.
     *
     * @param locator - By locator
     * @return the WebElement once present in DOM
     */
    public WebElement waitForPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Invisibility Waits
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Waits until a specific element is NO LONGER VISIBLE.
     * Useful for waiting for loading spinners or overlays to disappear.
     *
     * @param element - WebElement to wait for disappearance
     */
    public void waitForInvisibility(WebElement element) {
        wait.until(ExpectedConditions.invisibilityOf(element));
    }
}