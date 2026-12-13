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
 * BÀI 4 - Các case test bao quát: nghĩ xem NGƯỜI DÙNG (và kẻ xấu) có thể làm gì "ngoài kịch bản".
 *
 * Đây là bài quan trọng nhất để chuyển từ tư duy dev ("làm cho chạy") sang QA ("làm cho hỏng").
 * Mỗi test gắn với 1 nhóm trong file test-checklist.md (xem phần "Nhóm" ghi ở từng test).
 *
 * Nhóm đang phủ:  dữ liệu rỗng · khoảng trắng · quá dài · ký tự đặc biệt · bảo mật (XSS)
 *                 sửa · xóa · lọc · tải lại trang (lưu dữ liệu) · thứ tự · trùng lặp
 */
class Bai4CacCaseBaoQuatTest {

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

    // ----- Hàm tiện ích nhỏ để khỏi viết lặp: thêm một việc vào danh sách -----
    private void them(String noiDung) {
        Locator oNhap = page.getByPlaceholder("What needs to be done?");
        oNhap.fill(noiDung);
        oNhap.press("Enter");
    }

    private Locator cacViec() {
        return page.getByTestId("todo-item");
    }

    // ===== 1. DỮ LIỆU RỖNG / KHOẢNG TRẮNG  (Nhóm: input rỗng, whitespace) =====

    @Test
    void nhapRong_khongThemViec() {
        them("");
        assertThat(cacViec()).hasCount(0);
    }

    @Test
    void chiNhapKhoangTrang_khongThemViec() {
        them("     ");
        assertThat(cacViec()).hasCount(0);
    }

    @Test
    void khoangTrangDauCuoi_biCatBo() {
        them("   Viec co khoang trang   ");
        // Ứng dụng nên lưu "Viec co khoang trang" (đã cắt khoảng trắng 2 đầu)
        assertThat(page.getByTestId("todo-title")).hasText("Viec co khoang trang");
    }

    // ===== 2. ĐỘ DÀI  (Nhóm: giá trị biên, input quá dài) =====

    @Test
    void motKyTu_themDuoc() {
        them("a");
        assertThat(cacViec()).hasCount(1);
    }

    @Test
    void chuoiRatDai_khongLamVoGiaoDien() {
        String dai = "x".repeat(500);
        them(dai);
        assertThat(cacViec()).hasCount(1);
        assertThat(page.getByTestId("todo-title")).hasText(dai);
    }

    // ===== 3. KÝ TỰ ĐẶC BIỆT / UNICODE  (Nhóm: ký tự đặc biệt, tiếng Việt, emoji) =====

    @Test
    void tiengVietCoDau_hienDung() {
        them("Học Java buổi sáng");
        assertThat(page.getByTestId("todo-title")).hasText("Học Java buổi sáng");
    }

    @Test
    void emoji_hienDung() {
        them("Xong việc 🎉");
        assertThat(page.getByTestId("todo-title")).hasText("Xong việc 🎉");
    }

    @Test
    void kyTuDacBiet_hienNguyenVan() {
        them("a & b < c > d \"quote\" 'single' 100%");
        assertThat(page.getByTestId("todo-title")).hasText("a & b < c > d \"quote\" 'single' 100%");
    }

    // ===== 4. BẢO MẬT cơ bản - XSS  (Nhóm: bảo mật input) =====
    // Nếu app "tin" dữ liệu người dùng và chèn thẳng vào HTML, đoạn <script> sẽ chạy -> lỗ hổng nghiêm trọng.

    @Test
    void maHtmlTrongInput_khongDuocThucThi() {
        // Nếu có hộp thoại alert hiện ra nghĩa là script đã chạy -> BUG bảo mật.
        boolean[] coAlert = {false};
        page.onDialog(dialog -> {
            coAlert[0] = true;
            dialog.dismiss();
        });

        them("<img src=x onerror=alert(1)>");

        // Phải hiển thị như CHỮ THƯỜNG, không phải ảnh
        assertThat(page.getByTestId("todo-title")).hasText("<img src=x onerror=alert(1)>");
        page.waitForTimeout(500); // chờ một chút cho chắc script (nếu có) kịp chạy
        org.junit.jupiter.api.Assertions.assertFalse(coAlert[0], "Có alert => app bị XSS!");
    }

    // ===== 5. TRÙNG LẶP & THỨ TỰ  (Nhóm: trùng dữ liệu, thứ tự) =====

    @Test
    void themHaiViecGiongNhau_vanChoPhep_vaGiuThuTu() {
        them("Trung");
        them("Trung");
        assertThat(cacViec()).hasCount(2);
    }

    @Test
    void viecMoiNamCuoiDanhSach() {
        them("Dau tien");
        them("Thu hai");
        them("Thu ba");
        // hasText nhận danh sách: kiểm tra đúng thứ tự từng phần tử
        assertThat(page.getByTestId("todo-title")).hasText(new String[] {"Dau tien", "Thu hai", "Thu ba"});
    }

    // ===== 6. SỬA / XÓA  (Nhóm: CRUD) =====

    @Test
    void xoaViec_viecBienMat_vaBoDemCapNhat() {
        them("Se bi xoa");
        them("Giu lai");

        Locator viec = cacViec().filter(new Locator.FilterOptions().setHasText("Se bi xoa"));
        viec.hover(); // nút xóa chỉ hiện khi rê chuột vào dòng
        viec.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Delete")).click();

        assertThat(page.getByTestId("todo-title")).hasText(new String[] {"Giu lai"});
        assertThat(page.getByTestId("todo-count")).containsText("1");
    }

    @Test
    void suaViec_nhanEnter_luuNoiDungMoi() {
        them("Noi dung cu");
        page.getByTestId("todo-title").dblclick();               // bấm đúp để sửa
        Locator oSua = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Edit"));
        oSua.fill("Noi dung moi");
        oSua.press("Enter");

        assertThat(page.getByTestId("todo-title")).hasText("Noi dung moi");
    }

    @Test
    void suaThanhRong_viecBiXoa() {
        them("Se thanh rong");
        page.getByTestId("todo-title").dblclick();
        Locator oSua = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Edit"));
        oSua.fill("");
        oSua.press("Enter");

        assertThat(cacViec()).hasCount(0);
    }

    // ===== 7. BỘ LỌC  (Nhóm: lọc/tìm kiếm) =====

    @Test
    void boLoc_ActiveVaCompleted_hienDungViec() {
        them("Chua xong");
        them("Da xong");
        cacViec().filter(new Locator.FilterOptions().setHasText("Da xong"))
                .getByRole(AriaRole.CHECKBOX).check();

        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Active")).click();
        assertThat(page.getByTestId("todo-title")).hasText(new String[] {"Chua xong"});

        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Completed")).click();
        assertThat(page.getByTestId("todo-title")).hasText(new String[] {"Da xong"});

        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("All")).click();
        assertThat(cacViec()).hasCount(2);
    }

    // ===== 8. LƯU TRỮ DỮ LIỆU  (Nhóm: tải lại trang, trạng thái) =====

    @Test
    void taiLaiTrang_duLieuVanCon() {
        them("Con mai");
        page.reload();
        assertThat(page.getByTestId("todo-title")).hasText("Con mai");
    }
}
