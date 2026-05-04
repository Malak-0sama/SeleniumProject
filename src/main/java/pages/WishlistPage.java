package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WishlistPage {

    private final WebDriver     driver;
    private final WebDriverWait wait;

    private static final int DEFAULT_WAIT = 10;
    private static final int AJAX_WAIT    = 15;

    // ─── Locators ─────────────────────────────────────────────────────────────

    // زر Add to Wishlist على صفحة المنتج
    private static final By BY_ADD_TO_WISHLIST =
            By.cssSelector("input.add-to-wishlist-button");

    // Success notification — demowebshop بيستخدم div#bar-notification
    // بنستخدم XPath عشان نغطي كل الاحتمالات
    private static final By BY_SUCCESS_NOTIFICATION =
            By.xpath(
                    "//*[contains(@id,'bar-notification') and contains(@class,'success')] | " +
                            "//*[contains(@class,'bar-notification') and contains(@class,'success')]"
            );

    // صفوف المنتجات في الـ wishlist table
    private static final By BY_WISHLIST_ROWS =
            By.cssSelector("tr.cart-item-row");

    // Checkboxes الحذف
    private static final By BY_REMOVE_CHECKBOXES =
            By.cssSelector("input[name='removefromcart']");

    // زر Update Wishlist
    private static final By BY_UPDATE_WISHLIST =
            By.cssSelector("input[name='updatecart']");

    // رسالة الـ wishlist الفاضية
    private static final By BY_EMPTY_MESSAGE =
            By.cssSelector("div.no-data");

    // ─── Constructor ──────────────────────────────────────────────────────────

    public WishlistPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_WAIT));
        PageFactory.initElements(driver, this);
    }

    // ─── Product Page ─────────────────────────────────────────────────────────

    /**
     * يشيك لو زر Add to Wishlist موجود في الصفحة الحالية.
     * بيستخدم wait قصيرة (3 ثواني) عشان الـ discovery loop تبقى سريعة.
     */
    public boolean isAddToWishlistButtonPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(BY_ADD_TO_WISHLIST));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void clickAddToWishlist() {
        wait.until(ExpectedConditions.elementToBeClickable(BY_ADD_TO_WISHLIST));
        driver.findElement(BY_ADD_TO_WISHLIST).click();
    }

    /**
     * ينتظر الـ success notification بعد إضافة المنتج.
     * لو ماجتش (بعض المنتجات بتعمل redirect)، يكمل بدون فيل
     * والـ assert في الـ test هو اللي بيتأكد من النتيجة الفعلية.
     */
    public void waitForWishlistSuccessMessage() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(AJAX_WAIT))
                    .until(ExpectedConditions.visibilityOfElementLocated(BY_SUCCESS_NOTIFICATION));
            System.out.println("✔ Success notification appeared.");
        } catch (TimeoutException e) {
            System.out.println("⚠ Success notification not found — will verify via wishlist count.");
        }
    }

    // ─── Wishlist State ───────────────────────────────────────────────────────

    public boolean isWishlistEmpty() {
        // طريقة 1: شوف رسالة no-data
        List<WebElement> emptyMsgs = driver.findElements(BY_EMPTY_MESSAGE);
        if (!emptyMsgs.isEmpty() && emptyMsgs.get(0).isDisplayed()) {
            return true;
        }
        // طريقة 2: مفيش صفوف
        return getWishlistItemCount() == 0;
    }

    public boolean isEmptyWishlistMessageDisplayed() {
        return isWishlistEmpty();
    }

    public int getWishlistItemCount() {
        return driver.findElements(BY_WISHLIST_ROWS).size();
    }

    // ─── Clear All Items ──────────────────────────────────────────────────────

    public void clearWishlistIfNotEmpty() {
        WebDriverWait ajaxWait = new WebDriverWait(driver, Duration.ofSeconds(AJAX_WAIT));
        int maxAttempts = 10;
        int attempt     = 0;

        while (getWishlistItemCount() > 0 && attempt < maxAttempts) {
            attempt++;

            List<WebElement> checkboxes = driver.findElements(BY_REMOVE_CHECKBOXES);
            if (checkboxes.isEmpty()) break;

            for (WebElement cb : checkboxes) {
                try { if (!cb.isSelected()) cb.click(); }
                catch (Exception ignored) {}
            }

            WebElement ref = null;
            try { ref = driver.findElements(BY_WISHLIST_ROWS).get(0); }
            catch (Exception ignored) {}

            List<WebElement> updateBtns = driver.findElements(BY_UPDATE_WISHLIST);
            if (updateBtns.isEmpty()) break;
            try { updateBtns.get(0).click(); }
            catch (Exception e) { break; }

            if (ref != null) {
                try { ajaxWait.until(ExpectedConditions.stalenessOf(ref)); }
                catch (Exception ignored) {}
            }

            try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        }
    }

    // ─── Remove First Item ────────────────────────────────────────────────────

    public void removeFirstWishlistItem() {
        WebDriverWait ajaxWait = new WebDriverWait(driver, Duration.ofSeconds(AJAX_WAIT));

        wait.until(ExpectedConditions.elementToBeClickable(BY_REMOVE_CHECKBOXES));
        WebElement firstCb = driver.findElements(BY_REMOVE_CHECKBOXES).get(0);
        firstCb.click();

        WebElement ref = null;
        try { ref = driver.findElements(BY_WISHLIST_ROWS).get(0); }
        catch (Exception ignored) {}

        wait.until(ExpectedConditions.elementToBeClickable(BY_UPDATE_WISHLIST));
        driver.findElement(BY_UPDATE_WISHLIST).click();

        if (ref != null) {
            try { ajaxWait.until(ExpectedConditions.stalenessOf(ref)); }
            catch (Exception ignored) {}
        }

        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
    }
}