package qa.starter.practice.dapan;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import qa.starter.practice.Check;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * BỘ 1 · JAVA THUẦN (chạy dưới 1 giây, không cần mạng, không cần trình duyệt).
 * 12 hàm đúng kiểu đề thi M1 ("Write a Java function ... Example: Input -> Output"),
 * dữ liệu lấy từ việc QA hằng ngày: status code, tên test, JSON của API.
 *
 * Cách làm: điền thân từng hàm (chỗ // TODO), chạy main, đọc ✓/✗. Làm xong phải ra 35/35.
 * Chạy: bấm Run phía trên main trong VS Code, hoặc từ thư mục playwright-java-starter:
 *   .\run-practice.ps1 Bai1Java
 * Đáp án: package qa.starter.practice.dapan (cùng tên class).
 */
public class Bai1Java {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    /**
     * 1. [Map, đề thi M1 bị 30%] Đếm số lần xuất hiện của từng ký tự, giữ thứ tự gặp đầu tiên.
     *   "banana" -> {b=1, a=3, n=2}      null hoặc "" -> {}
     */
    static Map<Character, Integer> countCharacters(String input) {
        // >>> return new LinkedHashMap<>(); | tạo LinkedHashMap; null/rỗng thì trả luôn; for (char c : input.toCharArray()) map.put(c, map.getOrDefault(c, 0) + 1)
        Map<Character, Integer> result = new LinkedHashMap<>();
        if (input == null || input.isEmpty()) {
            return result;
        }
        for (char c : input.toCharArray()) {
            result.put(c, result.getOrDefault(c, 0) + 1);
        }
        return result;
        // <<<
    }

    /**
     * 2. [Map + chia nguyên] Gom status code theo nhóm "2xx", "4xx"..., giữ thứ tự gặp đầu tiên.
     *   [200, 201, 404, 500, 404] -> {2xx=2, 4xx=2, 5xx=1}      null -> {}
     */
    static Map<String, Integer> countStatusGroups(List<Integer> codes) {
        // >>> return new LinkedHashMap<>(); | nhóm = (code / 100) + "xx" (chia nguyên: 404 / 100 = 4); cộng dồn như bài 1
        Map<String, Integer> result = new LinkedHashMap<>();
        if (codes == null) {
            return result;
        }
        for (int code : codes) {
            String group = (code / 100) + "xx";
            result.put(group, result.getOrDefault(group, 0) + 1);
        }
        return result;
        // <<<
    }

    /**
     * 3. [Set] Mảng có phần tử trùng không.
     *   [1, 2, 3, 4, 3] -> true      [1, 2, 3] -> false      null hoặc [] -> false
     */
    static boolean containsDuplicate(int[] nums) {
        // >>> return false; | Set<Integer> seen = new HashSet<>(); seen.add(x) trả false nghĩa là x đã có
        if (nums == null) {
            return false;
        }
        Set<Integer> seen = new java.util.HashSet<>();
        for (int n : nums) {
            if (!seen.add(n)) {
                return true;
            }
        }
        return false;
        // <<<
    }

    /**
     * 4. [LinkedHashSet] Bỏ id trùng, giữ thứ tự xuất hiện đầu tiên.
     *   ["A", "C", "A", "B", "C"] -> [A, C, B]      null -> []
     */
    static List<String> uniqueInOrder(List<String> ids) {
        // >>> return new ArrayList<>(); | new ArrayList<>(new LinkedHashSet<>(ids)); nhớ xử lý null
        if (ids == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(new LinkedHashSet<>(ids));
        // <<<
    }

    /**
     * 5. [mảng + exception] Trả {min, max}. null hoặc rỗng -> ném IllegalArgumentException.
     *   [14, -3, 29, 0, 8] -> [-3, 29]
     */
    static int[] findMinAndMax(int[] values) {
        // >>> return new int[0]; | kiểm null/length == 0 rồi throw new IllegalArgumentException(...); min = max = values[0], duyệt so sánh
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("values must not be null or empty");
        }
        int min = values[0];
        int max = values[0];
        for (int v : values) {
            if (v < min) {
                min = v;
            }
            if (v > max) {
                max = v;
            }
        }
        return new int[] { min, max };
        // <<<
    }

    /**
     * 6. [TreeSet] Số lớn thứ hai KHÁC NHAU. null hoặc ít hơn 2 giá trị khác nhau -> IllegalArgumentException.
     *   [4, 1, 7, 3, 7, 5] -> 5      [7, 7] -> lỗi
     */
    static int secondLargest(List<Integer> nums) {
        // >>> return 0; | TreeSet<Integer> set = new TreeSet<>(nums) tự bỏ trùng và sắp tăng; set.size() < 2 thì ném lỗi; set.lower(set.last())
        if (nums == null) {
            throw new IllegalArgumentException("nums must not be null");
        }
        TreeSet<Integer> set = new TreeSet<>();
        for (Integer n : nums) {
            if (n != null) {
                set.add(n);
            }
        }
        if (set.size() < 2) {
            throw new IllegalArgumentException("need at least 2 distinct values");
        }
        return set.lower(set.last());
        // <<<
    }

    /**
     * 7. [try-catch] Đọc số nguyên hợp lệ, bỏ qua null, rỗng, "abc", "12.5".
     *   [" 42 ", "abc", null, "-7", "12.5"] -> [42, -7]      null -> []
     */
    static List<Integer> parseValidIntegers(List<String> raw) {
        // >>> return new ArrayList<>(); | bỏ null; Integer.parseInt(s.trim()) đặt trong try, catch (NumberFormatException e) thì bỏ qua
        List<Integer> result = new ArrayList<>();
        if (raw == null) {
            return result;
        }
        for (String s : raw) {
            if (s == null) {
                continue;
            }
            try {
                result.add(Integer.parseInt(s.trim()));
            } catch (NumberFormatException e) {
                // bỏ qua chuỗi không phải số nguyên
            }
        }
        return result;
        // <<<
    }

    /**
     * 8. [String: trim, split("\\s+"), substring, join] Chuẩn hoá họ tên.
     *   "  jOHN   smith " -> "John Smith"      "   " hoặc null -> ""
     */
    static String normalizeName(String raw) {
        // >>> return ""; | raw.trim().split("\\s+"); mỗi từ: chữ đầu toUpperCase() + phần còn lại toLowerCase(); String.join(" ", list)
        if (raw == null || raw.isBlank()) {
            return "";
        }
        List<String> words = new ArrayList<>();
        for (String w : raw.trim().split("\\s+")) {
            words.add(w.substring(0, 1).toUpperCase() + w.substring(1).toLowerCase());
        }
        return String.join(" ", words);
        // <<<
    }

    /**
     * 9. [Map duyệt entrySet + sắp xếp] Tên các test FAIL, xếp A đến Z.
     *   {login=PASS, search=FAIL, cart=FAIL} -> [cart, search]      null -> []
     */
    static List<String> failedTests(Map<String, String> results) {
        // >>> return new ArrayList<>(); | for (Map.Entry<String, String> e : results.entrySet()); "FAIL".equals(e.getValue()) (chuỗi hằng đứng trước, an toàn null); Collections.sort(list)
        List<String> failed = new ArrayList<>();
        if (results == null) {
            return failed;
        }
        for (Map.Entry<String, String> e : results.entrySet()) {
            if ("FAIL".equals(e.getValue())) {
                failed.add(e.getKey());
            }
        }
        Collections.sort(failed);
        return failed;
        // <<<
    }

    /** Interface 1 hàm: dùng được với lambda, ví dụ StatusRule ok = s -> s >= 200 && s < 300; */
    interface StatusRule {
        boolean accept(int status);
    }

    /**
     * 10. [interface + lambda] Giữ các status thoả luật.
     *   filter([200, 404, 201, 500], s -> s >= 200 && s < 300) -> [200, 201]
     */
    static List<Integer> filter(List<Integer> codes, StatusRule rule) {
        // >>> return new ArrayList<>(); | duyệt codes, rule.accept(code) đúng thì add
        List<Integer> kept = new ArrayList<>();
        for (int code : codes) {
            if (rule.accept(code)) {
                kept.add(code);
            }
        }
        return kept;
        // <<<
    }

    /**
     * 11. [Date-Time] Ngày hết hạn = ngày bắt đầu + số ngày, in dạng dd/MM/yyyy.
     *   ("2026-12-18", 7) -> "25/12/2026"      ("2026-12-28", 5) -> "02/01/2027"
     */
    static String dueDate(String isoStart, int days) {
        // >>> return ""; | LocalDate.parse(isoStart).plusDays(days).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        return LocalDate.parse(isoStart).plusDays(days).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        // <<<
    }

    /**
     * 12. [Jackson, API] Lấy tên các pet "available" trong body của GET /pets.
     *   {"data":[{"name":"Buddy","status":"available"},{"name":"Max","status":"sold"}]} -> [Buddy]
     */
    static List<String> availableNames(String json) throws Exception {
        // >>> return new ArrayList<>(); | JsonNode data = MAPPER.readTree(json).path("data"); for (JsonNode pet : data); "available".equals(pet.path("status").asText())
        List<String> names = new ArrayList<>();
        JsonNode data = MAPPER.readTree(json).path("data");
        for (JsonNode pet : data) {
            if ("available".equals(pet.path("status").asText())) {
                names.add(pet.path("name").asText());
            }
        }
        return names;
        // <<<
    }

    // ======================= PHẦN CHẠY, KHÔNG CẦN SỬA =======================

    public static void main(String[] args) throws Exception {
        Check.title("1. countCharacters");
        Check.eq("\"banana\"", "{b=1, a=3, n=2}", () -> countCharacters("banana").toString());
        Check.eq("thứ tự gặp đầu tiên của \"banana\"", "[b, a, n]", () -> countCharacters("banana").keySet().toString());
        Check.eq("null", Map.of(), () -> countCharacters(null));
        Check.eq("\"\"", Map.of(), () -> countCharacters(""));

        Check.title("2. countStatusGroups");
        Check.eq("[200, 201, 404, 500, 404]", "{2xx=2, 4xx=2, 5xx=1}",
                () -> countStatusGroups(List.of(200, 201, 404, 500, 404)).toString());
        Check.eq("null", Map.of(), () -> countStatusGroups(null));

        Check.title("3. containsDuplicate");
        Check.eq("[1, 2, 3, 4, 3]", true, () -> containsDuplicate(new int[] { 1, 2, 3, 4, 3 }));
        Check.eq("[1, 2, 3]", false, () -> containsDuplicate(new int[] { 1, 2, 3 }));
        Check.eq("null", false, () -> containsDuplicate(null));

        Check.title("4. uniqueInOrder");
        Check.eq("[A, C, A, B, C]", List.of("A", "C", "B"), () -> uniqueInOrder(List.of("A", "C", "A", "B", "C")));
        Check.eq("null", List.of(), () -> uniqueInOrder(null));

        Check.title("5. findMinAndMax");
        Check.eq("[14, -3, 29, 0, 8]", "[-3, 29]", () -> Arrays.toString(findMinAndMax(new int[] { 14, -3, 29, 0, 8 })));
        Check.eq("[5]", "[5, 5]", () -> Arrays.toString(findMinAndMax(new int[] { 5 })));
        Check.throwsType("[] -> IllegalArgumentException", IllegalArgumentException.class, () -> findMinAndMax(new int[0]));
        Check.throwsType("null -> IllegalArgumentException", IllegalArgumentException.class, () -> findMinAndMax(null));

        Check.title("6. secondLargest");
        Check.eq("[4, 1, 7, 3, 7, 5]", 5, () -> secondLargest(List.of(4, 1, 7, 3, 7, 5)));
        Check.eq("[-1, -5]", -5, () -> secondLargest(List.of(-1, -5)));
        Check.throwsType("[7, 7] -> IllegalArgumentException", IllegalArgumentException.class, () -> secondLargest(List.of(7, 7)));
        Check.throwsType("null -> IllegalArgumentException", IllegalArgumentException.class, () -> secondLargest(null));

        Check.title("7. parseValidIntegers");
        Check.eq("[\" 42 \", abc, null, -7, 12.5]", List.of(42, -7),
                () -> parseValidIntegers(Arrays.asList(" 42 ", "abc", null, "-7", "12.5")));
        Check.eq("null", List.of(), () -> parseValidIntegers(null));

        Check.title("8. normalizeName");
        Check.eq("\"  jOHN   smith \"", "John Smith", () -> normalizeName("  jOHN   smith "));
        Check.eq("\"a\"", "A", () -> normalizeName("a"));
        Check.eq("\"   \"", "", () -> normalizeName("   "));
        Check.eq("null", "", () -> normalizeName(null));

        Check.title("9. failedTests");
        Map<String, String> results = new LinkedHashMap<>();
        results.put("login", "PASS");
        results.put("search", "FAIL");
        results.put("cart", "FAIL");
        results.put("logout", null);
        Check.eq("{login=PASS, search=FAIL, cart=FAIL, logout=null}", List.of("cart", "search"), () -> failedTests(results));
        Check.eq("null", List.of(), () -> failedTests(null));

        Check.title("10. filter (interface + lambda)");
        Check.eq("2xx từ [200, 404, 201, 500]", List.of(200, 201),
                () -> filter(List.of(200, 404, 201, 500), s -> s >= 200 && s < 300));
        Check.eq("lỗi server từ [200, 503, 500]", List.of(503, 500), () -> filter(List.of(200, 503, 500), s -> s >= 500));

        Check.title("11. dueDate");
        Check.eq("(2026-12-18, 7)", "25/12/2026", () -> dueDate("2026-12-18", 7));
        Check.eq("(2026-12-28, 5) qua năm mới", "02/01/2027", () -> dueDate("2026-12-28", 5));
        Check.eq("(2028-02-28, 1) năm nhuận", "29/02/2028", () -> dueDate("2028-02-28", 1));

        Check.title("12. availableNames (Jackson)");
        String body = "{\"data\":[{\"name\":\"Buddy\",\"status\":\"available\"},"
                + "{\"name\":\"Max\",\"status\":\"sold\"},{\"name\":\"Tweety\",\"status\":\"available\"}]}";
        Check.eq("3 pet, 2 available", List.of("Buddy", "Tweety"), () -> availableNames(body));
        Check.eq("{\"data\":[]}", List.of(), () -> availableNames("{\"data\":[]}"));
        Check.eq("không có data", List.of(), () -> availableNames("{\"error\":{\"code\":\"X\"}}"));

        Check.summary();
    }
}
