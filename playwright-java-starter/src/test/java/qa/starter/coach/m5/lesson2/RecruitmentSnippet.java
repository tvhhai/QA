package qa.starter.coach.m5.lesson2;

/**
 * M5 Lesson 2, Live Coding: sửa hết vi phạm rule trong một cặp Locator + Page Object.
 * KHUNG: sửa thẳng trong file này, chạy Lesson2LocatorPageTest, rồi dán vào Coach (nộp code KHÔNG có comment).
 *
 * Trên Coach file bắt đầu bằng package com.tma.orangehrm.webui.pages và import:
 *   io.qameta.allure.Step, ...webui.base.BasePage, ...webui.locators.CommonLocators,
 *   ...core.utils.Locators, ...core.utils.Loggers, ...core.utils.PlaywrightActions
 * Ở đây các lớp đó là đồ giả cùng package nên không cần import.
 *
 * Phải sửa (CODING-RULES A-02..A-10, B-03..B-08, E-05, E-11):
 * 1. Hai locator: bọc Locators.create(...); dùng * thay h5; bọc cha là dialog contains(@class, 'oxd-dialog-sheet');
 *    dùng normalize-space(text()) và có khoảng trắng hai bên dấu =; buttonName/title là tham số.
 * 2. verifyDialog -> verifyDeleteConfirmationDialogTitleIsVisible(String expectedTitle, int timeout),
 *    @Step bắt đầu bằng Verify và có {expectedTitle}.
 * 3. if (!WebUI.checkLocatorIsVisible(...)) { logger.failed(...); } logger.passed(...);  KHÔNG có return; sau logger.failed,
 *    KHÔNG dùng logger.objectPassed trong Page Object.
 * 4. confirmDeleteAndWaitForCompletion() kết thúc bằng waitForSpinnerHiddenIfExists().
 */
public class RecruitmentSnippet extends BasePage {
    private final Loggers logger;

    public RecruitmentSnippet(PlaywrightActions WebUI) {
        super(WebUI);
        this.logger = new Loggers();
    }

    // VIOLATIONS: raw string, no parent-scope dialog wrap, cramped '=', tag 'h5' instead of '*'
    public static String specificDialogActionButton(String buttonName) {
        return String.format("//button[normalize-space(.)='%s']", buttonName);
    }

    public static String sectionHeading(String title) {
        return "//h5[normalize-space(.)='" + title + "']";
    }

    // VIOLATIONS: @Step missing 'Verify', 2-part method name, dead return after logger.failed, logger.objectPassed in Page Object
    @Step("Dialog title {expectedTitle}")
    public void verifyDialog(String expectedTitle, int timeout) {
        if (!WebUI.checkLocatorIsVisible(CommonLocators.specificDialogTitle(), timeout)) {
            logger.failed("Dialog title not visible");
            return;
        }
        logger.objectPassed("Dialog title is visible: " + expectedTitle);
    }

    // VIOLATIONS: missing Spinner Rule [B-08]
    @Step("Confirm delete action in dialog")
    public void confirmDeleteAndWaitForCompletion() {
        WebUI.click(specificDialogActionButton("Yes, Delete"));
    }
}
