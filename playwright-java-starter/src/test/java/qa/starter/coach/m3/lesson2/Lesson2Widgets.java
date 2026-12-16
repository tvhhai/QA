package qa.starter.coach.m3.lesson2;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.Map;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * M3 Lesson 2: dropdown, hover, kéo thả, lịch, fillForm (gom 5 file cũ vào 1 class, giống L4 và L5).
 */
public class Lesson2Widgets {

    // ===== Bài 1 =====
    // M3 Lesson 2, Live Coding bài 1: chọn nước (select thật), double-click, kéo thả.
    // selectOption chỉ dùng cho thẻ select thật; dragTo(đích) kéo phần tử này thả lên phần tử kia.
    public void interactWithCoreWidgets(Page page, String countryValue) {
        page.locator("#country").selectOption(countryValue);
        page.locator("//button[normalize-space()='Copy Text']").dblclick();
        page.locator("#draggable").dragTo(page.locator("#droppable"));
        assertThat(page.locator("#droppable")).hasText("Dropped!");
    }

    // ===== Bài 2 =====
    // M3 Lesson 2, bài 2: hover mở menu rồi click mục, chọn nhiều màu cùng lúc.
    // selectOption nhận mảng String[] để chọn nhiều giá trị trong select multiple.
    public void hoverMenuAndSelectColors(Page page, String menuText, String[] colorValues) {
        page.locator("//button[normalize-space()='Point Me']").hover();
        page.locator(String.format("//*[contains(@class, 'dropdown-content')]//a[normalize-space() = '%s']", menuText)).click();
        page.locator("#colors").selectOption(colorValues);
    }

    // ===== Bài 3 =====
    // M3 Lesson 2, bài 3: dropdown tự vẽ (div) phải click 2 lần; select multiple thật thì selectOption.
    // Mục nằm sâu trong danh sách cuộn cũng không cần cuộn tay: click() tự cuộn tới phần tử.
    public void selectScrollingItemAndAnimals(Page page, String comboItemText, String[] animalValues) {
        page.locator("#comboBox").click();
        page.locator(String.format("//*[@id = 'dropdown']//*[contains(@class, 'option') and normalize-space() = '%s']", comboItemText)).click();
        page.locator("#animals").selectOption(animalValues);
    }

    // ===== Bài 4 =====
    // M3 Lesson 2, bài 4: double-click chép ô, rồi chọn ngày trên lịch.
    // Hai chỗ dễ sai: lịch chỉ được vẽ sau khi click #datepicker; và phải loại ô của tháng khác
    // (class ui-datepicker-other-month) kẻo ngày "15" khớp hai ô.
    public void copyFieldAndPickCalendarDay(Page page, String dayNumber) {
        page.locator("//button[normalize-space()='Copy Text']").dblclick();
        assertThat(page.locator("#field2")).hasValue(page.locator("#field1").inputValue());
        page.locator("#datepicker").click();
        page.locator(String.format("//*[contains(@class, 'ui-datepicker-calendar')]//td[not(contains(@class, 'ui-datepicker-other-month'))]//a[normalize-space() = '%s']", dayNumber)).click();
    }

    // ===== Bài 5 (Capstone) =====
    // M3 Lesson 2, bài 5 (Capstone): một hàm điền form dùng cho mọi form.
    // Lặp qua Map selector -> giá trị, xem ô là loại nào rồi gọi đúng hàm:
    // select -> selectOption, radio/checkbox -> check, còn lại -> fill. Thêm loại ô mới chỉ thêm một nhánh else if.
    public void fillForm(Page page, Map<String, String> formData) {
        for (Map.Entry<String, String> entry : formData.entrySet()) {
            Locator field = page.locator(entry.getKey());
            String tag = field.evaluate("el => el.tagName.toLowerCase()").toString();
            String type = String.valueOf(field.getAttribute("type"));
            if (tag.equals("select")) {
                field.selectOption(entry.getValue());
            } else if (type.equals("radio") || type.equals("checkbox")) {
                field.check();
            } else {
                field.fill(entry.getValue());
            }
        }
    }
}
