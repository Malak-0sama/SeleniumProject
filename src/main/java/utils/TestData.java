package utils;

/**
 * TestData - Central repository for all test data used across test classes.
 *
 * WHY A SEPARATE CLASS?
 * - Keeps test data out of test logic (separation of concerns)
 * - Easy to update data in one place when the app changes
 * - Makes tests more readable — "VALID_EMAIL" is clearer than a raw string
 * - Supports data-driven testing when extended
 *
 * NOTE: In a real project, sensitive data (passwords, emails) should come
 * from environment variables or a config file, not hardcoded here.
 */
public class TestData {

    // ──────────────────────────────────────────────────────────────────────────
    // Registration Data
    // ──────────────────────────────────────────────────────────────────────────

    // Valid user data for successful registration
    public static final String VALID_FIRST_NAME    = "Malak";
    public static final String VALID_LAST_NAME     = "Osama";

    // Unique email — timestamp ensures it won't conflict with existing accounts
    public static final String VALID_EMAIL         = "testuser" + System.currentTimeMillis() + "@test.com";
    public static final String VALID_PASSWORD      = "Test@1234";

    // Email that is already registered in the system (used for duplicate email test)
    // NOTE: Pre-register this email once manually, then use it in TC2
    public static final String EXISTING_EMAIL      = "existing.user@test.com";

    // Invalid email formats for validation tests
    public static final String INVALID_EMAIL_NO_AT = "invalidemail.com";
    public static final String INVALID_EMAIL_NO_TLD = "invalid@email";

    // Mismatched password for confirm password test
    public static final String DIFFERENT_PASSWORD  = "Different@9999";

    // ──────────────────────────────────────────────────────────────────────────
    // Login Data
    // ──────────────────────────────────────────────────────────────────────────

    // Pre-existing account for login tests
    // NOTE: Register this account manually once on the site before running login tests
    public static final String LOGIN_EMAIL         = "malkosama2012005@gmail.com";
    public static final String LOGIN_PASSWORD      = "Test@1234";

    // Invalid credentials for negative login test
    public static final String INVALID_LOGIN_EMAIL = "notexist@fake.com";
    public static final String INVALID_PASSWORD    = "WrongPass999";

    // ──────────────────────────────────────────────────────────────────────────
    // Search Data
    // ──────────────────────────────────────────────────────────────────────────

    // A product known to exist on the site
    public static final String VALID_PRODUCT_NAME   = "laptop";

    // A product that does NOT exist (triggers "no results" message)
    public static final String INVALID_PRODUCT_NAME = "xxxxnotaproductxxx";

    // Empty spaces — used to test empty search input validation
    public static final String EMPTY_SPACES         = "   ";

    // ──────────────────────────────────────────────────────────────────────────
    // Checkout / Shipping Data
    // ──────────────────────────────────────────────────────────────────────────

    // Valid shipping details for checkout
    public static final String SHIPPING_FIRST_NAME = "Malak";
    public static final String SHIPPING_LAST_NAME  = "Osama";
    public static final String SHIPPING_EMAIL      = "malak.osama@test.com";
    public static final String SHIPPING_COUNTRY    = "United States";
    public static final String SHIPPING_STATE      = "Texas";
    public static final String SHIPPING_CITY       = "Houston";
    public static final String SHIPPING_ADDRESS    = "123 Automation Street";
    public static final String SHIPPING_ZIP        = "77001";
    public static final String SHIPPING_PHONE      = "5551234567";

    // Invalid / incomplete shipping info for negative test
    public static final String INVALID_CITY        = "12345@@invalid";
    public static final String INVALID_ZIP         = "ABCDE";

    // ──────────────────────────────────────────────────────────────────────────
    // URLs (relative paths)
    // ──────────────────────────────────────────────────────────────────────────

    public static final String REGISTER_URL        = "register";
    public static final String LOGIN_URL           = "login";
    public static final String CART_URL            = "cart";
    public static final String WISHLIST_URL        = "wishlist";
    public static final String CHECKOUT_URL        = "checkout";
    public static final String SEARCH_URL          = "search";

    // A product URL path for direct product page access
    public static final String PRODUCT_URL         = "books";   // Category page with products

    // ──────────────────────────────────────────────────────────────────────────
    // Expected Messages
    // ──────────────────────────────────────────────────────────────────────────

    public static final String REGISTRATION_SUCCESS_TITLE = "Your registration completed";
    public static final String EXISTING_EMAIL_ERROR        = "already exists";
    public static final String PASSWORD_MISMATCH_ERROR     = "password";
    public static final String LOGIN_ERROR_MESSAGE         = "login credentials are incorrect";
    public static final String NO_SEARCH_RESULTS           = "No products were found";
    public static final String WISHLIST_EMPTY_MESSAGE      = "wishlist is empty";
    public static final String ORDER_CONFIRM_TEXT          = "Your order has been successfully processed";
    public static final String CART_EMPTY_MESSAGE          = "Your Shopping Cart is empty";
}