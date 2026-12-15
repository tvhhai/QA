package qa.starter.coach.m3.lesson1;

import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * M3 Lesson 1, Live Coding bài 1 (Warm-Up): mở trang, kiểm tiêu đề, điền tên, email, chọn radio.
 * Đã qua trên Coach. fill() điền chữ, check() chọn radio/checkbox (không dùng click()).
 */
public class Lesson1WarmUp {

    public void openAndFillBasicProfile(Page page, String fullName, String email) {
        page.navigate("https://testautomationpractice.blogspot.com/");
        assertThat(page).hasTitle("Automation Testing Practice");
        page.locator("#name").fill(fullName);
        page.locator("#email").fill(email);
        page.locator("#male").check();
    }
}
