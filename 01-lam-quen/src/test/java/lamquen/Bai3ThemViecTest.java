package lamquen;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * BÀI 3 - Thao tác trên trang: gõ, bấm, kiểm tra kết quả (luồng chính - "happy path").
 *
 * Mục tiêu: học 3 động từ cơ bản của Playwright:
 *   fill(...)   gõ chữ vào ô      click() / check()   bấm, tick      assertThat(...)   kiểm tra
 * và cách TÌM phần tử (locator) giống như người dùng nhìn thấy nó.
 *
 * Ứng dụng đang test: danh sách việc cần làm (Todo). Gõ việc -> Enter -> việc hiện ra trong danh sách.
 */
class Bai3ThemViecTest {

    Playwright playwright;
    Browser browser;
    BrowserContext context;   // "hồ sơ" trình duyệt riêng cho mỗi test; trace được ghi ở mức này
    Page page;

    @BeforeEach
    void moTrangTodo() {
        playwright = Playwright.create();
        boolean hienCuaSo = Boolean.getBoolean("headed");
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(!hienCuaSo)
                .setSlowMo(hienCuaSo ? 500 : 0));
        context = browser.newContext();
        // Bật ghi trace: ghi lại từng bước + ảnh chụp màn hình để xem lại bằng Trace Viewer (xem HUONG-DAN.md)
        context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true));
        page = context.newPage();
        page.navigate("https://demo.playwright.dev/todomvc");
    }

    @AfterEach
    void dong(TestInfo info) {
        // Lưu trace vào target/traces/<tên test>.zip (JUnit truyền TestInfo vào để biết test nào đang chạy)
        String tenTest = info.getTestMethod().get().getName();
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("target/traces/" + tenTest + ".zip")));
        browser.close();
        playwright.close();
    }

    @Test
    void themMotViec_viecXuatHienTrongDanhSach() {
        // Tìm ô nhập (locator chưa làm gì, chỉ là "địa chỉ" để tìm phần tử)
        Locator oNhap = page.getByPlaceholder("What needs to be done?");

        // Hành động giống người dùng: gõ chữ rồi nhấn Enter
        oNhap.fill("Hoc Java");
        oNhap.press("Enter");

        // Kiểm tra 1: có đúng 1 việc trong danh sách
        Locator cacViec = page.getByTestId("todo-item");
        assertThat(cacViec).hasCount(1);
        // Kiểm tra 2: nội dung việc đúng như đã gõ
        assertThat(page.getByTestId("todo-title")).hasText("Hoc Java");
        // Kiểm tra 3: bộ đếm hiện "1 item left"
        assertThat(page.getByTestId("todo-count")).containsText("1");
    }

    @Test
    void themViec_oNhapDuocXoaSachDeNhapTiep() {
        Locator oNhap = page.getByPlaceholder("What needs to be done?");
        oNhap.fill("Viec 1");
        oNhap.press("Enter");

        // Sau khi thêm, ô nhập phải trống để người dùng gõ việc kế tiếp
        assertThat(oNhap).isEmpty();
    }

    @Test
    void danhDauHoanThanh_viecDuocGachVaBoDemGiam() {
        Locator oNhap = page.getByPlaceholder("What needs to be done?");
        oNhap.fill("Viec A");
        oNhap.press("Enter");
        oNhap.fill("Viec B");
        oNhap.press("Enter");
        assertThat(page.getByTestId("todo-count")).containsText("2");

        // Tick vào ô checkbox của việc đầu tiên (first() = phần tử đầu tiên tìm thấy)
        page.getByTestId("todo-item").first().getByRole(AriaRole.CHECKBOX).check();

        // Việc đó có class "completed" (giao diện sẽ gạch ngang) và bộ đếm còn 1
        assertThat(page.getByTestId("todo-item").first()).hasClass("completed");
        assertThat(page.getByTestId("todo-count")).containsText("1");
    }
}
