package qa.starter.coach.m3.lesson1;

import com.microsoft.playwright.Page;

/**
 * M3 Lesson 1, Live Coding bài 2: điền 3 ô, tick 2 lựa chọn, đọc lại giá trị.
 * inputValue() trả về chữ đang nằm trong ô nhập (khác innerText dùng cho phần tử thường).
 */
public class Lesson1BasicContactForm {

    public String fillBasicContactForm(Page page, String fullName, String phoneNumber, String streetAddress) {
        page.locator("#name").fill(fullName);
        page.locator("#phone").fill(phoneNumber);
        page.locator("#textarea").fill(streetAddress);
        page.locator("#female").check();
        page.locator("#monday").check();
        return page.locator("#name").inputValue();
    }
}
