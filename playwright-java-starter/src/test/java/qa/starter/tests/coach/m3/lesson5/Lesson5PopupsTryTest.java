package qa.starter.tests.coach.m3.lesson5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import qa.starter.base.BaseUiTest;
import qa.starter.coach.m3.lesson5.Lesson5Popups;

import java.nio.file.Path;

/**
 * Chạy thử cho vui: KHÔNG có assert, không bao giờ FAIL. Chỉ gọi hàm rồi in kết quả.
 * Chạy: mvn -q test -Dtest=Lesson5PopupsTryTest   (-q: chỉ còn dòng in của bạn)
 */
class Lesson5PopupsTryTest extends BaseUiTest {

    private static final String HOME = "https://testautomationpractice.blogspot.com/";

    private final Lesson5Popups popups = new Lesson5Popups();

    @Test
    void tryBai1() {
        page.navigate(HOME);
        popups.acceptPromptAndUploadFile(page, "Minh Nguyen", "src/test/resources/files/sample.txt");
        System.out.println(">>> bai1 #demo = " + page.locator("#demo").innerText());
    }

    @Test
    void tryBai2() {
        page.navigate(HOME);
        System.out.println(">>> bai2 confirm OK     : " + popups.handleDialogAndGetResult(page, "#confirmBtn", true, null));
        System.out.println(">>> bai2 confirm Cancel : " + popups.handleDialogAndGetResult(page, "#confirmBtn", false, null));
        System.out.println(">>> bai2 prompt Harry   : " + popups.handleDialogAndGetResult(page, "#promptBtn", true, "Harry"));
    }

    @Test
    void tryBai3() {
        page.navigate(HOME);
        System.out.println(">>> bai3 url tab moi: " + popups.openNewTabAndGetUrl(page));
    }

    @Test
    void tryBai4() {
        page.navigate(HOME);
        popups.uploadMultipleFiles(page, "src/test/resources/files/sample.txt", "src/test/resources/files/sample2.txt", "sample2.txt");
        System.out.println(">>> bai4 #multipleFilesStatus = " + page.locator("#multipleFilesStatus").innerText());
    }

    @Test
    void tryBai5(@TempDir Path tempDir) {
        page.navigate("https://testautomationpractice.blogspot.com/p/download-files_25.html");
        System.out.println(">>> bai5 file luu o: " + popups.downloadTextFile(page, "Lesson 5 download", tempDir));
    }
}
