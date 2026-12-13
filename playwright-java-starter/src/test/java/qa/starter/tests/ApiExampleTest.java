package qa.starter.tests;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Ví dụ API test (không cần mở trình duyệt) với Playwright APIRequestContext.
 * Dùng API công khai https://jsonplaceholder.typicode.com (chỉ để minh họa; dịch vụ ngoài có thể chậm hoặc lỗi).
 *
 * Kim tự tháp test: API test chạy nhanh và ổn định hơn UI test, nên dùng nó để kiểm tra logic,
 * và dùng nó để dựng dữ liệu cho UI test thay vì bấm qua giao diện.
 */
class ApiExampleTest {

    private static Playwright playwright;
    private static APIRequestContext api;

    @BeforeAll
    static void setUp() {
        playwright = Playwright.create();
        api = playwright.request().newContext(new APIRequest.NewContextOptions()
                .setBaseURL("https://jsonplaceholder.typicode.com"));
    }

    @AfterAll
    static void tearDown() {
        if (api != null) api.dispose();
        if (playwright != null) playwright.close();
    }

    @Test
    @Tag("smoke")
    @DisplayName("GET /posts/1 trả 200 và đúng cấu trúc")
    void getExistingPost() {
        APIResponse res = api.get("/posts/1");

        assertEquals(200, res.status());
        JsonObject body = JsonParser.parseString(res.text()).getAsJsonObject();
        assertEquals(1, body.get("id").getAsInt());
        assertTrue(body.has("title") && body.has("body") && body.has("userId"), "Thiếu trường bắt buộc");
    }

    @Test
    @DisplayName("[Checklist 10] GET tài nguyên không tồn tại trả 404")
    void getMissingPost() {
        APIResponse res = api.get("/posts/999999");

        assertEquals(404, res.status());
    }

    @Test
    @DisplayName("POST /posts tạo mới và trả 201 kèm id")
    void createPost() {
        JsonObject payload = new JsonObject();
        payload.addProperty("title", "Tiêu đề tiếng Việt");
        payload.addProperty("body", "Nội dung");
        payload.addProperty("userId", 1);

        APIResponse res = api.post("/posts", RequestOptions.create().setData(payload.toString())
                .setHeader("Content-Type", "application/json"));

        assertEquals(201, res.status());
        JsonObject body = JsonParser.parseString(res.text()).getAsJsonObject();
        assertTrue(body.has("id"), "Phản hồi phải có id của bản ghi mới");
        assertEquals("Tiêu đề tiếng Việt", body.get("title").getAsString());
    }
}
