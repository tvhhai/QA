package qa.starter.coach.m5.lesson2;

/** Rút gọn từ webui/locators/CommonLocators: chỉ các hàm mà hai bài L2 dùng. */
public class CommonLocators {
    public static String specificDialogTitle() {
        return Locators.create("//*[contains(@class, 'dialog-popup')]//*[contains(@class, 'title')]");
    }

    public static String specificDropdownSelectedValue(String label) {
        return Locators.create(String.format("//label[normalize-space(text()) = '%s']/following::*[contains(@class, 'select-text')][1]", label));
    }

    public static String specificInputTextArea(String label) {
        return Locators.create(String.format("//label[normalize-space(text()) = '%s']/following::textarea[1]", label));
    }

    public static String specificInputField(String label) {
        return Locators.create(String.format("//label[normalize-space(text()) = '%s']/following::input[1]", label));
    }
}
