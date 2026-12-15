package qa.starter.coach.m3.lesson1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.WaitUntilState;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * M3 Lesson 1, các ví dụ Q&A và Checkpoint (đều đã qua 10/10).
 *  - Q1: mỗi test một BrowserContext (nhẹ, cách ly cookie/session), không mở Browser mới.
 *  - Q2: assertThat(page).hasURL(...) tự thử lại; page.url().contains(...) chỉ chụp một lần nên dễ flaky.
 *  - Q3 và Extra 2: navigate chờ "load" mặc định; DOMCONTENTLOADED trả về sớm, rồi kiểm bằng assertion.
 *  - Extra 1: tạo từ ngoài vào trong, đóng ngược lại.
 */
public class Lesson1Checkpoint {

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
