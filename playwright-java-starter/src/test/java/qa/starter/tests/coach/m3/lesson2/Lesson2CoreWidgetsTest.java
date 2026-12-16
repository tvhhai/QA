package qa.starter.tests.coach.m3.lesson2;

import org.junit.jupiter.api.Test;
import qa.starter.base.BaseUiTest;
import qa.starter.coach.m3.lesson2.Lesson2CoreWidgets;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Chạy thử Lesson2CoreWidgets: mvn test -Dtest=Lesson2CoreWidgetsTest (thêm -Dheaded=true để xem trình duyệt). */
class Lesson2CoreWidgetsTest extends BaseUiTest {

    @Test
    void selectsCountryDoubleClicksAndDragsDrop() {
        page.navigate("https://testautomationpractice.blogspot.com/");

        new Lesson2CoreWidgets().interactWithCoreWidgets(page, "canada");

        assertThat(page.locator("#country")).hasValue("canada");
        assertThat(page.locator("#droppable")).hasText("Dropped!");
    }
}
