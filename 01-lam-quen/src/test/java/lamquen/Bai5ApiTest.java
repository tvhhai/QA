package lamquen;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * BÀI 5 - Test API (không cần trình duyệt, chạy nhanh hơn UI rất nhiều).
 *
 * Mục tiêu: hiểu 3 thứ cần kiểm tra ở mỗi API:
 *   (1) status code  (200 OK, 201 Created, 404 Not Found...)   (2) nội dung trả về   (3) trường hợp lỗi
 *
 * Dùng API công khai để tập: https://jsonplaceholder.typicode.com
 * (dịch vụ bên ngoài, đôi khi chậm; không dùng cho dự án thật)
 */
class Bai5ApiTest {

    Playwright playwright;
    APIRequestContext api;

    @BeforeEach
    void taoApiClient() {
        playwright = Playwright.create();
        api = playwright.request().newContext(new APIRequest.NewContextOptions()
                .setBaseURL("https://jsonplaceholder.typicode.com"));
    }

    @AfterEach
    void dong() {
        api.dispose();
        playwright.close();
    }

    @Test
    void layMotBaiViet_status200_vaCoTieuDe() {
        APIResponse res = api.get("/posts/1");

        assertEquals(200, res.status());
        // res.text() là chuỗi JSON thô. Kiểm tra đơn giản: có chứa trường "title"
        assertTrue(res.text().contains("\"title\""));
    }

    @Test
    void layBaiVietKhongTonTai_status404() {
        // Trường hợp LỖI cũng phải test: id không tồn tại phải trả 404, không phải 200 hay 500.
        APIResponse res = api.get("/posts/999999");
        assertEquals(404, res.status());
    }

    @Test
    void taoBaiViet_status201() {
        APIResponse res = api.post("/posts", RequestOptions.create()
                .setData("{\"title\":\"hello\",\"body\":\"world\",\"userId\":1}")
                .setHeader("Content-Type", "application/json"));

        assertEquals(201, res.status());
        assertTrue(res.text().contains("hello"));
    }
}
