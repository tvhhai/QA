package qa.starter.practice.dapan;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import qa.starter.practice.Check;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * BỘ 2 · XPATH + PLAYWRIGHT, KHÔNG CẦN MẠNG (khoảng 3 giây).
 * HTML bên dưới chép lại các phần hay thi của trang M3 (testautomationpractice.blogspot.com):
 * form, BookTable, productTable có checkbox. Nạp bằng page.setContent(HTML) nên không phụ thuộc mạng.
 *
 * Phần A (bài 1 đến 3): chỉ viết CHUỖI XPath, chưa đụng trình duyệt.
 * Phần B (bài 4 đến 10): dùng Page và Locator. Viết XPath trong page.locator("//...").
 * Luật của Coach: không dùng [N] cứng cho hàng, neo theo text, normalize-space(), không Thread.sleep.
 *
 * Chạy: .\run-practice.ps1 Bai2XPathPlaywright      (đáp án: thêm -DapAn)
 */
public class Bai2XPathPlaywright {

    static final String HTML = """
            <h2>Practice form</h2>
            <label for="name">Name:</label><input id="name" type="text">
            <label for="email">Email:</label><input id="email" type="text">
            <div>
              <input id="male" type="radio" name="gender" value="male"><label for="male">Male</label>
              <input id="female" type="radio" name="gender" value="female"><label for="female">Female</label>
            </div>
            <div>
              <input id="monday" type="checkbox"><label for="monday">Monday</label>
              <input id="sunday" type="checkbox"><label for="sunday">Sunday</label>
            </div>
            <select id="country">
              <option value="usa">United States</option>
              <option value="japan">Japan</option>
              <option value="india">India</option>
            </select>
            <button id="saveBtn" onclick="document.getElementById('msg').innerText='Saved: ' + document.getElementById('name').value">Save</button>
            <p id="msg"></p>

            <table name="BookTable">
              <tr><th>BookName</th><th>Author</th><th>Subject</th><th>Price</th></tr>
              <tr><td>Learn Selenium</td><td>Amit</td><td>Selenium</td><td>300</td></tr>
              <tr><td>Learn Java</td><td>Mukesh</td><td>Java</td><td>500</td></tr>
              <tr><td>Learn JS</td><td>Animesh</td><td>Javascript</td><td>300</td></tr>
              <tr><td>Master In Selenium</td><td>Mukesh</td><td>Selenium</td><td>3000</td></tr>
              <tr><td>Master In Java</td><td>Amod</td><td>JAVA</td><td>2000</td></tr>
              <tr><td>Master In JS</td><td>Amit</td><td>Javascript</td><td>1000</td></tr>
            </table>

            <table id="productTable">
              <thead><tr><th>ID</th><th>Name</th><th>Price</th><th>Select</th></tr></thead>
              <tbody>
                <tr><td>1</td><td>Smartphone</td><td>$10.99</td><td><input type="checkbox"></td></tr>
                <tr><td>2</td><td>Laptop</td><td>$19.99</td><td><input type="checkbox"></td></tr>
                <tr><td>3</td><td>Tablet</td><td>$5.99</td><td><input type="checkbox"></td></tr>
              </tbody>
            </table>
            """;

    static final String BOOK_TABLE = "//table[@name='BookTable']";

    // ============================ PHẦN A · CHỈ VIẾT XPATH ============================

    /**
     * 1. Nút theo chữ hiển thị (bỏ khoảng trắng thừa).
     *   buttonByText("Save") -> "//button[normalize-space()='Save']"
     */
    static String buttonByText(String text) {
        // >>> return ""; | "//button[normalize-space()='" + text + "']" hoặc String.format("//button[normalize-space()='%s']", text)
        return String.format("//button[normalize-space()='%s']", text);
        // <<<
    }

    /**
     * 2. Ô thứ `offset` bên phải ô có chữ `rowKey` trong BookTable (following-sibling).
     *   cellRightOf("Learn Java", 3) -> "//table[@name='BookTable']//td[normalize-space()='Learn Java']/following-sibling::td[3]"
     */
    static String cellRightOf(String rowKey, int offset) {
        // >>> return ""; | BOOK_TABLE + "//td[normalize-space()='%s']/following-sibling::td[%d]" (dùng String.format với %s và %d)
        return String.format(BOOK_TABLE + "//td[normalize-space()='%s']/following-sibling::td[%d]", rowKey, offset);
        // <<<
    }

