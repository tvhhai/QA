package qa.starter.coach.m4.lesson1;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * M4 Lesson 1, bài 1 (khởi động): dựng URL GET {BASE}/pets có query đã mã hoá.
 * KHUNG: điền thân hàm, chạy test, rồi dán vào Coach (nộp code KHÔNG có
 * comment).
 *
 * Ví dụ:
 * baseUrl = "http://host:3000/api/sandbox/api-lab/", query = {status=available,
 * category=Sea Fish}
 * ->
 * "http://host:3000/api/sandbox/api-lab/pets?status=available&category=Sea+Fish"
 *
 * baseUrl = "http://host:3000/api/sandbox/api-lab", query = {status=available,
 * sort=""}
 * -> "http://host:3000/api/sandbox/api-lab/pets?status=available" (sort rỗng bị
 * bỏ)
 *
 * query = {} -> "http://host:3000/api/sandbox/api-lab/pets" (không có dấu ?)
 */
public class SandboxUrlBuilder {

    public static String buildPetsUrl(String baseUrl, Map<String, String> query) {
        // 1. Xóa dấu "/" ở cuối baseUrl (nếu có) để tránh bị lặp dấu "//" khi nối với
        // "/pets"
        String url = baseUrl.replaceAll("/$", "") + "/pets";

        // 2. Kiểm tra nếu Map query khác null và có chứa dữ liệu thì mới xử lý
        if (query != null && !query.isEmpty()) {
            StringBuilder queryString = new StringBuilder();

            // 3. Duyệt qua từng cặp key - value trong Map
            for (Map.Entry<String, String> entry : query.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();

                // 4. Chỉ thêm tham số vào URL nếu value không null và không chỉ chứa khoảng
                // trắng
                if (value != null && !value.isBlank()) {
                    // Nếu đã có tham số trước đó, thêm dấu "&" để ngăn cách
                    if (queryString.length() > 0) {
                        queryString.append("&");
                    }

                    // Mã hóa (URL encode) cả key và value theo chuẩn UTF-8 để xử lý ký tự đặc
                    // biệt/khoảng trắng
                    queryString.append(URLEncoder.encode(key, StandardCharsets.UTF_8))
                            .append("=")
                            .append(URLEncoder.encode(value, StandardCharsets.UTF_8));
                }
            }

            // 5. Nếu có ít nhất 1 tham số hợp lệ, nối thêm dấu "?" và chuỗi query vào URL
            // gốc
            if (queryString.length() > 0) {
                url += "?" + queryString;
            }
        }

        return url;
    }
}
