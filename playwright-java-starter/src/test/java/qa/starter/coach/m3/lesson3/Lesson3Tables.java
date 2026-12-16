package qa.starter.coach.m3.lesson3;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * M3 Lesson 3: đọc giá trị và bảng (gom 3 file cũ vào 1 class, giống L4 và L5).
 */
public class Lesson3Tables {

    // ===== Bài 1, 2, 3: bảng tĩnh BookTable =====
    // M3 Lesson 3, bảng tĩnh BookTable (bài 1, 2, 3).
    // Dòng tiêu đề dùng th, dòng dữ liệu dùng td, nên tr[td] đếm đúng số dòng dữ liệu.
    // Nhớ: XPath td[1] đếm từ 1, còn nth(i) của Playwright đếm từ 0.
    private static final String BOOK_TABLE = "//table[@name='BookTable']";

    public int countDataRows(Page page) {
        return page.locator(BOOK_TABLE + "//tr[td]").count();
    }

    public List<String> getHeaderTexts(Page page) {
        return page.locator(BOOK_TABLE + "//th").allInnerTexts();
    }

    public String getPriceOfBook(Page page, String bookName) {
        return page.locator(String.format(BOOK_TABLE + "//td[normalize-space() = '%s']/following-sibling::td[3]", bookName))
                .innerText().trim();
    }

    /** Tác giả ở cột 2, tên sách ở cột 1: từ ô tác giả lùi một ô. */
    public List<String> getBookNamesByAuthor(Page page, String author) {
        return page.locator(String.format(BOOK_TABLE + "//td[normalize-space() = '%s']/preceding-sibling::td[1]", author))
                .allInnerTexts();
    }

    /** Cộng các giá lớn hơn hẳn ngưỡng (dùng > chứ không phải >=). trim() để parseInt không lỗi vì khoảng trắng. */
    public int sumPricesAbove(Page page, int minPrice) {
        int sum = 0;
        for (String cell : page.locator(BOOK_TABLE + "//tr[td]/td[4]").allInnerTexts()) {
            int price = Integer.parseInt(cell.trim());
            if (price > minPrice) {
                sum += price;
            }
        }
        return sum;
    }

    /** Lọc nhiều cột: tên (ô 1), Subject (ô 3), giá (ô 4). equalsIgnoreCase để "Java" khớp "JAVA". */
    public List<String> getBooksBySubjectWithinBudget(Page page, String targetSubject, int maxPrice) {
        List<String> result = new ArrayList<>();
        Locator rows = page.locator(BOOK_TABLE + "//tr[td]");
        for (int i = 0; i < rows.count(); i++) {
            Locator cells = rows.nth(i).locator("td");
            String name = cells.nth(0).innerText().trim();
            String subject = cells.nth(2).innerText().trim();
            int price = Integer.parseInt(cells.nth(3).innerText().trim());
            if (subject.equalsIgnoreCase(targetSubject) && price <= maxPrice) {
                result.add(name);
            }
        }
        return result;
    }

    // ===== Bài 4, 5, 6: bảng động taskTable =====
    // M3 Lesson 3, bảng động #taskTable (bài 4, 5, 6): hàng và cột bị xáo mỗi lần tải.
    // Cách làm chung: tìm số cột từ tiêu đề bằng đếm các th đứng trước. Kết quả đó là chỉ số
    // 0-based nên đưa thẳng vào nth(); chỉ khi đặt vào XPath td[N] mới cần cộng 1.
    private static final String TASK_TABLE = "//table[@id='taskTable']";

    /** Số cột (0-based) của tiêu đề; cộng 1 nếu dùng trong XPath td[N]. */
    private int columnIndex(Page page, String header) {
        return page.locator(String.format(TASK_TABLE + "//th[normalize-space() = '%s']/preceding-sibling::th", header)).count();
    }

    /** Bỏ đơn vị ("2.8 Mbps" -> 2.8) trước khi parse, nếu không parseDouble sẽ ném lỗi. */
    private double number(String cellText) {
        return Double.parseDouble(cellText.replaceAll("[^0-9.]", ""));
    }

