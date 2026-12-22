package qa.starter.coach.m5.lesson2;

import java.util.Map;

/**
 * M5 Lesson 2, Checkpoint Coding: vòng lặp DRY kiểm tra nhiều field (CODING-RULES B-14, E-05, E-11).
 * KHUNG: viết hàm verifyAllValuesInAddVacancyFormAreDisplayedCorrectly(Map<String, Object> vacancy),
 * chạy Lesson2LocatorPageTest, rồi dán vào Coach (nộp code KHÔNG có comment).
 *
 * Trên Coach import: io.qameta.allure.Step, java.util.Map, ...BasePage, ...CommonLocators, ...Loggers, ...PlaywrightActions.
 *
 * Yêu cầu:
 * 1. @Step("Verify all values in Add Vacancy form are displayed correctly")
 * 2. for (String field : vacancy.keySet()), không tạo biến tạm expectedX / actualX thừa
 * 3. "Job Title" đọc bằng WebUI.getInnerText(CommonLocators.specificDropdownSelectedValue(field));
 *    "Description" bằng WebUI.getInputValue(CommonLocators.specificInputTextArea(field));
 *    các field còn lại bằng WebUI.getInputValue(CommonLocators.specificInputField(field))
 * 4. Lệch thì logger.failed(...) (không return; sau nó); xong vòng lặp có đúng MỘT logger.passed(...) tổng kết
 */
public class VacancyFormVerifier extends BasePage {
    private final Loggers logger;

    public VacancyFormVerifier(PlaywrightActions WebUI) {
        super(WebUI);
        this.logger = new Loggers();
    }

    // TODO: thêm @Step + vòng lặp DRY keySet() + chọn locator dropdown/textarea/input + logger.failed + logger.passed tổng kết
    public void verifyAllValuesInAddVacancyFormAreDisplayedCorrectly(Map<String, Object> vacancy) {
    }
}
