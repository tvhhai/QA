package qa.starter.coach.m4.lesson2;

/**
 * M4 Lesson 2, bài 3: hàm phụ cho header Authorization và so sánh status.
 * KHUNG: điền thân hàm, chạy test, rồi dán vào Coach (nộp code KHÔNG có comment).
 *
 * Ví dụ:
 *   bearer("sandbox-learner-default") -> "Bearer sandbox-learner-default"
 *   bearer(" ") hoặc bearer(null)     -> ném IllegalArgumentException
 *   maskAuthorization("Bearer sandbox-admin-default") -> "Bearer ***"
 *   maskAuthorization("Basic abc")                    -> "Basic abc" (giữ nguyên)
 *   assertStatus(403, 204, "{\"error\":...}") -> ném AssertionError, message chứa 204, 403 và body
 *   assertStatus(200, 200, "...")             -> không làm gì
 */
public class AuthStatusHelper {

    public static String bearer(String token) {
        if (token == null || token.trim().isEmpty()) {
            throw new IllegalArgumentException("Token cannot be null or empty");
        }
        return "Bearer " + token;
    }

    public static String maskAuthorization(String headerValue) {
        if (headerValue != null && headerValue.startsWith("Bearer ")) {
            return "Bearer ***";
        }
        return headerValue;
    }

    public static void assertStatus(int actual, int expected, String body) {
        if (actual != expected) {
            throw new AssertionError("Expected status " + expected + ", but got " + actual + ". Response body: " + body);
        }
    }
}
