package qa.starter.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import qa.starter.base.BaseUiTest;
import qa.starter.pages.TodoPage;

import java.util.concurrent.atomic.AtomicBoolean;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Ví dụ áp dụng test-checklist.md vào một tính năng thật (TodoMVC).
 * Mỗi test ghi rõ nó thuộc nhóm nào của checklist để bạn học cách "nghĩ cho nó hỏng".
 */
class TodoMvcTest extends BaseUiTest {

    private TodoPage todo;

    @BeforeEach
    void openApp() {
        todo = new TodoPage(page, BASE_URL).open();
    }

    // ---- Luồng chính (happy path) -----------------------------------------------------------------
    @Test
    @Tag("smoke")
    @DisplayName("Thêm 1 việc: xuất hiện trong danh sách và bộ đếm = 1")
    void addTodo() {
        todo.add("Học Playwright");

        assertThat(todo.itemTitles()).hasText(new String[] {"Học Playwright"});
        assertThat(todo.counter()).containsText("1");
    }

    @Test
    @Tag("smoke")
    @DisplayName("Đánh dấu hoàn thành: bộ đếm giảm, lọc Completed chỉ còn việc đó")
    void completeAndFilter() {
        todo.add("A").add("B");
        todo.complete("A");

        assertThat(todo.counter()).containsText("1");
        todo.filter("Completed");
        assertThat(todo.itemTitles()).hasText(new String[] {"A"});
        todo.filter("Active");
        assertThat(todo.itemTitles()).hasText(new String[] {"B"});
    }

    @Test
    @DisplayName("Xóa 1 việc")
    void deleteTodo() {
        todo.add("Xóa tôi").add("Giữ tôi");
        todo.delete("Xóa tôi");

        assertThat(todo.itemTitles()).hasText(new String[] {"Giữ tôi"});
    }

    // ---- Checklist nhóm 1: ô nhập văn bản -----------------------------------------------------------------
    @Test
    @DisplayName("[Checklist 1] Để trống và chỉ có khoảng trắng: không tạo việc mới")
    void emptyAndWhitespaceAreRejected() {
        todo.add("");
        todo.add("     ");

        assertThat(todo.items()).hasCount(0);
    }

    @Test
    @DisplayName("[Checklist 1] Khoảng trắng đầu/cuối được cắt bỏ")
    void leadingAndTrailingSpacesAreTrimmed() {
        todo.add("   có khoảng trắng   ");

        assertThat(todo.itemTitles()).hasText(new String[] {"có khoảng trắng"});
    }

    @Test
    @DisplayName("[Checklist 1] Tiếng Việt có dấu giữ nguyên")
    void vietnameseDiacriticsArePreserved() {
        String text = "Đăng nhập, thanh toán và xuất báo cáo — ệ ữ ơ";
        todo.add(text);

        assertThat(todo.itemTitles()).hasText(new String[] {text});
    }

    @Test
    @DisplayName("[Checklist 1] Chuỗi rất dài (1000 ký tự) vẫn được lưu đầy đủ")
    void veryLongTextIsAccepted() {
        String longText = "x".repeat(1000);
        todo.add(longText);

        assertThat(todo.items()).hasCount(1);
        assertThat(todo.itemTitles()).hasText(new String[] {longText});
    }

    @ParameterizedTest(name = "[Checklist 1] ký tự đặc biệt: {0}")
    @ValueSource(strings = {"it's", "say \"hi\"", "a & b", "100%", "back\\slash", "a;b--c", "<b>bold</b>"})
    void specialCharactersAreShownAsText(String text) {
        todo.add(text);

        assertThat(todo.itemTitles()).hasText(new String[] {text});
    }

    // ---- Checklist nhóm 15: bảo mật cơ bản -----------------------------------------------------------------
    @Test
    @DisplayName("[Checklist 15] Mã HTML/JS trong input không được thực thi (XSS)")
    void scriptLikeInputIsNotExecuted() {
        AtomicBoolean dialogShown = new AtomicBoolean(false);
        page.onDialog(dialog -> {
            dialogShown.set(true);
            dialog.dismiss();
        });

        String payload = "<img src=x onerror=alert(1)>";
        todo.add(payload);
        todo.reload();

        assertThat(todo.itemTitles()).hasText(new String[] {payload}); // hiển thị như văn bản thường
        assertFalse(dialogShown.get(), "Không được xuất hiện hộp thoại alert từ input của người dùng");
    }

    // ---- Checklist nhóm 9: trạng thái và điều hướng -----------------------------------------------------------------
    @Test
    @DisplayName("[Checklist 9] Dữ liệu còn nguyên sau khi tải lại trang")
    void stateSurvivesReload() {
        todo.add("Còn mãi");
        todo.complete("Còn mãi");

        todo.reload();

        assertThat(todo.itemTitles()).hasText(new String[] {"Còn mãi"});
        assertThat(todo.counter()).containsText("0");
    }

    @Test
    @DisplayName("[Checklist 7] Hai việc trùng tên vẫn được tạo thành hai mục riêng")
    void duplicateTitlesAreAllowed() {
        todo.add("Trùng").add("Trùng");

        assertThat(todo.items()).hasCount(2);
    }
}
