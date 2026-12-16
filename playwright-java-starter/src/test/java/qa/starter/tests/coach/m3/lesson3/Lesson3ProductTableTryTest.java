package qa.starter.tests.coach.m3.lesson3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import qa.starter.base.BaseUiTest;
import qa.starter.coach.m3.lesson3.Lesson3ProductTable;

/**
 * Chạy thử hàm cho vui: KHÔNG có assert, nên không bao giờ báo FAIL. Chỉ gọi hàm rồi in kết quả.
 * Chạy: mvn -q test -Dtest=Lesson3ProductTableTryTest   (-q: chỉ còn dòng in của bạn)
 */
class Lesson3ProductTableTryTest extends BaseUiTest {

    private final Lesson3ProductTable table = new Lesson3ProductTable();

    @BeforeEach
    void openPracticePage() {
        page.navigate("https://testautomationpractice.blogspot.com/");
    }

    @Test
    void tryBai7() {
        System.out.println(">>> bai7 tra ve: " + table.selectProductsWithPriceAbove(page, 10.0));
    }

    @Test
    void tryBai8() {
        System.out.println(">>> bai8 tra ve: " + table.findProductAndReturnPrice(page, "Router"));
    }
}
