package qa.thucchien.pages;

import io.qameta.allure.Step;
import qa.thucchien.actions.WebUI;
import qa.thucchien.locators.FormLocators;

/**
 * Page object MẪU cho khối "Data Entry Form".
 * Dùng làm khuôn: các page khác (BookTablePage, AlertsPage...) bạn tự tạo theo đúng kiểu này.
 *
 * Cách sắp xếp:
 *  - Khối THAO TÁC ở trên, khối KIỂM TRA ở dưới.
 *  - Trong mỗi khối, xếp theo thứ tự ô trên form: Name, Email, Phone, Address, Gender, Days.
 *  - Cặp Checked / NotChecked nằm liền nhau.
 */
public class FormPage extends BasePage {

    // ================= Thao tác =================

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

    @Step("Nhập số điện thoại: {phone}")
    public FormPage fillPhone(String phone) {
        WebUI.fill(FormLocators.PHONE, phone);
        return this;
    }

    @Step("Nhập địa chỉ: {address}")
    public FormPage fillAddress(String address) {
        WebUI.fill(FormLocators.ADDRESS, address);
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

    // ================= Kiểm tra =================

    @Step("Kiểm tra tên = {expected}")
    public void verifyName(String expected) {
        WebUI.verifyValue(FormLocators.NAME, expected);
    }

    @Step("Kiểm tra email = {expected}")
    public void verifyEmail(String expected) {
        WebUI.verifyValue(FormLocators.EMAIL, expected);
    }

    @Step("Kiểm tra số điện thoại = {expected}")
    public void verifyPhone(String expected) {
        WebUI.verifyValue(FormLocators.PHONE, expected);
    }

    @Step("Kiểm tra địa chỉ = {expected}")
    public void verifyAddress(String expected) {
        WebUI.verifyValue(FormLocators.ADDRESS, expected);
    }

    @Step("Kiểm tra đã chọn giới tính {label}")
    public void verifyGenderChecked(String label) {
        WebUI.verifyChecked(String.format(FormLocators.GENDER_BY_LABEL, label));
    }

    @Step("Kiểm tra giới tính {label} không được chọn")
    public void verifyGenderNotChecked(String label) {
        WebUI.verifyNotChecked(String.format(FormLocators.GENDER_BY_LABEL, label));
    }

    @Step("Kiểm tra đã tick {day}")
    public void verifyDayChecked(String day) {
        WebUI.verifyChecked(String.format(FormLocators.DAY_BY_LABEL, day));
    }

    @Step("Kiểm tra {day} không được tick")
    public void verifyDayNotChecked(String day) {
        WebUI.verifyNotChecked(String.format(FormLocators.DAY_BY_LABEL, day));
    }
}
