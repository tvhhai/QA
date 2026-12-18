package qa.thucchien.tests.smoke;

import org.testng.annotations.Test;
import qa.thucchien.base.BaseTest;
import qa.thucchien.pages.RoleFormPage;

/**
 * BẢN THAM KHẢO: TC00 và TC01 viết lại bằng locator theo vai trò.
 * So với FormSmokeTest/HomeSmokeTest: phần test GẦN NHƯ Y HỆT, chỉ khác page.
 * Đó chính là lợi ích của POM: đổi cách tìm phần tử không phải sửa test.
 */
public class RoleSmokeTest extends BaseTest {

    private static final String EXPECTED_TITLE = "Automation Testing Practice";

    @Test(description = "TC00R - (role) Điền Name/Email, chọn Male, tick Sunday",
            groups = { "smoke", "role" }, priority = 0)
    public void tc00r_fillBasicFormByRole() {
        RoleFormPage form = new RoleFormPage();
        form.openHome();

        form.fillName("Hai Tran")
                .fillEmail("hai.tran@example.com")
                .chooseGender("Male")
                .tickDay("Sunday");

        form.verifyName("Hai Tran");
        form.verifyEmail("hai.tran@example.com");
        form.verifyGenderChecked("Male");
        form.verifyDayChecked("Sunday");
    }

    @Test(description = "TC01R - (role) Kiểm tra tiêu đề tab và tiêu đề trang",
            groups = { "smoke", "role" }, priority = 1)
    public void tc01r_verifyHomeTitleByRole() {
        RoleFormPage page = new RoleFormPage();
        page.openHome();
        page.verifyTitle(EXPECTED_TITLE);
        page.verifyHeader(EXPECTED_TITLE);
    }
}
