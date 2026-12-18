package qa.thucchien.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import qa.thucchien.utils.Log;

/**
 * In ra đầu/cuối mỗi test và bảng tổng kết cuối suite.
 * Gắn cho mọi test bằng @Listeners ở BaseTest.
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        Log.info("===== BẮT ĐẦU " + name(result) + " =====");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        Log.pass(name(result) + " (" + millis(result) + " ms)");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Throwable t = result.getThrowable();
        String msg = t == null ? "" : t.getClass().getSimpleName() + ": " + firstLine(t.getMessage());
        Log.fail(name(result) + " (" + millis(result) + " ms) -> " + msg);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        Log.info("SKIP " + name(result));
    }

    @Override
    public void onFinish(ITestContext context) {
        Log.info(String.format("TỔNG KẾT '%s': pass=%d, fail=%d, skip=%d", context.getName(),
                context.getPassedTests().size(), context.getFailedTests().size(), context.getSkippedTests().size()));
    }

    private static String name(ITestResult r) {
        String desc = r.getMethod().getDescription();
        return r.getTestClass().getRealClass().getSimpleName() + "." + r.getMethod().getMethodName()
                + (desc == null || desc.isBlank() ? "" : " [" + desc + "]");
    }

    private static long millis(ITestResult r) {
        return r.getEndMillis() - r.getStartMillis();
    }

    private static String firstLine(String s) {
        return s == null ? "" : s.lines().findFirst().orElse("");
    }
}
