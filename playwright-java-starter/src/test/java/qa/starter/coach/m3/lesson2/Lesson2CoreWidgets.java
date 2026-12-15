package qa.starter.coach.m3.lesson2;

import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * M3 Lesson 2, Live Coding bài 1: chọn nước (select thật), double-click, kéo thả.
 * selectOption chỉ dùng cho thẻ select thật; dragTo(đích) kéo phần tử này thả lên phần tử kia.
 */
public class Lesson2CoreWidgets {

    public void interactWithCoreWidgets(Page page, String countryValue) {
        page.locator("#country").selectOption(countryValue);
        page.locator("//button[normalize-space()='Copy Text']").dblclick();
        page.locator("#draggable").dragTo(page.locator("#droppable"));
        assertThat(page.locator("#droppable")).hasText("Dropped!");
    }
}
