package qa.starter.tests.coach.m3.lesson1;

import org.junit.jupiter.api.Test;
import qa.starter.base.BaseUiTest;
import qa.starter.coach.m3.lesson1.Lesson1Basics;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Chạy thử Lesson1Basics trên máy: mvn test -Dtest=Lesson1WarmUpTest (thêm -Dheaded=true để xem trình duyệt). */
class Lesson1WarmUpTest extends BaseUiTest {

    @Test
    void warmUpFillsNameEmailAndPicksMale() {
        new Lesson1Basics().openAndFillBasicProfile(page, "Hai Tran", "hai@example.com");

        assertThat(page.locator("#name")).hasValue("Hai Tran");
        assertThat(page.locator("#email")).hasValue("hai@example.com");
        assertThat(page.locator("#male")).isChecked();
    }
}
