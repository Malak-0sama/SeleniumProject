# 🧪 Demo Web Shop — Selenium TestNG Automation Framework
import org.openqa.selenium.chrome.ChromeOptions;

**Website Under Test:** http://demowebshop.tricentis.com/  
**Framework:** Selenium WebDriver 4 + Java + TestNG  
**Pattern:** Page Object Model (POM)

---

## 📁 Project Structure

```
DemoWebShopAutomation/
│
├── pom.xml                          ← Maven dependencies & build config
│
├── src/
│   ├── main/java/
│   │   ├── base/
│   │   │   └── BaseTest.java        ← Driver setup, teardown, base URL
│   │   │
│   │   ├── pages/                   ← Page Object classes (one per page)
│   │   │   ├── RegisterPage.java    ← Registration page locators & actions
│   │   │   ├── LoginPage.java       ← Login page locators & actions
│   │   │   ├── SearchPage.java      ← Search functionality
│   │   │   ├── CartPage.java        ← Shopping cart page
│   │   │   ├── WishlistPage.java    ← Wishlist page
│   │   │   ├── CheckoutPage.java    ← Multi-step checkout flow
│   │   │   └── NavigationPage.java  ← Navigation, product pages, logout
│   │   │
│   │   └── utils/
│   │       ├── WaitUtils.java       ← Explicit wait helpers
│   │       └── TestData.java        ← All test data constants
│   │
│   └── test/
│       ├── java/tests/              ← Test classes (one per feature)
│       │   ├── RegisterTest.java    ← TC1–TC5  (5 test cases)
│       │   ├── LoginTest.java       ← TC6–TC8  (3 test cases)
│       │   ├── SearchTest.java      ← TC9–TC11 (3 test cases)
│       │   ├── CartTest.java        ← TC12–TC15 (4 test cases)
│       │   ├── WishlistTest.java    ← TC16–TC17 (2 test cases + Scenario 19)
│       │   ├── CheckoutTest.java    ← TC18–TC24 (7 test cases)
│       │   └── NavigationTest.java  ← TC25–TC28 (4 test cases)
│       │
│       └── resources/
│           └── testng.xml           ← TestNG suite configuration
```

---

## ✅ Test Case Coverage

| Test Class        | Test Cases Covered                   | Count |
|-------------------|--------------------------------------|-------|
| RegisterTest      | TC1, TC2, TC3, TC4, TC5             | 5     |
| LoginTest         | TC6, TC7, TC8                        | 3     |
| SearchTest        | TC9, TC10, TC11                      | 3     |
| CartTest          | TC12, TC13, TC14, TC15               | 4     |
| WishlistTest      | TC16, TC17 + Scenario 19             | 3     |
| CheckoutTest      | TC18, TC19, TC20, TC21, TC22, TC23, TC24 | 7 |
| NavigationTest    | TC25, TC26, TC27, TC28               | 4     |
| **TOTAL**         |                                      | **29**|

---

## 🔧 Prerequisites

Before running the project, ensure you have:

1. **Java JDK 11+** installed  
   Verify: `java -version`

2. **Maven 3.6+** installed  
   Verify: `mvn -version`

3. **Google Chrome** (latest) or **Firefox** installed

4. **Internet connection** (WebDriverManager downloads the driver automatically)

---

## ⚙️ First-Time Setup (IMPORTANT)

### Step 1 — Create the Pre-Registered Test Account

Several tests (Login, Cart, Wishlist, Checkout, Navigation) require a pre-existing account.

1. Go to: http://demowebshop.tricentis.com/register
2. Register with:
    - **Email:** `automation.tester@test.com`
    - **Password:** `Test@1234`
3. Open `src/main/java/utils/TestData.java` and confirm these values match `LOGIN_EMAIL` and `LOGIN_PASSWORD`

### Step 2 — Create the "Existing Email" Account (for TC2)

For TC2 (Register with existing email), register this email once:
- **Email:** `existing.user@test.com`
- This should match `TestData.EXISTING_EMAIL`

---

## 🚀 How to Run the Tests

### Option A — Run via Maven (Recommended)

```bash
# Clone / download the project, then:
cd DemoWebShopAutomation

# Run ALL tests (uses testng.xml)
mvn test

# Run with Firefox instead of Chrome
mvn test -Dbrowser=firefox

# Run a specific test class only
mvn test -Dtest=RegisterTest
mvn test -Dtest=LoginTest
mvn test -Dtest=CartTest
```

---

