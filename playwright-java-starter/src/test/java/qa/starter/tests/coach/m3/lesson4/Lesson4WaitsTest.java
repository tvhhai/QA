package qa.starter.tests.coach.m3.lesson4;

import org.junit.jupiter.api.Test;
import qa.starter.base.BaseUiTest;
import qa.starter.coach.m3.lesson4.Lesson4Waits;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Test thật cho L4. Bài chưa làm thì test FAIL là bình thường.
 * Chạy 1 bài: mvn test -Dtest="Lesson4WaitsTest#bai1*"   (thêm -Dheaded=true để xem trình duyệt)
 */
class Lesson4WaitsTest extends BaseUiTest {

    private static final String HOME = "https://testautomationpractice.blogspot.com/";
    private static final String AJAX_PAGE = "https://testautomationpractice.blogspot.com/p/gui-elements-ajax-hidden.html";

    private final Lesson4Waits waits = new Lesson4Waits();

    @Test
    void bai1_buttonGoesStartStopStart() {
        page.navigate(HOME);
        waits.toggleTwice(page);
        assertThat(page.locator("//button[@onclick='toggleButton(this)']")).hasText("START");
    }

    @Test
    void bai2_returnsHeadingAfterAjaxLoads() {
        page.navigate(AJAX_PAGE);
        String heading = waits.loadAjaxContent(page);
        assertFalse(heading == null || heading.isBlank(), "heading rong: chua cho AJAX xong?");
        assertThat(page.locator("#statusLabel")).hasText("AJAX content loaded");
    }

    @Test
    void bai3_toggleInputThenCheckbox() {
        page.navigate(AJAX_PAGE);
        waits.verifyToggleAndCheckbox(page);
        assertThat(page.locator("#container #input2")).isHidden();
        assertThat(page.locator("#checkbox1")).isChecked();
    }
}
