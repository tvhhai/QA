package qa.starter.coach.m4.lesson5;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;

import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * M4 Lesson 5: lớp PetApiClient, chuỗi CRUD, test negative (gom 3 bài vào 1 file, giống M3).
 * KHUNG: điền thân hàm (chỗ // TODO), chạy test, rồi dán vào Coach (nộp code KHÔNG có comment).
 *
 * Khác biệt khi nộp lên Coach (Coach dùng TestNG, local dùng JUnit):
 *   - assertEquals: JUnit là (expected, actual), TestNG là (actual, expected). Ngược thứ tự!
 *   - Ở Coach các hàm bài 2, bài 3 là method @Test của TestNG, token lấy từ field learnerToken, adminToken.
 *   - Ở local mỗi bài là 1 hàm static nhận tham số, để test gọi vào.
 */
public class Lesson5PetApiClient {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    /**
     * Bài 1 (khởi động): PetApiClient chỉ lo việc GỬI request, KHÔNG assert gì bên trong.
     * Test quyết định mong đợi gì (đúng hoặc sai), nên cùng một client dùng được cho cả test dương và test lỗi.
     *
     *   - field private final APIRequestContext, gán qua constructor (người gọi tự dispose)
     *   - helper private authOptions(token) -> RequestOptions.create().setHeader("Authorization", "Bearer " + token)
     *   - createPet(Map pet, token) -> POST "pets"      getPet(id) -> GET "pets/" + id
     *   - patchPet(id, Map fields, token) -> PATCH      deletePet(id, token) -> DELETE
     *   - mọi hàm public trả về APIResponse
     */
    public static class PetApiClient {

        // TODO 1: đổi field thành "private final" và gán nó trong constructor
        private APIRequestContext request;

        public PetApiClient(APIRequestContext request) {
        }

        // TODO 2: private RequestOptions authOptions(String token)

        public APIResponse createPet(Map<String, Object> pet, String token) {
            // TODO 3: request.post("pets", authOptions(token).setData(pet))
            return null;
        }

        public APIResponse getPet(int id) {
            // TODO 4: request.get("pets/" + id)
            return null;
        }

        public APIResponse patchPet(int id, Map<String, Object> fields, String token) {
            // TODO 5: request.patch(...)
            return null;
        }

        public APIResponse deletePet(int id, String token) {
            // TODO 6: request.delete(...)
            return null;
        }
    }

    /**
     * Bài 2: chuỗi POST -> GET -> PATCH -> DELETE -> GET(404), dữ liệu riêng mỗi lần chạy, luôn dọn dẹp.
     *
     * Ví dụ chạy: name = "Pet-3f1c...", POST -> 201 id=106, GET -> 200, PATCH sold -> 200,
     *             DELETE (admin) -> 204, GET -> 404. Nếu hỏng giữa chừng thì finally vẫn xoá pet bằng admin.
     * Các bước:
     *   1. name = "Pet-" + UUID.randomUUID()
     *   2. createPet bằng learnerToken, assertEquals 201, đọc id bằng Jackson
     *   3. getPet -> 200; patchPet {"status":"sold"} -> 200
     *   4. deletePet bằng adminToken -> 204 (learner bị 403), rồi getPet -> 404
     *   5. finally: nếu pet còn tồn tại thì deletePet bằng adminToken
     *   6. (chỉ ở bản local) trả về id của pet đã tạo, để test kiểm tra nó đã bị xoá thật
     */
    public static int chainedLifecycle(PetApiClient client, String learnerToken, String adminToken) throws Exception {
        // TODO 1: tạo name duy nhất
        // TODO 2: Integer petId = null; try { createPet ... petId = id; ... } finally { if (petId != null) client.deletePet(petId, adminToken); }
        // TODO 3: bên trong try: getPet, patchPet, deletePet, getPet(404)
        // TODO 4: nhớ giữ lại id ra một biến khác trước khi gán petId = null, để return
        return -1;
    }

    /**
     * Bài 3: 3 test lỗi dùng chung một hàm kiểm tra "hợp đồng lỗi".
     *
     *   noTokenReturns401(request): request.post("pets", RequestOptions.create().setData(...)) KHÔNG có Authorization -> 401
     *   learnerCannotDelete(client, learnerToken): client.deletePet(101, learnerToken) -> 403
     *   unknownPetReturns404(client): client.getPet(999999) -> 404
     * Mỗi test gọi thêm assertErrorContract(response).
     * (Ở bản local, 3 hàm này trả về APIResponse để test kiểm tra lại; ở Coach chúng là void.)
     *
     * assertErrorContract(res): header content-type chứa "application/json", và body có
     *   error.code, error.message là chuỗi không rỗng. Body lỗi mẫu:
     *   {"error":{"code":"FORBIDDEN","message":"Your token is valid but has the LEARNER role..."}}
     */
    public static APIResponse noTokenReturns401(APIRequestContext request) throws Exception {
        // TODO: POST không token, assertEquals(401, status), assertErrorContract(res); return res
        return null;
    }

    public static APIResponse learnerCannotDelete(PetApiClient client, String learnerToken) throws Exception {
        // TODO: deletePet(101, learnerToken) -> 403, assertErrorContract(res); return res
        return null;
    }

    public static APIResponse unknownPetReturns404(PetApiClient client) throws Exception {
        // TODO: getPet(999999) -> 404, assertErrorContract(res); return res
        return null;
    }

    public static void assertErrorContract(APIResponse res) throws Exception {
        // TODO 1: header "content-type" (chữ thường) phải chứa "application/json"
        // TODO 2: MAPPER.readTree(res.text()).path("error"); code và message phải là chuỗi (isTextual) và không blank
        // Nếu sai: ném AssertionError (hoặc dùng assertTrue/assertEquals)
    }
}
