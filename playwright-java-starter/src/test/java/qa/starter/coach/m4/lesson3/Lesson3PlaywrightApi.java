package qa.starter.coach.m4.lesson3;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;

import java.util.Map;

/**
 * M4 Lesson 3: Playwright Java APIRequestContext. Gom 3 bài vào 1 file, mỗi bài là 1 class con
 * có TÊN và CHỮ KÝ HÀM giống hệt khung Coach (PetSearchApi, PetCreator, PetStatusUpdater).
 * Khi nộp Coach: copy class con của bài đó, bỏ comment, dán thay toàn bộ ô code.
 *
 * Quy tắc chung:
 * - baseURL kết thúc bằng "/", đường dẫn gọi KHÔNG có "/" đầu: request.get("pets"), không phải "/pets".
 *   Hàm nhận baseUrl không có "/" cuối nên tự nối: setBaseURL(baseUrl + "/").
 * - Header X-Lab-Session gắn 1 lần ở setExtraHTTPHeaders.
 * - dispose() context trong finally.
 * - Lỗi HTTP (404, 500...) không ném exception, phải tự kiểm tra status().
 */
public class Lesson3PlaywrightApi {

    /** Bài 1 (khởi động): đếm số chó đang available. Ví dụ với dữ liệu seed: trả 1 (chỉ có Buddy). */
    public static class PetSearchApi {
        public static int countAvailableDogs(String baseUrl, String session) throws Exception {
            try (Playwright playwright = Playwright.create()) {
                APIRequestContext request = playwright.request().newContext(new APIRequest.NewContextOptions()
                        .setBaseURL(baseUrl + "/")
                        .setExtraHTTPHeaders(Map.of("X-Lab-Session", session)));
                try {
                    APIResponse response = request.get("pets", RequestOptions.create()
                            .setQueryParam("status", "available")
                            .setQueryParam("category", "Dogs"));
                    if (response.status() != 200) {
                        throw new AssertionError("Expected status 200, but got " + response.status());
                    }
                    return new ObjectMapper().readTree(response.text()).path("pagination").path("total").asInt();
                } finally {
                    request.dispose();
                }
            }
        }
    }

    /** Bài 2: tạo pet, trả về id mới (ví dụ 106). Context do người gọi tạo và dispose nên KHÔNG dispose ở đây. */
    public static class PetCreator {
        public static int createPet(APIRequestContext request, String token, String name) throws Exception {
            Map<String, Object> pet = Map.of("name", name, "status", "available", "category", "Dogs");
            APIResponse response = request.post("pets", RequestOptions.create()
                    .setHeader("Authorization", "Bearer " + token)
                    .setData(pet));
            if (response.status() != 201) {
                throw new AssertionError("Expected status 201, but got " + response.status());
            }
            if (!response.headers().containsKey("location")) {
                throw new AssertionError("Missing 'location' header in response");
            }
            JsonNode id = new ObjectMapper().readTree(response.text()).get("id");
            if (id == null) {
                throw new AssertionError("Response body does not contain 'id'");
            }
            return id.asInt();
        }
    }

    /** Bài 3: đăng nhập, PATCH status=sold, trả về tên pet. Ví dụ: markSold(base, "alice", "learner", "lab-password", 101) -> "Buddy". */
    public static class PetStatusUpdater {
        public static String markSold(String baseUrl, String session, String username, String password, int petId)
                throws Exception {
            ObjectMapper mapper = new ObjectMapper();
            try (Playwright playwright = Playwright.create()) {
                APIRequestContext request = playwright.request().newContext(new APIRequest.NewContextOptions()
                        .setBaseURL(baseUrl + "/")
                        .setExtraHTTPHeaders(Map.of("X-Lab-Session", session)));
                try {
                    APIResponse login = request.post("auth/token",
                            RequestOptions.create().setData(Map.of("username", username, "password", password)));
                    expectStatus(login, 200);
                    String token = mapper.readTree(login.text()).path("accessToken").asText();

                    APIResponse patch = request.patch("pets/" + petId, RequestOptions.create()
                            .setHeader("Authorization", "Bearer " + token)
                            .setData(Map.of("status", "sold")));
                    expectStatus(patch, 200);

                    JsonNode pet = mapper.readTree(patch.text());
                    if (!"sold".equals(pet.path("status").asText())) {
                        throw new AssertionError("Expected status 'sold', but got '" + pet.path("status").asText() + "'");
                    }
                    return pet.path("name").asText();
                } finally {
                    request.dispose();
                }
            }
        }

        private static void expectStatus(APIResponse response, int expected) {
            if (response.status() != expected) {
                throw new AssertionError("Expected status " + expected + ", but got " + response.status());
            }
        }
    }
}
