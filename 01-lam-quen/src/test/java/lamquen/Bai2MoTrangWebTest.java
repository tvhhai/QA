package lamquen;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * BÀI 2 - Test web đầu tiên: mở một trang và kiểm tra tiêu đề.
 *
 * Mục tiêu: hiểu 3 đối tượng của Playwright và vòng đời "mở -> test -> đóng".
 *
 *   Playwright  = bộ máy tổng
 *   Browser     = một cửa sổ trình duyệt (Chromium)
 *   Page        = một tab. Mọi thao tác (mở trang, bấm, gõ) đều thực hiện qua Page.
 */
class Bai2MoTrangWebTest {

    // Biến "field": dùng chung cho mọi hàm trong class này.
    Playwright playwright;
    Browser browser;
    Page page;

    // @BeforeEach: JUnit chạy hàm này TRƯỚC MỖI test -> mỗi test có tab mới tinh, không ảnh hưởng nhau.
    @BeforeEach
    void moTrinhDuyet() {
        playwright = Playwright.create();
        // headless = true: chạy ngầm, không hiện cửa sổ.
        // Gõ "mvn test -Dheaded=true" để THẤY trình duyệt chạy (rất nên làm khi mới học).
        boolean hienCuaSo = Boolean.getBoolean("headed");
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(!hienCuaSo)
                .setSlowMo(hienCuaSo ? 500 : 0));   // chậm 0,5 giây mỗi bước để mắt kịp nhìn
        page = browser.newPage();
    }

    // @AfterEach: chạy SAU MỖI test, kể cả khi test lỗi -> luôn đóng trình duyệt, không bị treo máy.
    @AfterEach
    void dongTrinhDuyet() {
        browser.close();
        playwright.close();
    }

    @Test
    void trangChu_coTieuDeDung() {
        page.navigate("https://demo.playwright.dev/todomvc");

        // assertThat của Playwright tự CHỜ tới 5 giây cho tới khi điều kiện đúng.
        // Nhờ vậy bạn không phải viết "sleep" thủ công (nguyên nhân số 1 gây test chập chờn).
        assertThat(page).hasTitle("React • TodoMVC");
    }

    @Test
    void trangChu_hienOTextNhapViec() {
        page.navigate("https://demo.playwright.dev/todomvc");

        // getByPlaceholder: tìm ô nhập theo chữ gợi ý mờ bên trong ô, giống cách người dùng nhìn thấy.
        assertThat(page.getByPlaceholder("What needs to be done?")).isVisible();
    }
}