    /**
     * 3. Hàng (tr) của productTable chứa ô có đúng tên sản phẩm, neo theo text, không dùng index.
     *   productRow("Laptop") -> "//table[@id='productTable']//tr[td[normalize-space()='Laptop']]"
     */
    static String productRow(String name) {
        // >>> return ""; | "//table[@id='productTable']//tr[td[normalize-space()='" + name + "']]"  (tr có con td thoả điều kiện)
        return "//table[@id='productTable']//tr[td[normalize-space()='" + name + "']]";
        // <<<
    }

    // ============================ PHẦN B · PLAYWRIGHT ============================

    /**
     * 4. Điền Name và Email, chọn giới tính theo id, bấm Save, trả chữ trong #msg.
     *   ("Hai", "hai@test.vn", "male") -> "Saved: Hai"
     */
    static String fillAndSave(Page page, String name, String email, String genderId) {
        // >>> return ""; | page.locator("#name").fill(name); tương tự #email; page.locator("#" + genderId).check(); bấm nút Save (dùng bài 1); page.locator("#msg").innerText()
        page.locator("#name").fill(name);
        page.locator("#email").fill(email);
        page.locator("#" + genderId).check();
        page.locator(buttonByText("Save")).click();
        return page.locator("#msg").innerText();
        // <<<
    }

    /**
     * 5. Tick checkbox theo CHỮ của label (không biết id). Trả về isChecked().
     *   checkByLabel("Sunday") -> true
     *   Gợi ý XPath: //label[normalize-space()='Sunday']/preceding-sibling::input[1]
     */
    static boolean checkByLabel(Page page, String labelText) {
        // >>> return false; | Locator box = page.locator(String.format("//label[normalize-space()='%s']/preceding-sibling::input[1]", labelText)); box.check(); return box.isChecked();
        Locator box = page.locator(String.format("//label[normalize-space()='%s']/preceding-sibling::input[1]", labelText));
        box.check();
        return box.isChecked();
        // <<<
    }

    /**
     * 6. Chọn quốc gia theo value trong #country, trả inputValue() để xác nhận.
     *   selectCountry("japan") -> "japan"
     */
    static String selectCountry(Page page, String value) {
        // >>> return ""; | page.locator("#country").selectOption(value); rồi return page.locator("#country").inputValue();
        page.locator("#country").selectOption(value);
        return page.locator("#country").inputValue();
        // <<<
    }

    /**
     * 7. Giá của một cuốn sách (dùng XPath bài 2), đổi sang int.
     *   bookPrice("Learn Java") -> 500
     */
    static int bookPrice(Page page, String bookName) {
        // >>> return 0; | Integer.parseInt(page.locator(cellRightOf(bookName, 3)).innerText().trim())
        return Integer.parseInt(page.locator(cellRightOf(bookName, 3)).innerText().trim());
        // <<<
    }

    /**
     * 8. Tên sách của một tác giả, theo thứ tự trên bảng (preceding-sibling).
     *   booksOf("Mukesh") -> [Learn Java, Master In Selenium]
     */
    static List<String> booksOf(Page page, String author) {
        // >>> return new ArrayList<>(); | page.locator(String.format(BOOK_TABLE + "//td[normalize-space()='%s']/preceding-sibling::td[1]", author)).allInnerTexts()
        return page.locator(String.format(BOOK_TABLE + "//td[normalize-space()='%s']/preceding-sibling::td[1]", author))
                .allInnerTexts();
        // <<<
    }

