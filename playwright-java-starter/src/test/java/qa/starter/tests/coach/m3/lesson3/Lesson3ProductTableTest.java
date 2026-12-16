package qa.starter.tests.coach.m3.lesson3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import qa.starter.base.BaseUiTest;
import qa.starter.coach.m3.lesson3.Lesson3ProductTable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Chạy thử bài 7 và 8: mvn test -Dtest=Lesson3ProductTableTest
 * Xem trình duyệt: thêm -Dheaded=true. Chạy riêng một bài: -Dtest=Lesson3ProductTableTest#bai7_...
 * Test sẽ FAIL cho tới khi bạn điền thân hàm trong Lesson3ProductTable.
 */
class Lesson3ProductTableTest extends BaseUiTest {

    private final Lesson3ProductTable table = new Lesson3ProductTable();

    @BeforeEach
    void openPracticePage() {
        page.navigate("https://testautomationpractice.blogspot.com/");
    }

    @Test
    void bai7_selectsEveryProductAbove10Dollars() {
        List<String> selected = table.selectProductsWithPriceAbove(page, 10.0);

        assertEquals(List.of(
                "Smartphone", "Laptop",
                "Television", "Action Camera", "Digital Camera",
                "Smart Home Hub", "Router", "Portable Charger", "Fitness Tracker",
                "E-Reader", "VR Headset", "Streaming Device", "Soundbar", "Wireless Mouse 20"), selected);
    }

    @Test
    void bai7_returnsEmptyListWhenNothingIsAboveThreshold() {
        List<String> selected = table.selectProductsWithPriceAbove(page, 1000.0);

        assertEquals(List.of(), selected);
    }

    @Test
    void bai8_findsRouterOnLaterPageAndReturnsItsPrice() {
        String price = table.findProductAndReturnPrice(page, "Router");

        assertEquals("$24.99", price);
    }

    @Test
    void bai8_findsProductOnFirstPage() {
        String price = table.findProductAndReturnPrice(page, "Laptop");

        assertEquals("$19.99", price);
    }
}