### Option B — Run via IntelliJ IDEA

1. **Open Project:**  
   File → Open → Select the `DemoWebShopAutomation` folder

2. **Import as Maven Project:**  
   If prompted, click "Import Maven Project" or "Reload Maven"

3. **Run All Tests via testng.xml:**
    - Navigate to `src/test/resources/testng.xml`
    - Right-click on the file → **Run 'testng.xml'**

4. **Run a Single Test Class:**
    - Navigate to any test class (e.g., `RegisterTest.java`)
    - Right-click → **Run 'RegisterTest'**

5. **Run a Single Test Method:**
    - Open a test class
    - Click the green ▶ icon next to any `@Test` method
    - Or right-click the method → **Run**

---

### Option C — Run via Eclipse

1. **Import Project:**  
   File → Import → Maven → Existing Maven Projects → Select folder

2. **Resolve Dependencies:**  
   Right-click `pom.xml` → Maven → Update Project

3. **Run All Tests:**  
   Right-click `testng.xml` → Run As → TestNG Suite

4. **Run Single Class:**  
   Right-click any test class → Run As → TestNG Test

---

## 🌐 Switching Browsers

**In testng.xml:**  
Change `value="chrome"` to `value="firefox"` for any test group.

**Via Maven command line:**
```bash
mvn test -Dbrowser=firefox
```

**To run Headless (no browser window):**  
Uncomment the headless line in `BaseTest.java`:
```java
chromeOptions.addArguments("--headless");
```

---

## 🐛 Known Bug Test Coverage

The following tests are specifically designed to expose or document known bugs:

| Test Method                        | Bug # | Bug Title                                      |
|------------------------------------|-------|------------------------------------------------|
| `testSearchWithEmptySpaces`        | Bug 1 | Search accepts empty spaces input              |
| `testUpdateCartQuantity`           | Bug 2 | Cart quantity not updated correctly            |
| `testAddSameProductMultipleTimes`  | Bug 3 | Duplicate product added separately in cart     |
| `testRemoveProductFromWishlist`    | Bug 4 | Wishlist changes not reflected immediately     |
| `testCheckoutWithoutLogin`         | Bug 5 | Checkout accessible without login              |
| `testCheckoutWithInvalidShipping`  | Bug 6 | Invalid shipping data accepted                 |
| `testSelectShippingMethod`         | Bug 7 | Shipping method selection not saved            |
| `testSelectPaymentMethod`          | Bug 8 | Payment method selection not saved             |
| `testLogoutEndsSessionProperly`    | Bug 9 | Logout does not end user session properly      |

---

## 📋 Framework Design Principles

### Page Object Model (POM)
- Each web page → one Page class
- Locators are `private` fields using `@FindBy` annotations
- Action methods are `public` — usable by tests
- **NO assertions** inside page classes

### Waits Strategy
- **Explicit Waits** used everywhere via `WaitUtils`
- `Thread.sleep()` used ONLY in multi-step checkout (unavoidable AJAX delays)
- Implicit wait set globally as a safety net

### Locator Priority
1. `id` — fastest and most stable
2. `name` — reliable for form fields
3. `css` — readable and fast
4. `xpath` — last resort, never absolute paths

### TestNG Annotations
- `@BeforeClass` — one-time setup (login)
- `@BeforeMethod` — per-test navigation + page object init
- `@AfterClass` — browser quit (in BaseTest)
- `@Test(priority = N)` — controlled execution order

---

## 📊 Expected Output

When tests run successfully, console output will show:

```
✅ TC1 Passed: Registration was successful.
✅ TC6 Passed: User logged in successfully.
✅ TC9 Passed: 5 result(s) found for 'laptop'.
✅ TC12 Passed: Product added to cart. Items in cart: 1
...
```

Failures will show clear messages like:
```
TC19 FAILED (Bug #5 confirmed): Checkout page was accessible without login!
```

---

## 📝 Notes for Beginners

- **Why Page Object Model?** It separates "how to interact with a page" (page classes) from "what to test" (test classes). If a locator changes, you only update it in ONE place.

- **Why Explicit Waits?** Web pages load dynamically. Explicit waits poll until an element is ready, making tests more reliable than fixed `Thread.sleep()`.

- **Why TestNG over JUnit?** TestNG provides better grouping, parallel execution, parameterized testing, and reporting — all important for large test suites.

- **Why WebDriverManager?** It automatically downloads the correct ChromeDriver/GeckoDriver for your browser version — no manual setup needed.