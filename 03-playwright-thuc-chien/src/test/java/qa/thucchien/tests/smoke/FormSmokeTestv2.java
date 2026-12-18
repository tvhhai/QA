package qa.thucchien.tests.smoke;

import org.testng.annotations.Test;

import qa.thucchien.base.BaseTest;
import qa.thucchien.pages.FormPage;

public class FormSmokeTestv2 extends BaseTest {
    @Test(description = "TC02 - Điền đủ Data Entry Form, chọn Female, tick Monday và Friday", groups = {
            "smoke" }, priority = 0)
    public void tc02_fillBasicForm() {
        FormPage form = new FormPage();
        form.openHome();
        form.verifyTitle("Automation Testing Practice");

        form.fillName("Tran Van Hai")
                .fillEmail("hai.tran@example.com")
                .fillPhone("0901234567")
                .fillAddress("123 Le Loi, District 1, HCM")
                .chooseGender("Female")
                .tickDay("Monday")
                .tickDay("Friday");

        form.verifyName("Tran Van Hai");
        form.verifyEmail("hai.tran@example.com");
        form.verifyPhone("0901234567");
        form.verifyAddress("123 Le Loi, District 1, HCM");
        form.verifyGenderChecked("Female");
        form.verifyDayNotChecked("Sunday");
        form.verifyDayChecked("Monday");
        form.verifyDayChecked("Friday");
    }
}
