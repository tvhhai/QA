package qa.starter.tests.coach.m3.lesson4;

import org.junit.jupiter.api.Test;
import qa.starter.base.BaseUiTest;
import qa.starter.coach.m3.lesson4.Lesson4Waits;

/**
 * Chạy thử cho vui: KHÔNG có assert, không bao giờ FAIL. Chỉ gọi hàm rồi in kết quả.
 * Chạy: mvn -q test -Dtest=Lesson4WaitsTryTest   (-q: chỉ còn dòng in của bạn)
 */
class Lesson4WaitsTryTest extends BaseUiTest {

    private final Lesson4Waits waits = new Lesson4Waits();

    @Test
    void tryBai1() {
        page.navigate("https://testautomationpractice.blogspot.com/");
        waits.toggleTwice(page);
        System.out.println(">>> bai1 xong, chu nut: "
                + page.locator("//button[@onclick='toggleButton(this)']").innerText());
    }

    @Test
    void tryBai2() {
        page.navigate("https://testautomationpractice.blogspot.com/p/gui-elements-ajax-hidden.html");
        System.out.println(">>> bai2 tra ve: " + waits.loadAjaxContent(page));
    }

    @Test
    void tryBai3() {
        page.navigate("https://testautomationpractice.blogspot.com/p/gui-elements-ajax-hidden.html");
        waits.verifyToggleAndCheckbox(page);
        System.out.println(">>> bai3 xong, #checkbox1 checked = " + page.locator("#checkbox1").isChecked());
    }
}
