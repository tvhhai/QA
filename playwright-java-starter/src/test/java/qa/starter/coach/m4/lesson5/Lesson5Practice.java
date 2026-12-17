package qa.starter.coach.m4.lesson5;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * M4 L5: bài LUYỆN CÚ PHÁP (không nộp Coach, không cần mạng, không cần sandbox).
 * Điền thân 6 hàm (chỗ // TODO), rồi chạy main để xem ✓ hoặc ✗ từng bài.
 *
 * Chạy: bấm Run phía trên hàm main trong VS Code, hoặc dùng dòng lệnh (từ thư mục playwright-java-starter):
 *   mvn -o -q test-compile
 *   mvn -o -q dependency:build-classpath "-Dmdep.outputFile=target/cp.txt" "-Dmdep.includeScope=test"
 *   java -Dstdout.encoding=UTF-8 -cp "target/test-classes;$(Get-Content target/cp.txt)" qa.starter.coach.m4.lesson5.Lesson5Practice
 * (dòng thứ 3 viết cho PowerShell; lệnh thứ 2 chỉ cần chạy 1 lần.)
 *
 * Mỗi bài luyện đúng 1 điểm cú pháp xuất hiện trong L5:
 *   1. startsWith, nối chuỗi          (che token trong log)
 *   2. UUID.randomUUID()              (tên dữ liệu không trùng)
 *   3. Jackson path / isTextual       (kiểm tra hợp đồng lỗi)
 *   4. field private final + ctor    (khung PetApiClient)
 *   5. Map.of + put vào HashMap       (dựng body, header)
 *   6. try / finally                  (dọn dẹp chắc chắn)
 */
public class Lesson5Practice {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    /**
     * Bài 1: che token khi ghi log.
     * Đầu vào  -> kết quả
     *   "Bearer sandbox-admin-tvhhai" -> "Bearer ***"
     *   "Bearer abc"                  -> "Bearer ***"
     *   "Basic abc"                   -> "Basic abc"   (không phải Bearer thì giữ nguyên)
     *   null                          -> null
     */
    static String maskToken(String header) {
        // TODO: null hoặc không bắt đầu bằng "Bearer " thì trả nguyên header, ngược lại trả "Bearer ***"
        return "TODO";
    }

    /**
     * Bài 2: tên không trùng giữa các lần chạy.
     * Đầu vào  -> kết quả
     *   uniqueName("Pet") -> "Pet-" + chuỗi UUID, ví dụ "Pet-3f2b8c1e-9a4d-4c7e-b1a2-5d6e7f8a9b0c" (dài 4 + 36 = 40 ký tự)
     *   hai lần gọi liên tiếp cho hai chuỗi KHÁC nhau
     */
    static String uniqueName(String prefix) {
        // TODO: prefix + "-" + UUID.randomUUID()
        return "TODO";
    }

    /**
     * Bài 3: body lỗi hợp lệ khi error.code và error.message đều là chuỗi không rỗng.
     * Đầu vào (chuỗi JSON)                                              -> kết quả
     *   {"error":{"code":"PET_NOT_FOUND","message":"Pet 9 not found"}}  -> true
     *   {"error":{"code":"PET_NOT_FOUND","message":"  "}}               -> false  (message chỉ có khoảng trắng)
     *   {"error":{"code":123,"message":"x"}}                            -> false  (code không phải chuỗi)
     *   {"data":[]}                                                     -> false  (không có error)
     */
    static boolean isValidErrorBody(String json) throws Exception {
        // TODO: MAPPER.readTree(json).path("error"), rồi kiểm tra path("code") và path("message") bằng isTextual() và asText().isBlank()
        return false;
    }

    /**
     * Bài 4: khung một client nhỏ (giống PetApiClient, nhưng không gọi mạng).
     * Đầu vào                                          -> kết quả
     *   new MiniClient("http://host/api").petUrl(7)    -> "http://host/api/pets/7"
     *   new MiniClient("http://host/api/").petUrl(7)   -> "http://host/api/pets/7"   (baseUrl có sẵn "/" cuối vẫn đúng)
     */
    static class MiniClient {
        // TODO 1: khai báo field private final String baseUrl

        MiniClient(String baseUrl) {
            // TODO 2: gán this.baseUrl = baseUrl
        }

        String petUrl(int id) {
            // TODO 3: bỏ "/" ở cuối baseUrl nếu có (endsWith, substring), rồi nối "/pets/" + id
            return "TODO";
        }
    }

    /**
     * Bài 5: dựng header Authorization và body.
     * Đầu vào                                    -> kết quả
     *   authHeaders("abc")                       -> {Authorization=Bearer abc, Content-Type=application/json}
     *   petBody("Nemo", "Fish")                  -> {name=Nemo, status=available, category=Fish}
     * (thứ tự trong Map không quan trọng, chỉ cần đủ cặp khóa và giá trị)
     */
    static Map<String, String> authHeaders(String token) {
        // TODO: new HashMap<>(), put("Authorization", "Bearer " + token), put("Content-Type", "application/json")
        return new HashMap<>();
    }

    static Map<String, Object> petBody(String name, String category) {
        // TODO: dùng Map.of("name", name, "status", "available", "category", category)
        return new HashMap<>();
    }

    /**
     * Bài 6: try / finally dọn dẹp. Hàm ghi các bước vào list log.
     * Đầu vào                    -> log sau khi chạy
     *   runWithCleanup(log, false) -> ["create", "check", "cleanup"]
     *   runWithCleanup(log, true)  -> ["create", "cleanup"]  và hàm ném IllegalStateException("check failed")
     *                                 (cleanup vẫn chạy dù check hỏng)
     */
    static void runWithCleanup(List<String> log, boolean failCheck) {
        // TODO 1: log.add("create")
        // TODO 2: try { nếu failCheck thì ném new IllegalStateException("check failed"), ngược lại log.add("check") }
        // TODO 3: finally { log.add("cleanup") }
    }

    // ======================= PHẦN CHẠY, KHÔNG CẦN SỬA =======================

    private static int passed = 0;
    private static int total = 0;

    private static void check(String label, Object expected, Object actual) {
        total++;
        boolean ok = expected == null ? actual == null : expected.equals(actual);
        if (ok) {
            passed++;
        }
        System.out.printf("%s %-44s mong đợi=%s | thực tế=%s%n", ok ? "✓" : "✗", label, expected, actual);
    }

    public static void main(String[] args) throws Exception {
        System.out.println("--- Bài 1: maskToken ---");
        check("maskToken(\"Bearer sandbox-admin-tvhhai\")", "Bearer ***", maskToken("Bearer sandbox-admin-tvhhai"));
        check("maskToken(\"Bearer abc\")", "Bearer ***", maskToken("Bearer abc"));
        check("maskToken(\"Basic abc\")", "Basic abc", maskToken("Basic abc"));
        check("maskToken(null)", null, maskToken(null));

        System.out.println("--- Bài 2: uniqueName ---");
        String a = uniqueName("Pet");
        String b = uniqueName("Pet");
        check("bắt đầu bằng \"Pet-\"", true, a.startsWith("Pet-"));
        check("dài 40 ký tự (4 + 36)", 40, a.length());
        check("hai lần gọi khác nhau", true, !a.equals(b));

        System.out.println("--- Bài 3: isValidErrorBody ---");
        check("code và message hợp lệ", true,
                isValidErrorBody("{\"error\":{\"code\":\"PET_NOT_FOUND\",\"message\":\"Pet 9 not found\"}}"));
        check("message chỉ khoảng trắng", false,
                isValidErrorBody("{\"error\":{\"code\":\"PET_NOT_FOUND\",\"message\":\"  \"}}"));
        check("code là số", false, isValidErrorBody("{\"error\":{\"code\":123,\"message\":\"x\"}}"));
        check("không có error", false, isValidErrorBody("{\"data\":[]}"));

        System.out.println("--- Bài 4: MiniClient ---");
        check("baseUrl không có / cuối", "http://host/api/pets/7", new MiniClient("http://host/api").petUrl(7));
        check("baseUrl có / cuối", "http://host/api/pets/7", new MiniClient("http://host/api/").petUrl(7));

        System.out.println("--- Bài 5: authHeaders, petBody ---");
        Map<String, String> expectedHeaders = new HashMap<>();
        expectedHeaders.put("Authorization", "Bearer abc");
        expectedHeaders.put("Content-Type", "application/json");
        check("authHeaders(\"abc\")", expectedHeaders, authHeaders("abc"));
        check("petBody(\"Nemo\", \"Fish\")", Map.of("name", "Nemo", "status", "available", "category", "Fish"),
                petBody("Nemo", "Fish"));

        System.out.println("--- Bài 6: runWithCleanup ---");
        List<String> okLog = new ArrayList<>();
        runWithCleanup(okLog, false);
        check("không lỗi", List.of("create", "check", "cleanup"), okLog);
        List<String> failLog = new ArrayList<>();
        String thrown = null;
        try {
            runWithCleanup(failLog, true);
        } catch (IllegalStateException e) {
            thrown = e.getMessage();
        }
        check("có lỗi: log", List.of("create", "cleanup"), failLog);
        check("có lỗi: ném IllegalStateException", "check failed", thrown);

        System.out.printf("%nKết quả: %d/%d đúng%n", passed, total);
    }
}
