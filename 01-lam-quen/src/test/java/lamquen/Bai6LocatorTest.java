package lamquen;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * BÀI 6 - Locator cho người mới: 10 cách TÌM phần tử trên trang.
 *
 * Locator = "địa chỉ" để tìm phần tử. Tạo locator KHÔNG làm gì cả; chỉ khi bạn gọi
 * click()/fill()/assertThat(...) thì Playwright mới đi tìm và tự chờ phần tử xuất hiện.
 *
 * Thứ tự ưu tiên khi chọn cách tìm (từ tốt nhất đến kém nhất):
 *   getByRole  >  getByLabel / getByPlaceholder / getByText  >  getByTestId  >  CSS (locator("..."))
 *
 * Mỗi test dưới đây là MỘT ví dụ, dòng chú thích nói "tìm bằng cách nào" và "khi nào dùng".
 */
class Bai6LocatorTest {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeEach
    void mo() {
        playwright = Playwright.create();
        boolean hienCuaSo = Boolean.getBoolean("headed");
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(!hienCuaSo).setSlowMo(hienCuaSo ? 500 : 0));
        page = browser.newPage();
        page.navigate("https://demo.playwright.dev/todomvc");
        // Chuẩn bị sẵn 3 việc để có cái mà tìm
        Locator oNhap = page.getByPlaceholder("What needs to be done?");
        for (String viec : new String[] {"Mua sua", "Hoc Java", "Di cho"}) {
            oNhap.fill(viec);
            oNhap.press("Enter");
        }
    }

    @AfterEach
    void dong() {
        browser.close();
        playwright.close();
    }

    @Test
    void v01_theoPlaceholder() {
        // getByPlaceholder: tìm ô nhập theo chữ gợi ý mờ. Dùng cho ô nhập chưa có nhãn.
        assertThat(page.getByPlaceholder("What needs to be done?")).isVisible();
    }

    @Test
    void v02_theoVaiTro_checkbox() {
        // getByRole: tìm theo VAI TRÒ (nút, ô tick, liên kết, ô nhập...). Cách TỐT NHẤT, ưu tiên số 1.
        // Trang có 3 việc nên có 3 checkbox cho từng việc (+1 cái "đánh dấu tất cả"), ta chỉ đếm >= 3 cho chắc.
        Locator cacTick = page.getByRole(AriaRole.CHECKBOX);
        org.junit.jupiter.api.Assertions.assertTrue(cacTick.count() >= 3);
    }

    @Test
    void v03_theoVaiTroVaTen_lienKet() {
        // Thêm .setName("...") để chọn đúng một phần tử trong nhiều phần tử cùng vai trò.
        // Ở đây: liên kết có tên "Active" trong nhóm bộ lọc.
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Active")).click();
        assertThat(page).hasURL(Pattern.compile(".*#/active"));
    }

    @Test
    void v04_theoText() {
        // getByText: tìm theo chữ hiển thị. Hợp với thông báo, tiêu đề, nội dung tĩnh.
        assertThat(page.getByText("Hoc Java")).isVisible();
    }

    @Test
    void v05_theoTestId() {
        // getByTestId: tìm theo thuộc tính data-testid do dev đặt riêng cho test. BỀN NHẤT vì không đổi
        // khi giao diện hay chữ đổi. Nếu dự án thật thiếu, hãy nhờ dev thêm.
        assertThat(page.getByTestId("todo-item")).hasCount(3);
    }

    @Test
    void v06_nhieuPhanTu_first_last_nth() {
        // Locator có thể ứng với NHIỀU phần tử. first(), last(), nth(i) chọn một (nth đếm từ 0).
        Locator cacViec = page.getByTestId("todo-title");
        assertThat(cacViec.first()).hasText("Mua sua");
        assertThat(cacViec.nth(1)).hasText("Hoc Java");
        assertThat(cacViec.last()).hasText("Di cho");
    }

    @Test
    void v07_loc_filter() {
        // filter: thu hẹp danh sách. "Trong các việc, lấy cái có chữ 'Java'".
        Locator viecJava = page.getByTestId("todo-item")
                .filter(new Locator.FilterOptions().setHasText("Java"));
        assertThat(viecJava).hasCount(1);
    }

    @Test
    void v08_timTrongMotPhanTuCha() {
        // Locator nối tiếp: tìm "ô tick" CHỈ trong dòng "Di cho" (không nhầm sang dòng khác).
        Locator dong = page.getByTestId("todo-item").filter(new Locator.FilterOptions().setHasText("Di cho"));
        dong.getByRole(AriaRole.CHECKBOX).check();
        assertThat(dong).hasClass("completed");
    }

    @Test
    void v09_theoCss_chiKhiBiDi() {
        // locator("css"): selector CSS. Cách CUỐI CÙNG khi không có cách nào ở trên; dễ hỏng khi giao diện đổi.
        // Nên giữ CSS ngắn và có ý nghĩa (class riêng), tránh chuỗi dài như "div > ul > li:nth-child(3)".
        assertThat(page.locator(".new-todo")).isVisible();
    }

    @Test
    void v10_kiemTraKhongTonTai_vaDemSoLuong() {
        // Locator cũng dùng để kiểm tra "KHÔNG có": hasCount(0) hoặc not().isVisible().
        assertThat(page.getByText("Viec khong ton tai")).hasCount(0);
        // count() trả về số phần tử hiện có (là số nguyên, KHÔNG tự chờ như assertThat).
        org.junit.jupiter.api.Assertions.assertEquals(3, page.getByTestId("todo-item").count());
    }
}
