package qa.starter.coach.m3.lesson5;

import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;

import java.nio.file.Path;
import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * M3 Lesson 5, dialog + tab mới + upload + download (5 bài). KHUNG: điền thân hàm,
 * chạy test, rồi dán thân hàm vào Coach. Dán lên Coach thì bỏ comment và println.
 * Coach tách thành 5 class, ở đây gom vào 1 class cho dễ chạy, chữ ký hàm giống hệt Coach.
 * Quy tắc chung: đăng ký listener (onceDialog, waitForPopup, waitForDownload) TRƯỚC khi click.
 * File mẫu để upload: src/test/resources/files/sample.txt và sample2.txt (đường dẫn tương đối).
 */
public class Lesson5Popups {

    /**
     * Bài 1 (khởi động). Trang chủ practice site.
     * 1. page.onceDialog(dialog -> dialog.accept(participantName)) TRƯỚC khi click #promptBtn,
     *    rồi assertThat(#demo).containsText(participantName)
     * 2. #singleFileInput.setInputFiles(Paths.get(relativeFilePath)), không dùng đường dẫn tuyệt đối
     */
    public void acceptPromptAndUploadFile(Page page, String participantName, String relativeFilePath) {
        // TODO
    }

    /**
     * Bài 2. Hàm dùng lại cho #alertBtn, #confirmBtn, #promptBtn.
     * 1. page.onceDialog(...) TRƯỚC khi click buttonSelector
     * 2. trong listener dùng if / else:
     *    promptText != null thì dialog.accept(promptText); else accept là true thì dialog.accept();
     *    còn lại dialog.dismiss()
     * 3. click buttonSelector, return text của #demo (đã trim)
     */
    public String handleDialogAndGetResult(Page page, String buttonSelector, boolean accept, String promptText) {
        // TODO
        return "";
    }

    /**
     * Bài 3. Click nút //button[normalize-space()='New Tab'] mở tab mới.
     * 1. bọc click trong page.waitForPopup(() -> ...) để lấy Page con
     * 2. waitForLoadState(), lưu url(), close() trang con, return url
     */
    public String openNewTabAndGetUrl(Page page) {
        // TODO
        return "";
    }

    /**
     * Bài 4. Upload nhiều file. #multipleFilesInput là input multiple, nút submit nằm trong #multipleFilesForm.
     * 1. setInputFiles(new Path[]{Paths.get(relPath1), Paths.get(relPath2)})
     * 2. click nút submit trong #multipleFilesForm, assertThat(#multipleFilesStatus).containsText(expectedFileName)
     */
    public void uploadMultipleFiles(Page page, String relPath1, String relPath2, String expectedFileName) {
        // TODO
    }

    /**
     * Bài 5. Trang https://testautomationpractice.blogspot.com/p/download-files_25.html
     * 1. fill #inputText bằng text, click #generateTxt (link #txtDownloadLink hiện ra)
     * 2. page.waitForDownload(() -> click #txtDownloadLink) để lấy Download
     * 3. suggestedFilename() phải là "info.txt", download.saveAs(targetDir.resolve(tên file)), return đường dẫn đó
     */
    public Path downloadTextFile(Page page, String text, Path targetDir) {
        // TODO
        return null;
    }
}
