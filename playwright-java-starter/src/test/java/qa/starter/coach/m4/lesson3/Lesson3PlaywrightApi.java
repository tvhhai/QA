package qa.starter.coach.m4.lesson3;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;

import java.util.HashMap;
import java.util.Map;

/**
 * M4 Lesson 3: Playwright Java APIRequestContext (gom 3 bài vào 1 class, giống M3).
 * KHUNG: điền thân hàm (chỗ // TODO), chạy test, rồi dán vào Coach (nộp code KHÔNG có comment).
 *
 * Quy tắc chung của cả 3 bài:
 *   - baseURL phải kết thúc bằng "/", đường dẫn gọi KHÔNG có "/" đầu: request.get("pets"), không phải "/pets".
 *     Lý do: "/pets" tính từ gốc host (mất đoạn /api/sandbox/api-lab), "pets" mới nối vào sau baseURL.
 *   - Header X-Lab-Session gắn 1 lần ở setExtraHTTPHeaders, không lặp ở từng request.
 *   - dispose() context trong finally.
 *   - Lỗi HTTP (404, 500...) KHÔNG ném exception, phải tự kiểm tra status().
 */
public class Lesson3PlaywrightApi {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    /**
     * Bài 1 (khởi động): đếm số chó đang available.
     *
     * Ví dụ với dữ liệu seed: baseUrl = ".../api-lab", session = "alice" -> 1 (chỉ có Buddy).
     * Các bước: tạo context -> GET "pets" với setQueryParam("status","available") và ("category","Dogs")
     *           -> status() phải là 200, nếu không ném AssertionError -> đọc pagination.total -> dispose.
     * Cấm tự nối "?status=..." bằng tay.
     */
    public static int countAvailableDogs(Playwright playwright, String baseUrl, String session) throws Exception {
        // TODO 1: playwright.request().newContext(new APIRequest.NewContextOptions().setBaseURL(...).setExtraHTTPHeaders(...))
        // TODO 2: request.get("pets", RequestOptions.create().setQueryParam(...).setQueryParam(...))
        // TODO 3: status() khác 200 thì throw new AssertionError(...); rồi MAPPER.readTree(res.text()).path("pagination").path("total").asInt()
        // TODO 4: try { ... } finally { request.dispose(); }
        return -1;
    }

    /**
     * Bài 2: tạo pet, trả về id mới. Context do người gọi tạo và dispose, nên ở đây KHÔNG dispose.
     *
     * Ví dụ: createPet(request, "sandbox-learner-tvhhai", "Nemo-1") -> 106 (id mới, tăng dần).
     * Các bước: Map<String,Object> pet (name, status="available", category="Dogs")
     *           -> request.post("pets", RequestOptions.create().setHeader("Authorization","Bearer "+token).setData(pet))
     *           -> status() phải ĐÚNG 201 và có header "location" (tên header trong headers() là chữ thường)
     *           -> đọc id từ body.
     */
    public static int createPet(APIRequestContext request, String token, String name) throws Exception {
        // TODO 1: dựng Map pet
        // TODO 2: gọi request.post("pets", ...setHeader(...).setData(pet))
        // TODO 3: kiểm tra status() == 201 và res.headers().containsKey("location"), sai thì ném AssertionError
        // TODO 4: MAPPER.readTree(res.text()).path("id").asInt()
        return -1;
    }

    /**
     * Bài 3: đăng nhập, PATCH status=sold, trả về tên pet.
     *
     * Ví dụ: markSold(playwright, base, "alice", "learner", "lab-password", 101) -> "Buddy".
     * Các bước: tạo context -> POST "auth/token" với Map.of("username",..,"password",..) -> 200, đọc accessToken
     *           -> PATCH "pets/" + petId, Bearer token, setData(Map.of("status","sold")) -> 200
     *           -> body.status phải là "sold", nếu không ném AssertionError -> trả body.name -> dispose trong finally.
     */
    public static String markSold(Playwright playwright, String baseUrl, String session,
                                  String username, String password, int petId) throws Exception {
        // TODO 1: tạo context như bài 1
        // TODO 2: POST "auth/token", kiểm tra 200, lấy accessToken
        // TODO 3: PATCH "pets/" + petId với header Authorization và body {"status":"sold"}, kiểm tra 200
        // TODO 4: kiểm tra status trong body == "sold", trả về name; finally dispose
        return null;
    }
}
