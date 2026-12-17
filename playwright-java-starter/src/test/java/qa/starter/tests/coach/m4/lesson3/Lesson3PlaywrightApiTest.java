package qa.starter.tests.coach.m4.lesson3;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import qa.starter.coach.m4.lesson3.Lesson3PlaywrightApi;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Chạy: mvn test -Dtest=Lesson3PlaywrightApiTest
 * Một bài: -Dtest=Lesson3PlaywrightApiTest#bai1*   (bai2*, bai3*, demo*)
 * Test gọi thật vào sandbox của lớp. Dùng session riêng "m4-l3-test" và /reset trước mỗi test,
 * nên không đụng dữ liệu session tvhhai của bạn.
 * Test sẽ FAIL cho tới khi bạn điền thân hàm trong Lesson3PlaywrightApi.
 */
class Lesson3PlaywrightApiTest {

    private static final String BASE = "http://11.11.7.37:3000/api/sandbox/api-lab";
    private static final String SESSION = "m4-l3-test";
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static Playwright playwright;
    private APIRequestContext request;

    @BeforeAll
    static void startPlaywright() {
        playwright = Playwright.create();
    }

    @AfterAll
    static void stopPlaywright() {
        playwright.close();
    }

    @BeforeEach
    void freshContextAndData() {
        request = playwright.request().newContext(new APIRequest.NewContextOptions()
                .setBaseURL(BASE + "/")
                .setExtraHTTPHeaders(Map.of("X-Lab-Session", SESSION)));
        APIResponse reset = request.post("reset");
        assertEquals(200, reset.status(), "reset sandbox phải trả 200");
    }

    @org.junit.jupiter.api.AfterEach
    void closeContext() {
        request.dispose();
    }

    private String login(String username, String password) throws Exception {
        APIResponse res = request.post("auth/token",
                RequestOptions.create().setData(Map.of("username", username, "password", password)));
        assertEquals(200, res.status());
        return MAPPER.readTree(res.text()).path("accessToken").asText();
    }

    // ===== Bài 1 =====
    @Test
    void bai1_countsOnlyAvailableDogs() throws Exception {
        assertEquals(1, Lesson3PlaywrightApi.PetSearchApi.countAvailableDogs(BASE, SESSION));
    }

    @Test
    void bai1_countsZeroInAnEmptyResult() throws Exception {
        String token = login("admin", "admin-password");
        assertEquals(204, request.delete("pets/101",
                RequestOptions.create().setHeader("Authorization", "Bearer " + token)).status());
        assertEquals(0, Lesson3PlaywrightApi.PetSearchApi.countAvailableDogs(BASE, SESSION));
    }

    // ===== Bài 2 =====
    @Test
    void bai2_createsPetAndReturnsItsId() throws Exception {
        String token = login("learner", "lab-password");
        int id = Lesson3PlaywrightApi.PetCreator.createPet(request, token, "Nemo-1");
        assertTrue(id > 101, "id mới phải lớn hơn các id seed, nhận được " + id);

        APIResponse get = request.get("pets/" + id);
        assertEquals(200, get.status());
        assertEquals("Nemo-1", MAPPER.readTree(get.text()).path("name").asText());
    }

    @Test
    void bai2_throwsAssertionErrorWithBadToken() {
        assertThrows(AssertionError.class, () -> Lesson3PlaywrightApi.PetCreator.createPet(request, "token-sai", "Nemo-2"));
    }

    // ===== Bài 3 =====
    @Test
    void bai3_marksPetSoldAndReturnsName() throws Exception {
        String name = Lesson3PlaywrightApi.PetStatusUpdater.markSold(BASE, SESSION, "learner", "lab-password", 101);
        assertEquals("Buddy", name);

        APIResponse get = request.get("pets/101");
        assertEquals("sold", MAPPER.readTree(get.text()).path("status").asText());
    }

    @Test
    void bai3_throwsAssertionErrorWithWrongPassword() {
        assertThrows(AssertionError.class,
                () -> Lesson3PlaywrightApi.PetStatusUpdater.markSold(BASE, SESSION, "learner", "sai-mat-khau", 101));
    }

    // ===== Demo: kiểm chứng các điều Q&A nói (không phải bài tập) =====
    @Test
    void demo_notFoundDoesNotThrow() {
        APIResponse res = request.get("pets/99999");
        System.out.println("[demo] GET pets/99999 -> status=" + res.status() + ", ok=" + res.ok());
        assertEquals(404, res.status());
        assertEquals(false, res.ok());
    }

    @Test
    void demo_okIsRangeCheck() {
        APIResponse res = request.get("pets");
        System.out.println("[demo] GET pets -> status=" + res.status() + ", ok=" + res.ok());
        assertTrue(res.ok());
    }

    @Test
    void demo_leadingSlashLosesBasePath() {
        APIResponse res = request.get("/pets");
        System.out.println("[demo] GET /pets -> url=" + res.url() + ", status=" + res.status());
        assertTrue(res.status() != 200 || !res.url().contains("/api/sandbox/api-lab/"),
                "'/pets' không được rơi vào đúng đường dẫn sandbox");
    }

    @Test
    void demo_baseUrlWithoutTrailingSlashDropsLastSegment() {
        APIRequestContext noSlash = playwright.request().newContext(new APIRequest.NewContextOptions()
                .setBaseURL(BASE).setExtraHTTPHeaders(Map.of("X-Lab-Session", SESSION)));
        try {
            APIResponse res = noSlash.get("pets");
            System.out.println("[demo] baseURL khong co '/' cuoi + get(\"pets\") -> url=" + res.url() + ", status=" + res.status());
            assertEquals("http://11.11.7.37:3000/api/sandbox/pets", res.url().split("\\?")[0]);
        } finally {
            noSlash.dispose();
        }
    }
}
