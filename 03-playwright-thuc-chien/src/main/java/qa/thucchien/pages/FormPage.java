package qa.thucchien.pages;

import io.qameta.allure.Step;
import qa.thucchien.actions.WebUI;
import qa.thucchien.locators.FormLocators;

/**
 * Page object MẪU cho khối "Data Entry Form" (chỉ làm phần Name, Email, Gender, Days).
 * Dùng làm khuôn: các page khác (BookTablePage, AlertsPage...) bạn tự tạo theo đúng kiểu này.
 */
public class FormPage extends BasePage {

    @Step("Nhập tên: {name}")
    public FormPage fillName(String name) {
        WebUI.fill(FormLocators.NAME, name);
        return this;
    }

    @Step("Nhập email: {email}")
    public FormPage fillEmail(String email) {
        WebUI.fill(FormLocators.EMAIL, email);
        return this;
    }

    @Step("Chọn giới tính: {label}")
    public FormPage chooseGender(String label) {
        WebUI.check(String.format(FormLocators.GENDER_BY_LABEL, label));
        return this;
    }

    @Step("Tick ngày: {day}")
    public FormPage tickDay(String day) {
        WebUI.check(String.format(FormLocators.DAY_BY_LABEL, day));
        return this;
    }

    @Step("Kiểm tra tên = {expected}")
    public void verifyName(String expected) {
        WebUI.verifyValue(FormLocators.NAME, expected);
    }

    @Step("Kiểm tra email = {expected}")
    public void verifyEmail(String expected) {
        WebUI.verifyValue(FormLocators.EMAIL, expected);
    }

    @Step("Kiểm tra đã chọn giới tính {label}")
    public void verifyGenderChecked(String label) {
        WebUI.verifyChecked(String.format(FormLocators.GENDER_BY_LABEL, label));
    }

    @Step("Kiểm tra đã tick {day}")
    public void verifyDayChecked(String day) {
        WebUI.verifyChecked(String.format(FormLocators.DAY_BY_LABEL, day));
    }
}
