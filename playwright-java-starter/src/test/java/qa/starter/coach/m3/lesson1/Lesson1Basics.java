package qa.starter.coach.m3.lesson1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.WaitUntilState;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * M3 Lesson 1: Browser, điều hướng, nhập liệu (gom 5 file cũ vào 1 class, giống L4 và L5).
 */
public class Lesson1Basics {

    // ===== Bài 1 (Warm-Up) =====
    // M3 Lesson 1, Live Coding bài 1 (Warm-Up): mở trang, kiểm tiêu đề, điền tên, email, chọn radio.
    // Đã qua trên Coach. fill() điền chữ, check() chọn radio/checkbox (không dùng click()).
    public void openAndFillBasicProfile(Page page, String fullName, String email) {
        page.navigate("https://testautomationpractice.blogspot.com/");
        assertThat(page).hasTitle("Automation Testing Practice");
        page.locator("#name").fill(fullName);
        page.locator("#email").fill(email);
        page.locator("#male").check();
    }

    // ===== Bài 2 =====
    // M3 Lesson 1, Live Coding bài 2: điền 3 ô, tick 2 lựa chọn, đọc lại giá trị.
    // inputValue() trả về chữ đang nằm trong ô nhập (khác innerText dùng cho phần tử thường).
    public String fillBasicContactForm(Page page, String fullName, String phoneNumber, String streetAddress) {
        page.locator("#name").fill(fullName);
        page.locator("#phone").fill(phoneNumber);
        page.locator("#textarea").fill(streetAddress);
        page.locator("#female").check();
        page.locator("#monday").check();
        return page.locator("#name").inputValue();
    }

    // ===== Bài 3 =====
    // M3 Lesson 1, Live Coding bài 3: chọn radio/checkbox theo chữ của label.
    // Trên trang này input đứng TRƯỚC label cùng cha, nên đi bằng preceding-sibling::input (xem trang XPath M2).
    // Luôn dùng check(), không dùng click(): check() tự biết trạng thái nên không bỏ chọn khi gọi lại.
    private static final String INPUT_BY_LABEL = "//label[normalize-space(.) = '%s']/preceding-sibling::input";

    public void selectGenderAndDays(Page page, String genderLabel, List<String> dayLabels) {
        page.locator(String.format(INPUT_BY_LABEL, genderLabel)).check();
        for (String day : dayLabels) {
            page.locator(String.format(INPUT_BY_LABEL, day)).check();
        }
    }

    // ===== Bài 4 =====
    // M3 Lesson 1, Live Coding bài 4: ô tìm Wikipedia, kết quả tải chậm sau khi nhấn Enter.
    // clear() xóa chữ cũ, fill() nhập, press("Enter") gửi bằng bàn phím.
    // Phải waitFor() kết quả đầu tiên rồi mới allInnerTexts(), nếu không có thể đọc ra danh sách rỗng.
    public List<String> searchWikipedia(Page page, String keyword) {
        Locator input = page.locator("#Wikipedia1_wikipedia-search-input");
        input.clear();
        input.fill(keyword);
        input.press("Enter");
        Locator links = page.locator("#Wikipedia1_wikipedia-search-results a");
        links.first().waitFor();
        return links.allInnerTexts();
    }

    // ===== Q&A và Checkpoint =====
    // M3 Lesson 1, các ví dụ Q&A và Checkpoint (đều đã qua 10/10).
    //  - Q1: mỗi test một BrowserContext (nhẹ, cách ly cookie/session), không mở Browser mới.
    //  - Q2: assertThat(page).hasURL(...) tự thử lại; page.url().contains(...) chỉ chụp một lần nên dễ flaky.
    //  - Q3 và Extra 2: navigate chờ "load" mặc định; DOMCONTENTLOADED trả về sớm, rồi kiểm bằng assertion.
    //  - Extra 1: tạo từ ngoài vào trong, đóng ngược lại.
    public static void objectOrder() {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch();
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        try {
            page.navigate("https://testautomationpractice.blogspot.com/",
                    new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
            assertThat(page).hasTitle("Automation Testing Practice");
        } finally {
            page.close();
            context.close();
            browser.close();
            playwright.close();
        }
    }
}
