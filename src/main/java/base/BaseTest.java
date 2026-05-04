package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.*;

import java.time.Duration;

/**
 * BaseTest - Foundation class for all test classes.
 *
 * Responsibilities:
 *  - Initialize and configure WebDriver (Chrome or Firefox)
 *  - Navigate to the base URL before tests
 *  - Tear down the driver after tests complete
 *
 * All test classes MUST extend this class to inherit driver setup.
 */
public class BaseTest {

    // Shared WebDriver instance — accessible by all subclasses (test classes)
    protected WebDriver driver;

    // Base URL of the application under test
    protected static final String BASE_URL = "http://demowebshop.tricentis.com/";

    // Default implicit wait timeout in seconds
    protected static final int IMPLICIT_WAIT = 10;

    // Default explicit wait timeout in seconds
    protected static final int EXPLICIT_WAIT = 15;

    /**
     * @param browser - can be "chrome" or "firefox", default is "chrome"
     *                (configurable via testng.xml parameters)
     * @BeforeClass: Runs ONCE before all test methods in a class.
     * Initializes the browser and opens the base URL.
     */
    @BeforeClass
    @Parameters({"browser"})
    public void setUp(@Optional("chrome") String browser) {
        driver = initializeDriver(browser);

        // Set implicit wait — applies globally to all element lookups
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));

        // Maximize browser window for consistent test runs
        driver.manage().window().maximize();

        // Navigate to the home page
        driver.get(BASE_URL);

        System.out.println(" Browser launched: " + browser.toUpperCase());
        System.out.println(" Navigated to: " + BASE_URL);
    }


    /**
     * Initializes the correct WebDriver based on the browser parameter.
     *
     * @param browser - "chrome" or "firefox"
     * @return configured WebDriver instance
     */
    private WebDriver initializeDriver(String browser) {
        switch (browser.toLowerCase()) {

            case "firefox":
                // WebDriverManager automatically downloads & manages geckodriver
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                // Uncomment below line to run headless (no UI) for CI pipelines
                // firefoxOptions.addArguments("--headless");
                return new FirefoxDriver(firefoxOptions);

            case "chrome":
            default:
                // WebDriverManager automatically downloads & manages chromedriver
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                // Disable Chrome's automation info bar
                chromeOptions.addArguments("--disable-infobars");
                // Avoid sandbox issues on Linux/CI
                chromeOptions.addArguments("--no-sandbox");
                chromeOptions.addArguments("--disable-dev-shm-usage");
                // Uncomment below to run headless (no browser window)
                // chromeOptions.addArguments("--headless");
                return new ChromeDriver(chromeOptions);
        }
    }

    /**
     * @AfterClass: Runs ONCE after all test methods in a class complete.
     * Quits the browser and cleans up resources.
     */
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Closes all browser windows and ends the WebDriver session
            System.out.println("✅ Browser closed successfully.");
        }
    }


    /**
     * Helper method to navigate to any URL.
     * Used by test classes when they need to navigate to a specific page.
     *
     * @param url - full URL to navigate to
     */
    protected void navigateTo(String url) {
        driver.get(url);
    }

    /**
     * Helper method to navigate to a path relative to BASE_URL.
     *
     * @param path - relative path e.g. "/login" or "/register"
     */
    protected void navigateToPath(String path) {
        driver.get(BASE_URL + path);
    }
}