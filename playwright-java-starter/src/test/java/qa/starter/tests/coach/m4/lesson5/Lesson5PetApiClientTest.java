package qa.starter.tests.coach.m4.lesson5;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import qa.starter.coach.m4.lesson5.Lesson5PetApiClient;
import qa.starter.coach.m4.lesson5.Lesson5PetApiClient.PetApiClient;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Chạy: mvn test -Dtest=Lesson5PetApiClientTest
 * Một bài: -Dtest=Lesson5PetApiClientTest#bai1*   (bai2*, bai3*)
 * Test gọi thật vào sandbox với session riêng "m4-l5-test" và /reset trước mỗi test.
 * Test sẽ FAIL cho tới khi bạn điền thân hàm trong Lesson5PetApiClient.
 */
class Lesson5PetApiClientTest {

    private static final String BASE = "http://11.11.7.37:3000/api/sandbox/api-lab";
    private static final String SESSION = "m4-l5-test";
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static Playwright playwright;
    private APIRequestContext request;
    private String learnerToken;
    private String adminToken;

    @BeforeAll
    static void startPlaywright() {
        playwright = Playwright.create();
    }

    @AfterAll
    static void stopPlaywright() {
        playwright.close();
    }

    @BeforeEach
    void freshContextAndTokens() throws Exception {
        request = playwright.request().newContext(new APIRequest.NewContextOptions()
                .setBaseURL(BASE + "/")
                .setExtraHTTPHeaders(Map.of("X-Lab-Session", SESSION)));
        assertEquals(200, request.post("reset").status());
        learnerToken = login("learner", "lab-password");
        adminToken = login("admin", "admin-password");
    }

    @AfterEach
    void closeContext() {
        request.dispose();
    }

    private String login(String username, String password) throws Exception {
        APIResponse res = request.post("auth/token",
                RequestOptions.create().setData(Map.of("username", username, "password", password)));
        return MAPPER.readTree(res.text()).path("accessToken").asText();
    }

    private int totalPets() throws Exception {
        return MAPPER.readTree(request.get("pets?limit=50").text()).path("pagination").path("total").asInt();
    }

    // ===== Bài 1 =====
    @Test
    void bai1_clientReturnsRawResponsesWithoutAsserting() {
        PetApiClient client = new PetApiClient(request);
        Map<String, Object> pet = Map.of("name", "Nemo", "status", "available", "category", "Fish");

        APIResponse created = client.createPet(pet, learnerToken);
        assertNotNull(created, "createPet phải trả APIResponse");
        assertEquals(201, created.status());

        assertEquals(401, client.createPet(pet, "token-sai").status(), "client không được tự assert, test lỗi phải dùng lại được");
        assertEquals(403, client.deletePet(101, learnerToken).status());
        assertEquals(200, client.getPet(101).status());
        assertEquals(404, client.getPet(999999).status());
        assertEquals(200, client.patchPet(101, Map.of("status", "pending"), learnerToken).status());
    }

    // ===== Bài 2 =====
    @Test
    void bai2_fullLifecycleLeavesNoGarbage() throws Exception {
        int before = totalPets();
        int id = Lesson5PetApiClient.chainedLifecycle(new PetApiClient(request), learnerToken, adminToken);
        assertTrue(id > 101, "phải trả id của pet vừa tạo, nhận được " + id);
        assertEquals(404, request.get("pets/" + id).status(), "pet phải bị xoá thật");
        assertEquals(before, totalPets(), "không được để lại dữ liệu rác");
    }

    @Test
    void bai2_failsAtTheFirstStepWithBadLearnerToken() throws Exception {
        int before = totalPets();
        assertThrows(AssertionError.class,
                () -> Lesson5PetApiClient.chainedLifecycle(new PetApiClient(request), "token-sai", adminToken));
        assertEquals(before, totalPets());
    }

    // ===== Bài 3 =====
    @Test
    void bai3_noTokenReturns401() throws Exception {
        APIResponse res = Lesson5PetApiClient.noTokenReturns401(request);
        assertNotNull(res, "hàm phải trả về response");
        assertEquals(401, res.status());
    }

    @Test
    void bai3_learnerCannotDelete() throws Exception {
        APIResponse res = Lesson5PetApiClient.learnerCannotDelete(new PetApiClient(request), learnerToken);
        assertNotNull(res, "hàm phải trả về response");
        assertEquals(403, res.status());
    }

    @Test
    void bai3_unknownPetReturns404() throws Exception {
        APIResponse res = Lesson5PetApiClient.unknownPetReturns404(new PetApiClient(request));
        assertNotNull(res, "hàm phải trả về response");
        assertEquals(404, res.status());
    }

    @Test
    void bai3_errorContractRejectsASuccessResponse() {
        APIResponse ok = request.get("pets/101");
        assertThrows(AssertionError.class, () -> Lesson5PetApiClient.assertErrorContract(ok));
    }
}
