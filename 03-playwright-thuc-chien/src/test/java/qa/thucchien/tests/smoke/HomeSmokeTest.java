package qa.thucchien.tests.smoke;

import org.testng.annotations.Test;

import qa.thucchien.base.BaseTest;
import qa.thucchien.pages.HomePage;

public class HomeSmokeTest extends BaseTest {

    private static final String EXPECTED_TITLE = "Automation Testing Practice";

    @Test(description = "TC01 - Mở trang chủ, kiểm tra tiêu đề tab và tiêu đề trang", groups = {
            "smoke" }, priority = 1)
    public void tc01_verifyHomeTitle() {
        HomePage home = new HomePage();
        home.openHome();
        home.verifyTitle(EXPECTED_TITLE);
        home.verifyHeader(EXPECTED_TITLE);
    }
}
