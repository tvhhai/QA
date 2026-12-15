package qa.starter.coach.m3.lesson1;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

/**
 * M3 Lesson 1, Live Coding bài 4: ô tìm Wikipedia, kết quả tải chậm sau khi nhấn Enter.
 * clear() xóa chữ cũ, fill() nhập, press("Enter") gửi bằng bàn phím.
 * Phải waitFor() kết quả đầu tiên rồi mới allInnerTexts(), nếu không có thể đọc ra danh sách rỗng.
 */
public class Lesson1WikipediaSearch {

    public List<String> searchWikipedia(Page page, String keyword) {
        Locator input = page.locator("#Wikipedia1_wikipedia-search-input");
        input.clear();
        input.fill(keyword);
        input.press("Enter");
        Locator links = page.locator("#Wikipedia1_wikipedia-search-results a");
        links.first().waitFor();
        return links.allInnerTexts();
    }
}
