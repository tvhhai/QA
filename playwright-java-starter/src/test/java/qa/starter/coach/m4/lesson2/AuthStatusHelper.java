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
        // TODO: token null/rỗng thì ném IllegalArgumentException, ngược lại trả "Bearer " + token
        return null;
    }

    public static String maskAuthorization(String headerValue) {
        // TODO: header bắt đầu bằng "Bearer " thì trả "Bearer ***", ngược lại giữ nguyên
        return headerValue;
    }

    public static void assertStatus(int actual, int expected, String body) {
        // TODO: khác nhau thì ném AssertionError, message chứa expected, actual và body
    }
}
