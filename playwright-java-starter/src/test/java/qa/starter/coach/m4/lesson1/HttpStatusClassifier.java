package qa.starter.coach.m4.lesson1;

/**
 * M4 Lesson 1, bài 2: phân loại mã trạng thái và quyết định có nên retry không.
 * KHUNG: điền thân hàm, chạy test, rồi dán vào Coach (nộp code KHÔNG có
 * comment).
 *
 * Ví dụ:
 * classify(201) -> "SUCCESS" classify(299) -> "SUCCESS"
 * classify(418) -> "CLIENT_ERROR" classify(503) -> "SERVER_ERROR" classify(99)
 * -> "UNKNOWN"
 * isRetryable(429) -> true isRetryable(503) -> true isRetryable(422) -> false
 *
 * Dùng KHOẢNG (200..299), không liệt kê từng mã.
 */
public class HttpStatusClassifier {

    public static String classify(int status) {
        if (status < 100 || status > 599) {
            return "UNKNOWN";
        }
        return switch (status / 100) {
            case 1 -> "INFORMATIONAL";
            case 2 -> "SUCCESS";
            case 3 -> "REDIRECT";
            case 4 -> "CLIENT_ERROR";
            default -> "SERVER_ERROR";
        };
    }

    public static boolean isRetryable(int status) {
        return status == 429 || (status >= 502 && status <= 504);
    }
}
