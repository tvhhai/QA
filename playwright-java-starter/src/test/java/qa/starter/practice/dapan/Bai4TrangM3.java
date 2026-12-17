package qa.starter.practice.dapan;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import qa.starter.practice.Check;

import java.util.ArrayList;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * BỘ 4 · TRANG M3 THẬT (https://testautomationpractice.blogspot.com/), CẦN MẠNG (khoảng 15 đến 30 giây).
 * Gom Java + XPath + Playwright trên đúng trang Coach dùng ở M3. Làm sau cùng vì chạy lâu nhất.
 * Muốn xem trình duyệt chạy: đổi HEADLESS thành false.
 *
 * Chạy: .\run-practice.ps1 Bai4TrangM3      (đáp án: thêm -DapAn)
 */
public class Bai4TrangM3 {

    static final String URL = "https://testautomationpractice.blogspot.com/";
    static final boolean HEADLESS = true;

    /**
     * 1. [điều hướng] Mở trang, trả tiêu đề tab.
     *   -> "Automation Testing Practice"
     */
    static String openAndGetTitle(Page page) {
        // >>> return ""; | page.navigate(URL); return page.title();
        page.navigate(URL);
        return page.title();
        // <<<
    }

    /**
     * 2. [form] Điền #name, #phone, #textarea; chọn #female và ngày theo CHỮ label (XPath, không dùng id).
     *    Trả về inputValue() của #name.
     *   ("Hai Tran", "0901234567", "HCM", "Sunday") -> "Hai Tran"
     *   XPath ngày: //label[normalize-space()='Sunday']/preceding-sibling::input[1]
     */
    static String fillForm(Page page, String name, String phone, String address, String day) {
        // >>> return ""; | fill 3 ô; page.locator("#female").check(); page.locator(String.format("//label[normalize-space()='%s']/preceding-sibling::input[1]", day)).check(); return page.locator("#name").inputValue();
        page.locator("#name").fill(name);
        page.locator("#phone").fill(phone);
        page.locator("#textarea").fill(address);
        page.locator("#female").check();
        page.locator(String.format("//label[normalize-space()='%s']/preceding-sibling::input[1]", day)).check();
        return page.locator("#name").inputValue();
        // <<<
    }

    /**
     * 3. [dropdown] Chọn quốc gia theo value trong #country, trả inputValue().
     *   selectCountry("japan") -> "japan"
     */
    static String selectCountry(Page page, String value) {
        // >>> return ""; | page.locator("#country").selectOption(value); return page.locator("#country").inputValue();
        page.locator("#country").selectOption(value);
        return page.locator("#country").inputValue();
        // <<<
    }

    /**
     * 4. [bảng tĩnh + Java] Tổng cột Price của các sách thuộc một tác giả trong BookTable.
     *   totalPriceOf("Mukesh") -> 3500  (Learn Java 500 + Master In Selenium 3000)
     *   XPath giá: //table[@name='BookTable']//td[normalize-space()='Mukesh']/following-sibling::td[2]
     */
    static int totalPriceOf(Page page, String author) {
        // >>> return 0; | List<String> prices = page.locator(String.format("//table[@name='BookTable']//td[normalize-space()='%s']/following-sibling::td[2]", author)).allInnerTexts(); cộng dồn Integer.parseInt(p.trim())
        List<String> prices = page.locator(String.format(
                "//table[@name='BookTable']//td[normalize-space()='%s']/following-sibling::td[2]", author)).allInnerTexts();
        int total = 0;
        for (String p : prices) {
            total += Integer.parseInt(p.trim());
        }
        return total;
        // <<<
    }

    /**
     * 5. [dialog] Bấm #confirmBtn và bấm Cancel (dismiss). Trả chữ trong #demo đã trim.
     *   -> "You pressed Cancel!"
     *   Nhớ: page.onceDialog(...) phải đăng ký TRƯỚC khi click.
     */
    static String cancelConfirm(Page page) {
        // >>> return ""; | page.onceDialog(dialog -> dialog.dismiss()); page.locator("#confirmBtn").click(); return page.locator("#demo").innerText().trim();
        page.onceDialog(dialog -> dialog.dismiss());
        page.locator("#confirmBtn").click();
        return page.locator("#demo").innerText().trim();
        // <<<
    }

    /**
     * 6. [kéo thả + web-first assertion] Kéo #draggable vào #droppable,
     *    dùng assertThat(...).hasText("Dropped!") (tự chờ, không sleep), rồi trả innerText của #droppable.
     *   -> "Dropped!"
     */
    static String dragAndDrop(Page page) {
        // >>> return ""; | page.locator("#draggable").dragTo(page.locator("#droppable")); assertThat(page.locator("#droppable")).hasText("Dropped!"); return page.locator("#droppable").innerText().trim();
        page.locator("#draggable").dragTo(page.locator("#droppable"));
        assertThat(page.locator("#droppable")).hasText("Dropped!");
        return page.locator("#droppable").innerText().trim();
        // <<<
    }

    /**
     * 7. [bảng phân trang + vòng lặp] Bấm lần lượt từng trang ở "#pagination li a",
     *    gom TẤT CẢ tên sản phẩm (cột 2 của "#productTable tbody tr").
     *   -> 20 tên, bắt đầu bằng "Smartphone"
     */
    static List<String> allProductNames(Page page) {
        // >>> return new ArrayList<>(); | for (Locator link : page.locator("#pagination li a").all()) { link.click(); names.addAll(page.locator("#productTable tbody tr td:nth-child(2)").allInnerTexts()); }
        List<String> names = new ArrayList<>();
        for (Locator link : page.locator("#pagination li a").all()) {
            link.click();
            names.addAll(page.locator("#productTable tbody tr td:nth-child(2)").allInnerTexts());
        }
        return names;
        // <<<
    }

    /**
     * 8. [tab mới] Bấm nút "New Tab" (XPath theo chữ), lấy Page con bằng page.waitForPopup,
     *    chờ load, đọc url(), đóng tab con, trả url.
     *   -> một url bắt đầu bằng "http" (trang con do site quyết định)
     */
    static String newTabUrl(Page page) {
        // >>> return ""; | Page child = page.waitForPopup(() -> page.locator("//button[normalize-space()='New Tab']").click()); child.waitForLoadState(); String url = child.url(); child.close(); return url;
        Page child = page.waitForPopup(() -> page.locator("//button[normalize-space()='New Tab']").click());
        child.waitForLoadState();
        String url = child.url();
        child.close();
        return url;
        // <<<
    }

    // ======================= PHẦN CHẠY, KHÔNG CẦN SỬA =======================

    public static void main(String[] args) {
        try (Playwright pw = Playwright.create()) {
            Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(HEADLESS));
            Page page = browser.newPage();
            page.setDefaultTimeout(15_000);

            Check.title("Trang M3 thật");
            Check.eq("1. openAndGetTitle", "Automation Testing Practice", () -> openAndGetTitle(page));
            if (!page.url().startsWith(URL)) {
                page.navigate(URL);
            }
            Check.eq("2. fillForm -> #name", "Hai Tran", () -> fillForm(page, "Hai Tran", "0901234567", "HCM", "Sunday"));
            Check.eq("2. #female đã chọn", true, () -> page.locator("#female").isChecked());
            Check.eq("2. Sunday đã tick", true, () -> page.locator("#sunday").isChecked());
            Check.eq("3. selectCountry(japan)", "japan", () -> selectCountry(page, "japan"));
            Check.eq("4. totalPriceOf(Mukesh)", 3500, () -> totalPriceOf(page, "Mukesh"));
            Check.eq("4. totalPriceOf(Amit)", 1300, () -> totalPriceOf(page, "Amit"));
            Check.eq("5. cancelConfirm", "You pressed Cancel!", () -> cancelConfirm(page));
            Check.eq("6. dragAndDrop", "Dropped!", () -> dragAndDrop(page));
            Check.eq("7. số sản phẩm qua mọi trang", 20, () -> allProductNames(page).size());
            Check.eq("7. sản phẩm đầu tiên", "Smartphone", () -> allProductNames(page).get(0));
            Check.eq("8. newTabUrl bắt đầu bằng http", true, () -> newTabUrl(page).startsWith("http"));
            Check.eq("8. tab con đã đóng, còn 1 trang", 1, () -> page.context().pages().size());

            browser.close();
        }
        Check.summary();
    }
}
