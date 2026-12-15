package qa.starter.coach.m3.lesson3;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * M3 Lesson 3, bảng động #taskTable (bài 4, 5, 6): hàng và cột bị xáo mỗi lần tải.
 * Cách làm chung: tìm số cột từ tiêu đề bằng đếm các th đứng trước. Kết quả đó là chỉ số
 * 0-based nên đưa thẳng vào nth(); chỉ khi đặt vào XPath td[N] mới cần cộng 1.
 */
public class Lesson3TaskTable {

    private static final String TABLE = "//table[@id='taskTable']";

    /** Số cột (0-based) của tiêu đề; cộng 1 nếu dùng trong XPath td[N]. */
    private int columnIndex(Page page, String header) {
        return page.locator(String.format(TABLE + "//th[normalize-space() = '%s']/preceding-sibling::th", header)).count();
    }

    /** Bỏ đơn vị ("2.8 Mbps" -> 2.8) trước khi parse, nếu không parseDouble sẽ ném lỗi. */
    private double number(String cellText) {
        return Double.parseDouble(cellText.replaceAll("[^0-9.]", ""));
    }

    /** Bài 4: ô CPU của Chrome phải khớp nhãn tóm tắt. assertThat tự thử lại. */
    public void verifyChromeCpuMatchesSummary(Page page) {
        int col = columnIndex(page, "CPU (%)") + 1;
        String cpu = page.locator(String.format(TABLE + "//tr[td[normalize-space() = 'Chrome']]/td[%d]", col))
                .innerText().trim();
        assertThat(page.locator(".chrome-cpu")).hasText(cpu);
    }

    /** Bài 5: tên các process có giá trị của cột lớn hơn ngưỡng. */
    public List<String> getProcessesWithNetworkAbove(Page page, String columnHeader, double minMbps) {
        List<String> matchingNames = new ArrayList<>();
        int col = columnIndex(page, columnHeader);
        Locator rows = page.locator(TABLE + "//tbody/tr");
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
        Locator rows = page.locator(TABLE + "//tbody/tr");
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
}
