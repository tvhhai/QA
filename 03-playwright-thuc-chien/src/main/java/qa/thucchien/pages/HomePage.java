package qa.thucchien.pages;

import io.qameta.allure.Step;
import qa.thucchien.actions.WebUI;
import qa.thucchien.locators.HomeLocators;

/**
 * Page cho phần chung của trang chủ (đầu trang, menu...).
 * Các khối riêng (form, bảng, alert...) có page riêng.
 */
public class HomePage extends BasePage {

    @Step("Kiểm tra tiêu đề trang = {expectedText}")
    public void verifyHeader(String expectedText) {
        WebUI.verifyText(HomeLocators.HEADER, expectedText);
    }
}
