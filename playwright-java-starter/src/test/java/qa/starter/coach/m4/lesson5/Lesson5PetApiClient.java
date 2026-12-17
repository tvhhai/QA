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
 * M4 Lesson 5: PetApiClient + luồng nối chuỗi + test lỗi. Đáp án (đã chạy 7/7 test local).
 * PetApiClient khớp khung Coach. chainedLifecycle, noTokenReturns401, learnerCannotDelete,
 * unknownPetReturns404, assertErrorContract là phần thân test TestNG trên Coach
 * (PetLifecycleTest, PetNegativeTest), đổi sang hàm tĩnh để chạy bằng JUnit ở local.
 * Client chỉ vận chuyển, KHÔNG assert. Test mới quyết định đúng/sai.
 */
public class Lesson5PetApiClient {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static class PetApiClient {
        private final APIRequestContext request;

        public PetApiClient(APIRequestContext request) {
            this.request = request;
        }

        private RequestOptions authOptions(String token) {
            return RequestOptions.create().setHeader("Authorization", "Bearer " + token);
        }

        public APIResponse createPet(Map<String, Object> pet, String token) {
            return request.post("pets", authOptions(token).setData(pet));
        }

        public APIResponse getPet(int id) {
            return request.get("pets/" + id);
        }

        public APIResponse patchPet(int id, Map<String, Object> fields, String token) {
            return request.patch("pets/" + id, authOptions(token).setData(fields));
        }

        public APIResponse deletePet(int id, String token) {
            return request.delete("pets/" + id, authOptions(token));
        }
    }

    public static int chainedLifecycle(PetApiClient client, String learnerToken, String adminToken) throws Exception {
        String name = "Pet-" + UUID.randomUUID();
        Integer petId = null;
        int created = -1;
        try {
            APIResponse res = client.createPet(Map.of("name", name, "status", "available", "category", "Dogs"), learnerToken);
            assertEquals(201, res.status());
            petId = MAPPER.readTree(res.text()).path("id").asInt();
            created = petId;
            assertEquals(200, client.getPet(petId).status());
            assertEquals(200, client.patchPet(petId, Map.of("status", "sold"), learnerToken).status());
            assertEquals(204, client.deletePet(petId, adminToken).status());
            assertEquals(404, client.getPet(petId).status());
            petId = null;
        } finally {
            if (petId != null) {
                client.deletePet(petId, adminToken);
            }
        }
        return created;
    }

    public static APIResponse noTokenReturns401(APIRequestContext request) throws Exception {
        APIResponse res = request.post("pets", RequestOptions.create()
                .setData(Map.of("name", "Nemo", "status", "available", "category", "Fish")));
        assertEquals(401, res.status());
        assertErrorContract(res);
        return res;
    }

    public static APIResponse learnerCannotDelete(PetApiClient client, String learnerToken) throws Exception {
        APIResponse res = client.deletePet(101, learnerToken);
        assertEquals(403, res.status());
        assertErrorContract(res);
        return res;
    }

    public static APIResponse unknownPetReturns404(PetApiClient client) throws Exception {
        APIResponse res = client.getPet(999999);
        assertEquals(404, res.status());
        assertErrorContract(res);
        return res;
    }

    public static void assertErrorContract(APIResponse res) throws Exception {
        String type = res.headers().get("content-type");
        if (type == null || !type.contains("application/json")) {
            throw new AssertionError("content-type is not JSON: " + type);
        }
        JsonNode error = MAPPER.readTree(res.text()).path("error");
        if (!error.path("code").isTextual() || error.path("code").asText().isBlank()
                || !error.path("message").isTextual() || error.path("message").asText().isBlank()) {
            throw new AssertionError("error.code and error.message must be non-blank text");
        }
    }
}
