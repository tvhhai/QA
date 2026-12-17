package qa.starter.coach.m4.lesson1;

/**
 * M4 Lesson 1, bài 2: phân loại mã trạng thái và quyết định có nên retry không.
 * KHUNG: điền thân hàm, chạy test, rồi dán vào Coach (nộp code KHÔNG có comment).
 *
 * Ví dụ:
 *   classify(201) -> "SUCCESS"        classify(299) -> "SUCCESS"
 *   classify(418) -> "CLIENT_ERROR"   classify(503) -> "SERVER_ERROR"   classify(99) -> "UNKNOWN"
 *   isRetryable(429) -> true          isRetryable(503) -> true          isRetryable(422) -> false
 *
 * Dùng KHOẢNG (200..299), không liệt kê từng mã.
 */
public class HttpStatusClassifier {

    public static String classify(int status) {
        // TODO: 1xx INFORMATIONAL, 2xx SUCCESS, 3xx REDIRECT, 4xx CLIENT_ERROR, 5xx SERVER_ERROR, còn lại UNKNOWN
        return "UNKNOWN";
    }

    public static boolean isRetryable(int status) {
        // TODO: chỉ 429, 502, 503, 504 là true
        return false;
    }
}
