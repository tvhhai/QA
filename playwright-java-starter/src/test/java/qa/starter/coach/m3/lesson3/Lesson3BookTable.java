package qa.starter.coach.m3.lesson3;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.List;

/**
 * M3 Lesson 3, bảng tĩnh BookTable (bài 1, 2, 3).
 * Dòng tiêu đề dùng th, dòng dữ liệu dùng td, nên tr[td] đếm đúng số dòng dữ liệu.
 * Nhớ: XPath td[1] đếm từ 1, còn nth(i) của Playwright đếm từ 0.
 */
public class Lesson3BookTable {

    private static final String TABLE = "//table[@name='BookTable']";

    public int countDataRows(Page page) {
        return page.locator(TABLE + "//tr[td]").count();
    }

    public List<String> getHeaderTexts(Page page) {
        return page.locator(TABLE + "//th").allInnerTexts();
    }

    public String getPriceOfBook(Page page, String bookName) {
        return page.locator(String.format(TABLE + "//td[normalize-space() = '%s']/following-sibling::td[3]", bookName))
                .innerText().trim();
    }

    /** Tác giả ở cột 2, tên sách ở cột 1: từ ô tác giả lùi một ô. */
    public List<String> getBookNamesByAuthor(Page page, String author) {
        return page.locator(String.format(TABLE + "//td[normalize-space() = '%s']/preceding-sibling::td[1]", author))
                .allInnerTexts();
    }

    /** Cộng các giá lớn hơn hẳn ngưỡng (dùng > chứ không phải >=). trim() để parseInt không lỗi vì khoảng trắng. */
    public int sumPricesAbove(Page page, int minPrice) {
        int sum = 0;
        for (String cell : page.locator(TABLE + "//tr[td]/td[4]").allInnerTexts()) {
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
        Locator rows = page.locator(TABLE + "//tr[td]");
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
}
