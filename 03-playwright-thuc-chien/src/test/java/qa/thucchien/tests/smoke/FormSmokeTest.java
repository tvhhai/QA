package qa.thucchien.tests.smoke;

import org.testng.annotations.Test;
import qa.thucchien.base.BaseTest;
import qa.thucchien.pages.FormPage;

/**
 * TEST MẪU (TC00). Đọc kỹ để làm theo cùng kiểu cho các TC trong BAI-TAP.md:
 * - kế thừa BaseTest (tự mở và đóng trình duyệt),
 * - @Test có description, groups (smoke/regression), priority,
 * - test KHÔNG gọi Playwright, KHÔNG viết locator: chỉ gọi page object,
 * - kiểm tra bằng hàm verify* của page (tự chờ, không Thread.sleep).
 */
public class FormSmokeTest extends BaseTest {

    @Test(description = "TC00 - Mở trang chủ, điền Name/Email, chọn Male, tick Sunday", groups = {
            "smoke" }, priority = 0)
    public void tc00_fillBasicForm() {
        FormPage form = new FormPage();
        form.openHome();
        form.verifyTitle("Automation Testing Practice");

        form.fillName("Hai Tran")
                .fillEmail("hai.tran@example.com")
                .chooseGender("Male")
                .tickDay("Sunday");

        form.verifyName("Hai Tran");
        form.verifyEmail("hai.tran@example.com");
        form.verifyGenderChecked("Male");
        form.verifyDayChecked("Sunday");
    }
}
