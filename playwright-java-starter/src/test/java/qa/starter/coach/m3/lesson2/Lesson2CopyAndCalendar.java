package qa.starter.coach.m3.lesson2;

import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * M3 Lesson 2, bài 4: double-click chép ô, rồi chọn ngày trên lịch.
 * Hai chỗ dễ sai: lịch chỉ được vẽ sau khi click #datepicker; và phải loại ô của tháng khác
 * (class ui-datepicker-other-month) kẻo ngày "15" khớp hai ô.
 */
public class Lesson2CopyAndCalendar {

    public void copyFieldAndPickCalendarDay(Page page, String dayNumber) {
        page.locator("//button[normalize-space()='Copy Text']").dblclick();
        assertThat(page.locator("#field2")).hasValue(page.locator("#field1").inputValue());
        page.locator("#datepicker").click();
        page.locator(String.format("//*[contains(@class, 'ui-datepicker-calendar')]//td[not(contains(@class, 'ui-datepicker-other-month'))]//a[normalize-space() = '%s']", dayNumber)).click();
    }
}
