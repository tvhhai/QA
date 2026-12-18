package qa.thucchien.driver;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import qa.thucchien.config.ConfigReader;
import qa.thucchien.utils.Log;

import java.nio.file.Path;

/**
 * Giữ Playwright, Browser, BrowserContext, Page cho TỪNG luồng (ThreadLocal),
 * để chạy song song (parallel="methods") mà các test không dùng chung trình duyệt.
 * Mỗi test: start() ở @BeforeMethod, stop() ở @AfterMethod.
 */
public final class DriverManager {

    private static final ThreadLocal<Playwright> PLAYWRIGHT = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    private DriverManager() {
    }

    public static void start() {
        Playwright playwright = Playwright.create();
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(ConfigReader.headless())
                .setSlowMo(ConfigReader.slowMoMs());
        Browser browser = switch (ConfigReader.browser().toLowerCase()) {
            case "firefox" -> playwright.firefox().launch(options);
            case "webkit" -> playwright.webkit().launch(options);
            default -> playwright.chromium().launch(options);
        };
        BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1366, 900));
        context.setDefaultTimeout(ConfigReader.timeoutMs());
        if (ConfigReader.traceOnFailure()) {
            context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true));
        }
        PLAYWRIGHT.set(playwright);
        BROWSER.set(browser);
        CONTEXT.set(context);
        PAGE.set(context.newPage());
        Log.info("Mở " + ConfigReader.browser() + " (headless=" + ConfigReader.headless() + ")");
    }

    public static Page page() {
        Page page = PAGE.get();
        if (page == null) {
            throw new IllegalStateException("Chưa có Page. Test phải kế thừa BaseTest.");
        }
        return page;
    }

    public static BrowserContext context() {
        return CONTEXT.get();
    }

    /** Đóng mọi thứ. Nếu traceFile khác null thì lưu trace trước khi đóng. */
    public static void stop(Path traceFile) {
        BrowserContext context = CONTEXT.get();
        try {
            if (context != null && ConfigReader.traceOnFailure()) {
                if (traceFile != null) {
                    context.tracing().stop(new Tracing.StopOptions().setPath(traceFile));
                    Log.info("Đã lưu trace: " + traceFile);
                } else {
                    context.tracing().stop();
                }
            }
        } finally {
            if (PLAYWRIGHT.get() != null) {
                PLAYWRIGHT.get().close();
            }
            PAGE.remove();
            CONTEXT.remove();
            BROWSER.remove();
            PLAYWRIGHT.remove();
        }
    }
}
