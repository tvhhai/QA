package qa.starter.coach.m3.lesson3;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.List;

/**
 * M3 Lesson 3, bảng phân trang #productTable (bài 7, 8). KHUNG: điền thân hàm,
 * chạy test, rồi dán thân hàm vào Coach.
 * Bảng có 4 cột ID | Name | Price | Select (checkbox), 5 dòng mỗi trang, 4
 * trang, giá dạng "$10.99".
 */
public class Lesson3ProductTable {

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
