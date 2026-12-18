package qa.thucchien.pages;

import qa.thucchien.actions.WebUI;
import qa.thucchien.locators.FormLocators;

/**
 * Page object MẪU cho khối "Data Entry Form" (chỉ làm phần Name, Email, Gender, Days).
 * Dùng làm khuôn: các page khác (BookTablePage, AlertsPage...) bạn tự tạo theo đúng kiểu này.
 */
public class FormPage extends BasePage {

    public FormPage fillName(String name) {
        WebUI.fill(FormLocators.NAME, name);
        return this;
    }

    public FormPage fillEmail(String email) {
        WebUI.fill(FormLocators.EMAIL, email);
        return this;
    }

    public FormPage chooseGender(String label) {
        WebUI.check(String.format(FormLocators.GENDER_BY_LABEL, label));
        return this;
    }

    public FormPage tickDay(String day) {
        WebUI.check(String.format(FormLocators.DAY_BY_LABEL, day));
        return this;
    }

    public void verifyName(String expected) {
        WebUI.verifyValue(FormLocators.NAME, expected);
    }

    public void verifyEmail(String expected) {
        WebUI.verifyValue(FormLocators.EMAIL, expected);
    }

    public void verifyGenderChecked(String label) {
        WebUI.verifyChecked(String.format(FormLocators.GENDER_BY_LABEL, label));
    }

    public void verifyDayChecked(String day) {
        WebUI.verifyChecked(String.format(FormLocators.DAY_BY_LABEL, day));
    }
}
