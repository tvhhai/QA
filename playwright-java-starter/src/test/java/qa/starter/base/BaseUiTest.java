package qa.starter.base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Lớp nền cho mọi UI test.
 *
 * Quy tắc thiết kế:
 *  - 1 trình duyệt cho cả class (nhanh), 1 BrowserContext mới cho MỖI test (sạch cookie/localStorage -> test độc lập).
 *  - Luôn ghi trace; chỉ lưu file khi test FAIL (target/playwright/*-trace.zip + ảnh chụp màn hình).
 *  - Không dùng Thread.sleep: Playwright tự chờ, assertion kiểu assertThat(...) tự thử lại.
 */
public abstract class BaseUiTest {

    private static Playwright playwright;
    private static Browser browser;

    protected BrowserContext context;
    protected Page page;

    /** Mặc định: https://demo.playwright.dev/todomvc. Ghi đè: mvn test -DbaseUrl=... */
    protected static final String BASE_URL = System.getProperty("baseUrl", "https://demo.playwright.dev/todomvc");

    @RegisterExtension
    final FailureFlag failure = new FailureFlag();

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        boolean headed = Boolean.parseBoolean(System.getProperty("headed", "false"));
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(!headed));
    }

    @AfterAll
    static void closeBrowser() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    /**
     * Vì sao mỗi test một BrowserContext mới thay vì mở Browser mới (M3 Lesson 1, Q1):
     *  - Context giống hồ sơ ẩn danh nằm trong 1 tiến trình Browser: tạo mất vài mili-giây,
     *    còn mở Browser mới mất vài giây và tốn RAM.
     *  - Mỗi context có cookie, localStorage, session riêng, nên test này không làm bẩn test khác.
     *  - Nhờ vậy vừa chạy nhanh, vừa cách ly, vừa chạy song song an toàn.
     */
    @BeforeEach
    void createContext() {
        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1280, 720)
                .setLocale("vi-VN"));
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));
        page = context.newPage();
    }

    /**
     * Thứ tự đóng (M3 Lesson 1, Checkpoint): tạo từ ngoài vào trong
     * (Playwright, Browser, BrowserContext, Page), đóng ngược lại (page, context, browser, playwright).
     * Ở đây: mỗi test đóng context (kéo theo page) trong finally; cả class đóng browser rồi playwright
     * trong closeBrowser(). Không có finally thì test lỗi sẽ để rò tiến trình trình duyệt.
     */
    @AfterEach
    void closeContext(TestInfo info) throws IOException {
        try {
            if (failure.failed) {
                Path dir = Path.of("target", "playwright");
                Files.createDirectories(dir);
                String name = info.getTestClass().map(Class::getSimpleName).orElse("Test")
                        + "-" + info.getTestMethod().map(m -> m.getName()).orElse("test");
                page.screenshot(new Page.ScreenshotOptions().setPath(dir.resolve(name + ".png")).setFullPage(true));
                context.tracing().stop(new Tracing.StopOptions().setPath(dir.resolve(name + "-trace.zip")));
            } else {
                context.tracing().stop();
            }
        } finally {
            context.close();
        }
    }

    /** Ghi nhận test thất bại để @AfterEach biết có cần lưu trace hay không. */
    static final class FailureFlag implements TestExecutionExceptionHandler {
        volatile boolean failed;

        @Override
        public void handleTestExecutionException(ExtensionContext ctx, Throwable throwable) throws Throwable {
            failed = true;
            throw throwable;
        }
    }
}