    /**
     * 9. Map Subject -> tổng Price, giữ thứ tự gặp đầu tiên (Java Map + duyệt hàng bằng nth).
     *   -> {Selenium=3300, Java=500, Javascript=1300, JAVA=2000}
     */
    static Map<String, Integer> totalBySubject(Page page) {
        // >>> return new LinkedHashMap<>(); | Locator rows = page.locator(BOOK_TABLE + "//tr[td]"); for i < rows.count(): List<String> cells = rows.nth(i).locator("td").allInnerTexts(); subject = cells.get(2), price = cells.get(3); map.merge(subject, price, Integer::sum)
        Map<String, Integer> totals = new LinkedHashMap<>();
        Locator rows = page.locator(BOOK_TABLE + "//tr[td]");
        for (int i = 0; i < rows.count(); i++) {
            List<String> cells = rows.nth(i).locator("td").allInnerTexts();
            totals.merge(cells.get(2).trim(), Integer.parseInt(cells.get(3).trim()), Integer::sum);
        }
        return totals;
        // <<<
    }

    /**
     * 10. Tick checkbox trong hàng sản phẩm (dùng XPath bài 3) và trả giá dạng double.
     *   pickProduct("Laptop") -> 19.99      (ô Select của hàng Laptop được tick)
     */
    static double pickProduct(Page page, String name) {
        // >>> return 0; | Locator row = page.locator(productRow(name)); row.locator("input").check(); String price = row.locator("td").nth(2).innerText(); Double.parseDouble(price.replace("$", "").trim())
        Locator row = page.locator(productRow(name));
        row.locator("input").check();
        String price = row.locator("td").nth(2).innerText();
        return Double.parseDouble(price.replace("$", "").trim());
        // <<<
    }

    // ======================= PHẦN CHẠY, KHÔNG CẦN SỬA =======================

    public static void main(String[] args) {
        Check.title("A. Chuỗi XPath");
        Check.eq("1. buttonByText(Save)", "//button[normalize-space()='Save']", () -> buttonByText("Save"));
        Check.eq("2. cellRightOf(Learn Java, 3)",
                "//table[@name='BookTable']//td[normalize-space()='Learn Java']/following-sibling::td[3]",
                () -> cellRightOf("Learn Java", 3));
        Check.eq("3. productRow(Laptop)", "//table[@id='productTable']//tr[td[normalize-space()='Laptop']]",
                () -> productRow("Laptop"));

        try (Playwright pw = Playwright.create()) {
            Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            Page page = browser.newPage();
            page.setContent(HTML);

            Check.title("B. Playwright trên HTML có sẵn");
            Check.eq("1. nút Save tìm thấy đúng 1", 1, () -> page.locator(buttonByText("Save")).count());
            Check.eq("4. fillAndSave(Hai, ..., male)", "Saved: Hai", () -> fillAndSave(page, "Hai", "hai@test.vn", "male"));
            Check.eq("4. radio male đã chọn", true, () -> page.locator("#male").isChecked());
            Check.eq("5. checkByLabel(Sunday)", true, () -> checkByLabel(page, "Sunday"));
            Check.eq("5. Monday vẫn chưa tick", false, () -> page.locator("#monday").isChecked());
            Check.eq("6. selectCountry(japan)", "japan", () -> selectCountry(page, "japan"));
            Check.eq("7. bookPrice(Learn Java)", 500, () -> bookPrice(page, "Learn Java"));
            Check.eq("7. bookPrice(Master In JS)", 1000, () -> bookPrice(page, "Master In JS"));
            Check.eq("8. booksOf(Mukesh)", List.of("Learn Java", "Master In Selenium"), () -> booksOf(page, "Mukesh"));
            Check.eq("8. booksOf(Không ai)", List.of(), () -> booksOf(page, "Không ai"));
            Check.eq("9. totalBySubject", "{Selenium=3300, Java=500, Javascript=1300, JAVA=2000}",
                    () -> totalBySubject(page).toString());
            Check.eq("10. pickProduct(Laptop)", 19.99, () -> pickProduct(page, "Laptop"));
            Check.eq("10. ô Select của Laptop đã tick", true,
                    () -> page.locator(productRow("Laptop") + "//input").isChecked());
            Check.eq("10. Tablet không bị tick nhầm", false,
                    () -> page.locator(productRow("Tablet") + "//input").isChecked());
            browser.close();
        }
        Check.summary();
    }
}