    /** Bài 4: ô CPU của Chrome phải khớp nhãn tóm tắt. assertThat tự thử lại. */
    public void verifyChromeCpuMatchesSummary(Page page) {
        int col = columnIndex(page, "CPU (%)") + 1;
        String cpu = page.locator(String.format(TASK_TABLE + "//tr[td[normalize-space() = 'Chrome']]/td[%d]", col))
                .innerText().trim();
        assertThat(page.locator(".chrome-cpu")).hasText(cpu);
    }

    /** Bài 5: tên các process có giá trị của cột lớn hơn ngưỡng. */
    public List<String> getProcessesWithNetworkAbove(Page page, String columnHeader, double minMbps) {
        List<String> matchingNames = new ArrayList<>();
        int col = columnIndex(page, columnHeader);
        Locator rows = page.locator(TASK_TABLE + "//tbody/tr");
        for (int i = 0; i < rows.count(); i++) {
            Locator row = rows.nth(i);
            if (number(row.locator("td").nth(col).innerText()) > minMbps) {
                matchingNames.add(row.locator("td").first().innerText().trim());
            }
        }
        return matchingNames;
    }

    /** Bài 6: process có giá trị lớn nhất; maxVal bắt đầu -1.0 (nhỏ hơn mọi giá trị thật). */
    public String findHighestMetricProcess(Page page, String columnHeader) {
        String bestName = "";
        double maxVal = -1.0;
        int col = columnIndex(page, columnHeader);
        int nameCol = columnIndex(page, "Name");
        Locator rows = page.locator(TASK_TABLE + "//tbody/tr");
        for (int i = 0; i < rows.count(); i++) {
            Locator cells = rows.nth(i).locator("td");
            double value = number(cells.nth(col).innerText());
            if (value > maxVal) {
                maxVal = value;
                bestName = cells.nth(nameCol).innerText().trim();
            }
        }
        return bestName;
    }

    // ===== Bài 7, 8: bảng phân trang productTable =====
    // M3 Lesson 3, bảng phân trang #productTable (bài 7, 8). KHUNG: điền thân hàm,
    // chạy test, rồi dán thân hàm vào Coach.
    // Bảng có 4 cột ID | Name | Price | Select (checkbox), 5 dòng mỗi trang, 4
    // trang, giá dạng "$10.99".
    /**
     * Bài 7. Duyệt từng link trong "#pagination li a"; mỗi dòng của "#productTable
     * tbody tr":
     * bỏ dấu $ ở cột 3, Double.parseDouble, nếu lớn hơn minPrice thì check()
     * checkbox của dòng đó
     * và thêm tên sản phẩm vào danh sách trả về.
     */
    public List<String> selectProductsWithPriceAbove(Page page, double minPrice) {
        List<String> selectedProducts = new ArrayList<>();
        Locator pageLinks = page.locator("#pagination li a");
        Locator rows = page.locator("#productTable tbody tr");

        for (Locator link : pageLinks.all()) {
            link.click();
            for (Locator row : rows.all()) {
                List<String> texts = row.locator("td").allInnerTexts();
                String name = texts.get(1).trim();
                double price = Double.parseDouble(texts.get(2).replace("$", "").replace(",", "").trim());
                if (price > minPrice) {
                    row.locator("input").check();
                    selectedProducts.add(name);
                }
            }
        }
        return selectedProducts;
    }

    /**
     * Bài 8. Duyệt từng link trong "#pagination li a"; thấy dòng có đúng tên
     * targetProduct thì check()
     * checkbox của dòng, rồi return chuỗi giá của dòng đó ngay (không quét các
     * trang còn lại).
     */
    public String findProductAndReturnPrice(Page page, String targetProduct) {
        Locator pageLinks = page.locator("#pagination li a");
        Locator rows = page.locator("#productTable tbody tr");
        for (Locator link : pageLinks.all()) {
            link.click();
            for (Locator row : rows.all()) {
                Locator nameCell = row.locator("//td[normalize-space(text())='" + targetProduct + "']");
                if (nameCell.count() > 0) {
                    row.locator("input").check();
                    return row.locator("td").nth(2).innerText().trim();
                }
            }
        }
        return null;
    }
}
