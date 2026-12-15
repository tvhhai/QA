package qa.starter.coach.m3.lesson2;

import com.microsoft.playwright.Page;

/**
 * M3 Lesson 2, bài 2: hover mở menu rồi click mục, chọn nhiều màu cùng lúc.
 * selectOption nhận mảng String[] để chọn nhiều giá trị trong select multiple.
 */
public class Lesson2HoverAndColors {

    public void hoverMenuAndSelectColors(Page page, String menuText, String[] colorValues) {
        page.locator("//button[normalize-space()='Point Me']").hover();
        page.locator(String.format("//*[contains(@class, 'dropdown-content')]//a[normalize-space() = '%s']", menuText)).click();
        page.locator("#colors").selectOption(colorValues);
    }
}
