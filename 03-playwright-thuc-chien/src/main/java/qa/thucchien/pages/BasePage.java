package qa.thucchien.pages;

import io.qameta.allure.Step;
import qa.thucchien.actions.WebUI;
import qa.thucchien.config.ConfigReader;

/**
 * Lớp cha của mọi page object. Gom các việc chung của mọi trang.
 * Page con: chứa thao tác nghiệp vụ (fillForm, chooseCountry...) và hàm verify*,
 * lấy locator từ package locators, và chỉ gọi WebUI.
 */
public abstract class BasePage {

    /** Mở trang chủ của site (base.url trong config). */
    @Step("Mở trang chủ")
    public void openHome() {
        WebUI.navigate(ConfigReader.baseUrl());
    }

    @Step("Kiểm tra tiêu đề tab = {expected}")
    public void verifyTitle(String expected) {
        WebUI.verifyTitle(expected);
    }
}
