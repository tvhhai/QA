package qa.starter.coach.m3.lesson2;

import com.microsoft.playwright.Page;

/**
 * M3 Lesson 2, bài 3: dropdown tự vẽ (div) phải click 2 lần; select multiple thật thì selectOption.
 * Mục nằm sâu trong danh sách cuộn cũng không cần cuộn tay: click() tự cuộn tới phần tử.
 */
public class Lesson2ComboAndAnimals {

    public void selectScrollingItemAndAnimals(Page page, String comboItemText, String[] animalValues) {
        page.locator("#comboBox").click();
        page.locator(String.format("//*[@id = 'dropdown']//*[contains(@class, 'option') and normalize-space() = '%s']", comboItemText)).click();
        page.locator("#animals").selectOption(animalValues);
    }
}
