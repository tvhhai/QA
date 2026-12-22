package qa.starter.coach.m5.lesson1;

/**
 * M5 Lesson 1, Live Coding: đăng ký ClaimPage vào BaseTest đủ 5 điểm (CODING-RULES [B-10]).
 * KHUNG: điền 5 TODO, chạy Lesson1FrameworkTest, rồi dán vào Coach (nộp code KHÔNG có comment).
 *
 * Trên Coach file bắt đầu bằng:
 *   import org.testng.annotations.AfterClass;
 *   import org.testng.annotations.BeforeClass;
 *   import com.tma.orangehrm.webui.pages.ClaimPage;
 *   import com.tma.orangehrm.core.utils.PlaywrightActions;
 * Ở đây BeforeClass, AfterClass, ClaimPage, PlaywrightActions là đồ giả cùng package nên không cần import.
 *
 * 5 điểm:
 * 1. private ThreadLocal<ClaimPage> threadLocalClaimPage = new ThreadLocal<>();
 * 2. protected ClaimPage claimPage;
 * 3. protected ClaimPage getClaimPage(): nếu threadLocalClaimPage.get() == null thì tạo
 *    new ClaimPage(threadLocalWebUI.get()) và set vào; rồi trả threadLocalClaimPage.get()
 * 4. initClaimPage(): claimPage = getClaimPage();
 * 5. cleanupClaimPage(): threadLocalClaimPage.remove();
 */
public class ClaimBaseTestExtension {
    private static ThreadLocal<PlaywrightActions> threadLocalWebUI = new ThreadLocal<>();

    // TODO 1: private ThreadLocal<ClaimPage> threadLocalClaimPage
    // TODO 2: protected ClaimPage claimPage

    // TODO 3: protected ClaimPage getClaimPage() lazy initialization

    @BeforeClass(alwaysRun = true)
    public void initClaimPage() {
        // TODO 4: assign claimPage = getClaimPage();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupClaimPage() {
        // TODO 5: remove ThreadLocal to avoid parallel memory/context leaks
    }
}
