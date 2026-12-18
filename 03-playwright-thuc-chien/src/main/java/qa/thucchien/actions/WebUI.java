package qa.thucchien.actions;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import qa.thucchien.driver.DriverManager;
import qa.thucchien.utils.Log;

import java.nio.file.Path;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Lớp bọc Playwright: page object CHỈ gọi WebUI, không gọi thẳng Playwright API.
 * Mỗi hàm tự ghi log một bước, nên đọc log là biết test đã làm gì.
 * Tham số `selector` là XPath (bắt đầu bằng //) hoặc CSS (#id, .class).
 *
 * Hàm verify* dùng assertThat của Playwright: tự chờ tới khi đúng hoặc hết timeout, KHÔNG cần sleep.
 * Thiếu hàm nào thì tự thêm vào đây (đó là một phần bài tập).
 */
public final class WebUI {

    private WebUI() {
    }

    private static Page page() {
        return DriverManager.page();
    }

    public static Locator find(String selector) {
        return page().locator(selector);
    }

    // ---------------- Điều hướng ----------------

    public static void navigate(String url) {
        Log.step("Mở " + url);
        page().navigate(url);
    }

    public static String title() {
        return page().title();
    }

    // ---------------- Thao tác ----------------

    public static void click(String selector) {
        Log.step("Click " + selector);
        find(selector).click();
    }

    public static void doubleClick(String selector) {
        Log.step("Double click " + selector);
        find(selector).dblclick();
    }

    public static void fill(String selector, String text) {
        Log.step("Nhập '" + text + "' vào " + selector);
        find(selector).fill(text);
    }

    public static void check(String selector) {
        Log.step("Tick " + selector);
        find(selector).check();
    }

    public static void selectByValue(String selector, String... values) {
        Log.step("Chọn " + String.join(", ", values) + " trong " + selector);
        find(selector).selectOption(values);
    }

    public static void hover(String selector) {
        Log.step("Rê chuột lên " + selector);
        find(selector).hover();
    }

    public static void uploadFiles(String selector, Path... files) {
        Log.step("Upload " + files.length + " file vào " + selector);
        find(selector).setInputFiles(files);
    }

    // ---------------- Đọc giá trị ----------------

    public static String getText(String selector) {
        return find(selector).innerText().trim();
    }

    public static String getValue(String selector) {
        return find(selector).inputValue();
    }

    public static List<String> getTexts(String selector) {
        return find(selector).allInnerTexts().stream().map(String::trim).toList();
    }

    public static int count(String selector) {
        return find(selector).count();
    }

    public static boolean isChecked(String selector) {
        return find(selector).isChecked();
    }

    // ---------------- Kiểm tra (web-first, tự chờ) ----------------

    public static void verifyTitle(String expected) {
        Log.step("Kiểm tra tiêu đề = '" + expected + "'");
        assertThat(page()).hasTitle(expected);
    }

    public static void verifyText(String selector, String expected) {
        Log.step("Kiểm tra " + selector + " có chữ '" + expected + "'");
        assertThat(find(selector)).hasText(expected);
    }

    public static void verifyContainsText(String selector, String expected) {
        Log.step("Kiểm tra " + selector + " chứa '" + expected + "'");
        assertThat(find(selector)).containsText(expected);
    }

    public static void verifyValue(String selector, String expected) {
        Log.step("Kiểm tra giá trị " + selector + " = '" + expected + "'");
        assertThat(find(selector)).hasValue(expected);
    }

    public static void verifyChecked(String selector) {
        Log.step("Kiểm tra " + selector + " đã tick");
        assertThat(find(selector)).isChecked();
    }

    public static void verifyVisible(String selector) {
        Log.step("Kiểm tra " + selector + " hiển thị");
        assertThat(find(selector)).isVisible();
    }

    public static void verifyCount(String selector, int expected) {
        Log.step("Kiểm tra " + selector + " có " + expected + " phần tử");
        assertThat(find(selector)).hasCount(expected);
    }

    /** So sánh giá trị đọc được bằng Java (khi không có assertThat phù hợp). */
    public static void verifyEquals(Object actual, Object expected, String what) {
        Log.step("Kiểm tra " + what + ": mong đợi=" + expected + ", thực tế=" + actual);
        if (!java.util.Objects.equals(actual, expected)) {
            throw new AssertionError(what + " sai. Mong đợi: " + expected + " | Thực tế: " + actual);
        }
    }
}
