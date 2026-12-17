package qa.starter.tests.coach.m4.lesson2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;
import qa.starter.coach.m4.lesson2.AuthStatusHelper;
import qa.starter.coach.m4.lesson2.PostPetMatrix;
import qa.starter.coach.m4.lesson2.PostPetMatrix.ApiTestCase;

/** Test cho bài 2 và 3 của M4 L2 (bài 1 là script Postman, không test tự động). */
class Lesson2ManualApiTest {

    private static int statusOf(List<ApiTestCase> rows, String category, String keyword) {
        return rows.stream()
                .filter(r -> r.category().equals(category) && r.description().toLowerCase().contains(keyword))
                .findFirst()
                .orElseThrow(() -> new AssertionError("thiếu dòng " + category + " có chữ '" + keyword + "'"))
                .expectedStatus();
    }

    @Test
    void bai2_positiveRowExpects201() {
        assertEquals(201, PostPetMatrix.buildPostPetMatrix().stream()
                .filter(r -> r.category().equals("POSITIVE")).findFirst().orElseThrow().expectedStatus());
    }

    @Test
    void bai2_validationRows() {
        List<ApiTestCase> rows = PostPetMatrix.buildPostPetMatrix();
        assertEquals(400, statusOf(rows, "VALIDATION", "malformed"));
        assertEquals(422, statusOf(rows, "VALIDATION", "name"));
        assertEquals(422, statusOf(rows, "VALIDATION", "status"));
    }

    @Test
    void bai2_formatAuthConflictRows() {
        List<ApiTestCase> rows = PostPetMatrix.buildPostPetMatrix();
        assertEquals(415, rows.stream().filter(r -> r.category().equals("FORMAT")).findFirst().orElseThrow().expectedStatus());
        assertEquals(401, rows.stream().filter(r -> r.category().equals("AUTH")).findFirst().orElseThrow().expectedStatus());
        assertEquals(409, rows.stream().filter(r -> r.category().equals("CONFLICT")).findFirst().orElseThrow().expectedStatus());
        assertEquals(rows.size(), rows.stream().map(ApiTestCase::id).distinct().count(), "id phải khác nhau");
    }

    @Test
    void bai3_bearerBuildsHeaderAndRejectsBlank() {
        assertEquals("Bearer sandbox-learner-default", AuthStatusHelper.bearer("sandbox-learner-default"));
        assertThrows(IllegalArgumentException.class, () -> AuthStatusHelper.bearer(" "));
        assertThrows(IllegalArgumentException.class, () -> AuthStatusHelper.bearer(null));
    }

    @Test
    void bai3_masksBearerToken() {
        assertEquals("Bearer ***", AuthStatusHelper.maskAuthorization("Bearer sandbox-admin-default"));
        assertEquals("Basic abc", AuthStatusHelper.maskAuthorization("Basic abc"));
    }

    @Test
    void bai3_assertStatusReportsExpectedActualAndBody() {
        AssertionError e = assertThrows(AssertionError.class,
                () -> AuthStatusHelper.assertStatus(403, 204, "{\"error\":\"FORBIDDEN\"}"));
        assertTrue(e.getMessage().contains("204") && e.getMessage().contains("403")
                && e.getMessage().contains("FORBIDDEN"), e.getMessage());
        AuthStatusHelper.assertStatus(200, 200, "ok");
    }
}
