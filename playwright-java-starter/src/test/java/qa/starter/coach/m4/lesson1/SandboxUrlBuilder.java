package qa.starter.coach.m4.lesson1;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * M4 Lesson 1, bài 1 (khởi động): dựng URL GET {BASE}/pets có query đã mã hoá.
 * KHUNG: điền thân hàm, chạy test, rồi dán vào Coach (nộp code KHÔNG có comment).
 *
 * Ví dụ:
 *   baseUrl = "http://host:3000/api/sandbox/api-lab/", query = {status=available, category=Sea Fish}
 *   -> "http://host:3000/api/sandbox/api-lab/pets?status=available&category=Sea+Fish"
 *
 *   baseUrl = "http://host:3000/api/sandbox/api-lab", query = {status=available, sort=""}
 *   -> "http://host:3000/api/sandbox/api-lab/pets?status=available"   (sort rỗng bị bỏ)
 *
 *   query = {} -> "http://host:3000/api/sandbox/api-lab/pets"          (không có dấu ?)
 */
public class SandboxUrlBuilder {

    public static String buildPetsUrl(String baseUrl, Map<String, String> query) {
        // TODO 1: bỏ dấu "/" cuối của baseUrl rồi nối "/pets"
        // TODO 2: bỏ entry có value null hoặc rỗng; mã hoá key và value bằng URLEncoder (UTF-8)
        // TODO 3: nối thành ?k=v&k=v (không có "?" khi không còn tham số nào)
        return baseUrl;
    }
}
