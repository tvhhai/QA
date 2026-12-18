package qa.thucchien.base;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import qa.thucchien.listeners.TestListener;
import qa.thucchien.driver.DriverManager;
import qa.thucchien.utils.Log;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Mọi class test kế thừa BaseTest.
 * Trước mỗi test: mở trình duyệt mới (sạch cookie, sạch dữ liệu).
 * Sau mỗi test: nếu FAIL thì chụp màn hình + lưu trace vào target/, rồi đóng trình duyệt.
 * @Listeners: gắn TestListener cho mọi test, kể cả khi chạy lẻ bằng -Dtest.
 */
@Listeners(TestListener.class)
public abstract class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.start();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        Path trace = null;
        if (result.getStatus() == ITestResult.FAILURE) {
            String name = result.getTestClass().getRealClass().getSimpleName() + "_" + result.getMethod().getMethodName();
            Path shot = Paths.get("target", "screenshots", name + ".png");
            try {
                DriverManager.page().screenshot(new com.microsoft.playwright.Page.ScreenshotOptions()
                        .setPath(shot).setFullPage(true));
                Log.info("Đã chụp màn hình: " + shot);
            } catch (RuntimeException e) {
                Log.info("Không chụp được màn hình: " + e.getMessage());
            }
            trace = Paths.get("target", "traces", name + ".zip");
        }
        DriverManager.stop(trace);
    }
}
