package qa.thucchien.pages;

import io.qameta.allure.Step;
import qa.thucchien.actions.WebUI;
import qa.thucchien.locators.RoleLocators;

/**
 * BẢN THAM KHẢO của FormPage + HomePage, dùng locator theo vai trò (RoleLocators).
 * Cùng tên hàm, cùng cách gọi từ test: test không cần biết page dùng XPath hay role.
 */
public class RoleFormPage extends BasePage {

    @Step("Kiểm tra tiêu đề trang = {expectedText}")
    public void verifyHeader(String expectedText) {
        WebUI.verifyText(RoleLocators.header(), expectedText);
    }

    @Step("Nhập tên: {name}")
    public RoleFormPage fillName(String name) {
        WebUI.fill(RoleLocators.nameInput(), name);
        return this;
    }

    @Step("Nhập email: {email}")
    public RoleFormPage fillEmail(String email) {
        WebUI.fill(RoleLocators.emailInput(), email);
        return this;
    }

    @Step("Chọn giới tính: {label}")
    public RoleFormPage chooseGender(String label) {
        WebUI.check(RoleLocators.gender(label));
        return this;
    }

    @Step("Tick ngày: {day}")
    public RoleFormPage tickDay(String day) {
        WebUI.check(RoleLocators.day(day));
        return this;
    }

    @Step("Kiểm tra tên = {expected}")
    public void verifyName(String expected) {
        WebUI.verifyValue(RoleLocators.nameInput(), expected);
    }

    @Step("Kiểm tra email = {expected}")
    public void verifyEmail(String expected) {
        WebUI.verifyValue(RoleLocators.emailInput(), expected);
    }

    @Step("Kiểm tra đã chọn giới tính {label}")
    public void verifyGenderChecked(String label) {
        WebUI.verifyChecked(RoleLocators.gender(label));
    }

    @Step("Kiểm tra đã tick {day}")
    public void verifyDayChecked(String day) {
        WebUI.verifyChecked(RoleLocators.day(day));
    }
}
