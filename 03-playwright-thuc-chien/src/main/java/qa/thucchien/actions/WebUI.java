package qa.thucchien.actions;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import qa.thucchien.driver.DriverManager;
import qa.thucchien.utils.Log;

import java.nio.file.Path;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Lớp bọc Playwright: page object CHỈ gọi WebUI, không gọi thẳng Playwright API.
 * Mỗi thao tác là một "bước": ghi 1 dòng log STEP và 1 step trong báo cáo Allure
 * (bước lỗi sẽ hiện đỏ trong Allure).
 *
 * Có 2 kiểu chỉ định phần tử:
 *  - String selector: XPath (bắt đầu bằng //) hoặc CSS (#id, .class). Kiểu chính của dự án.
 *  - Locator: lấy theo vai trò/label/placeholder bằng byRole, byLabel, byPlaceholder (bản tham khảo).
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

    /** Chạy một bước: ghi log + tạo step Allure. Lỗi bên trong làm step đó đỏ. */
    private static void step(String name, Runnable action) {
        Log.step(name);
        Allure.step(name, action::run);
    }

    // ================= Tìm phần tử =================

    public static Locator find(String selector) {
        return page().locator(selector);
    }

    /** Theo vai trò + tên hiển thị CHÍNH XÁC (exact = true để "Male" không khớp nhầm "Female"). */
    public static Locator byRole(AriaRole role, String name) {
        return page().getByRole(role, new Page.GetByRoleOptions().setName(name).setExact(true));
    }

    /** Theo vai trò với tuỳ chọn tự do, ví dụ tiêu đề cấp 1: new Page.GetByRoleOptions().setLevel(1). */
    public static Locator byRole(AriaRole role, Page.GetByRoleOptions options) {
        return page().getByRole(role, options);
    }

    public static Locator byLabel(String label) {
        return page().getByLabel(label, new Page.GetByLabelOptions().setExact(true));
    }

    public static Locator byPlaceholder(String placeholder) {
        return page().getByPlaceholder(placeholder, new Page.GetByPlaceholderOptions().setExact(true));
    }

    // ================= Điều hướng =================

    public static void navigate(String url) {
        step("Mở " + url, () -> page().navigate(url));
    }

    public static String title() {
        return page().title();
    }

    // ================= Thao tác (selector) =================

    public static void click(String selector) {
        click(find(selector));
    }

    public static void doubleClick(String selector) {
        Locator target = find(selector);
        step("Double click " + target, target::dblclick);
    }

    public static void fill(String selector, String text) {
        fill(find(selector), text);
    }

    public static void check(String selector) {
        check(find(selector));
    }

    public static void selectByValue(String selector, String... values) {
        step("Chọn " + String.join(", ", values) + " trong " + selector, () -> find(selector).selectOption(values));
    }

    public static void hover(String selector) {
        step("Rê chuột lên " + selector, () -> find(selector).hover());
    }

    public static void uploadFiles(String selector, Path... files) {
        step("Upload " + files.length + " file vào " + selector, () -> find(selector).setInputFiles(files));
    }

    // ================= Thao tác (Locator) =================

    public static void click(Locator target) {
        step("Click " + target, target::click);
    }

    public static void fill(Locator target, String text) {
        step("Nhập '" + text + "' vào " + target, () -> target.fill(text));
    }

    public static void check(Locator target) {
        step("Tick " + target, target::check);
    }

    // ================= Đọc giá trị =================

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

    // ================= Kiểm tra (web-first, tự chờ) =================

    public static void verifyTitle(String expected) {
        step("Kiểm tra tiêu đề tab = '" + expected + "'", () -> assertThat(page()).hasTitle(expected));
    }

    public static void verifyText(String selector, String expected) {
        verifyText(find(selector), expected);
    }

    public static void verifyText(Locator target, String expected) {
        step("Kiểm tra " + target + " có chữ '" + expected + "'", () -> assertThat(target).hasText(expected));
    }

    public static void verifyContainsText(String selector, String expected) {
        Locator target = find(selector);
        step("Kiểm tra " + target + " chứa '" + expected + "'", () -> assertThat(target).containsText(expected));
    }

    public static void verifyValue(String selector, String expected) {
        verifyValue(find(selector), expected);
    }

    public static void verifyValue(Locator target, String expected) {
        step("Kiểm tra giá trị " + target + " = '" + expected + "'", () -> assertThat(target).hasValue(expected));
    }

    public static void verifyChecked(String selector) {
        verifyChecked(find(selector));
    }

    public static void verifyChecked(Locator target) {
        step("Kiểm tra " + target + " đã tick", () -> assertThat(target).isChecked());
    }

    public static void verifyNotChecked(String selector) {
        verifyNotChecked(find(selector));
    }

    public static void verifyNotChecked(Locator target) {
        step("Kiểm tra " + target + " chưa tick", () -> assertThat(target).not().isChecked());
    }

    public static void verifyVisible(String selector) {
        Locator target = find(selector);
        step("Kiểm tra " + target + " hiển thị", () -> assertThat(target).isVisible());
    }

    public static void verifyCount(String selector, int expected) {
        Locator target = find(selector);
        step("Kiểm tra " + target + " có " + expected + " phần tử", () -> assertThat(target).hasCount(expected));
    }

    /** So sánh giá trị đọc được bằng Java (khi không có assertThat phù hợp). */
    public static void verifyEquals(Object actual, Object expected, String what) {
        step("Kiểm tra " + what + ": mong đợi=" + expected + ", thực tế=" + actual, () -> {
            if (!java.util.Objects.equals(actual, expected)) {
                throw new AssertionError(what + " sai. Mong đợi: " + expected + " | Thực tế: " + actual);
            }
        });
    }
}
