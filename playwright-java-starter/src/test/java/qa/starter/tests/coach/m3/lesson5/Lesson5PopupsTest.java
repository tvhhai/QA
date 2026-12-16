package qa.starter.tests.coach.m3.lesson5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import qa.starter.base.BaseUiTest;
import qa.starter.coach.m3.lesson5.Lesson5Popups;

import java.nio.file.Files;
import java.nio.file.Path;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test thật cho L5. Bài chưa làm thì test FAIL là bình thường.
 * Chạy 1 bài: mvn test -Dtest="Lesson5PopupsTest#bai3*"   (thêm -Dheaded=true để xem trình duyệt)
 */
class Lesson5PopupsTest extends BaseUiTest {

    private static final String HOME = "https://testautomationpractice.blogspot.com/";
    private static final String DOWNLOAD_PAGE = "https://testautomationpractice.blogspot.com/p/download-files_25.html";
    private static final String FILE_1 = "src/test/resources/files/sample.txt";
    private static final String FILE_2 = "src/test/resources/files/sample2.txt";

    private final Lesson5Popups popups = new Lesson5Popups();

    @Test
    void bai1_promptAcceptedAndFileChosen() {
        page.navigate(HOME);
        popups.acceptPromptAndUploadFile(page, "Minh Nguyen", FILE_1);
        assertThat(page.locator("#demo")).containsText("Minh Nguyen");
        assertEquals("sample.txt", page.locator("#singleFileInput").evaluate("e => e.files[0].name"));
    }

    @Test
    void bai2_confirmAccept() {
        page.navigate(HOME);
        String text = popups.handleDialogAndGetResult(page, "#confirmBtn", true, null);
        assertTrue(text.contains("OK"), "confirm accept, #demo la: " + text);
    }

    @Test
    void bai2_confirmDismiss() {
        page.navigate(HOME);
        String text = popups.handleDialogAndGetResult(page, "#confirmBtn", false, null);
        assertTrue(text.contains("Cancel"), "confirm dismiss, #demo la: " + text);
    }

    @Test
    void bai2_promptWithText() {
        page.navigate(HOME);
        String text = popups.handleDialogAndGetResult(page, "#promptBtn", true, "Harry");
        assertTrue(text.contains("Harry"), "prompt, #demo la: " + text);
    }

    @Test
    void bai3_newTabReturnsUrlAndClosesChild() {
        page.navigate(HOME);
        String url = popups.openNewTabAndGetUrl(page);
        assertNotNull(url);
        assertTrue(url.startsWith("http"), "url la: " + url);
        assertEquals(1, page.context().pages().size(), "tab con chua dong");
    }

    @Test
    void bai4_uploadTwoFiles() {
        page.navigate(HOME);
        popups.uploadMultipleFiles(page, FILE_1, FILE_2, "sample2.txt");
        assertThat(page.locator("#multipleFilesStatus")).containsText("sample2.txt");
    }

    @Test
    void bai5_downloadInfoTxt(@TempDir Path tempDir) throws Exception {
        page.navigate(DOWNLOAD_PAGE);
        Path saved = popups.downloadTextFile(page, "Lesson 5 download", tempDir);
        assertNotNull(saved, "chua tra ve duong dan");
        assertEquals("info.txt", saved.getFileName().toString());
        assertTrue(Files.exists(saved), "file chua duoc luu");
        assertFalse(Files.readString(saved).isBlank(), "file rong");
    }
}
