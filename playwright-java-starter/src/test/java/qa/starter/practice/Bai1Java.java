package qa.starter.practice;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import qa.starter.practice.Check;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * BỘ 1 · JAVA THUẦN (chạy dưới 1 giây, không cần mạng, không cần trình duyệt).
 * 12 hàm đúng kiểu đề thi M1 ("Write a Java function ... Example: Input ->
 * Output"),
 * dữ liệu lấy từ việc QA hằng ngày: status code, tên test, JSON của API.
 *
 * Cách làm: điền thân từng hàm (chỗ // TODO), chạy main, đọc ✓/✗. Làm xong phải
 * ra 35/35.
 * Chạy: bấm Run phía trên main trong VS Code, hoặc từ thư mục
 * playwright-java-starter:
 * .\run-practice.ps1 Bai1Java
 * Đáp án: package qa.starter.practice.dapan (cùng tên class).
 */
public class Bai1Java {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    /**
     * 1. [Map, đề thi M1 bị 30%] Đếm số lần xuất hiện của từng ký tự, giữ thứ tự
     * gặp đầu tiên.
     * "banana" -> {b=1, a=3, n=2} null hoặc "" -> {}
     */
    static Map<Character, Integer> countCharacters(String input) {
        // Map<Character, Integer> map = new LinkedHashMap<>();
        // if (input == null || input.isEmpty()) {
        // return map;
        // }
        // for (char c : input.toCharArray()) {
        // map.put(c, map.getOrDefault(c, 0) + 1);
        // }
        // return map;

        if (input == null) return new LinkedHashMap<>();
        return input.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.summingInt(c -> 1)));
    }

    /**
     * 2. [Map + chia nguyên] Gom status code theo nhóm "2xx", "4xx"..., giữ thứ tự
     * gặp đầu tiên.
     * [200, 201, 404, 500, 404] -> {2xx=2, 4xx=2, 5xx=1} null -> {}
     */
    static Map<String, Integer> countStatusGroups(List<Integer> codes) {
        Map<String, Integer> map = new LinkedHashMap<>();
        if (codes == null) {
            return map;
        }
        for (Integer code : codes) {
            String group = (code / 100) + "xx";
            map.put(group, map.getOrDefault(group, 0) + 1);
        }
        return map;
    }

    /**
     * 3. [Set] Mảng có phần tử trùng không.
     * [1, 2, 3, 4, 3] -> true [1, 2, 3] -> false null hoặc [] -> false
     */
    static boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        if (nums == null) {
            return false;
        }
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 4. [LinkedHashSet] Bỏ id trùng, giữ thứ tự xuất hiện đầu tiên.
     * ["A", "C", "A", "B", "C"] -> [A, C, B] null -> []
     */
    static List<String> uniqueInOrder(List<String> ids) {
        // TODO: new ArrayList<>(new LinkedHashSet<>(ids)); nhớ xử lý null
        return new ArrayList<>();
    }

    /**
     * 5. [mảng + exception] Trả {min, max}. null hoặc rỗng -> ném
     * IllegalArgumentException.
     * [14, -3, 29, 0, 8] -> [-3, 29]
     */
    static int[] findMinAndMax(int[] values) {
        // TODO: kiểm null/length == 0 rồi throw new IllegalArgumentException(...); min
        // = max = values[0], duyệt so sánh
        return new int[0];
    }

    /**
     * 6. [TreeSet] Số lớn thứ hai KHÁC NHAU. null hoặc ít hơn 2 giá trị khác nhau
     * -> IllegalArgumentException.
     * [4, 1, 7, 3, 7, 5] -> 5 [7, 7] -> lỗi
     */
    static int secondLargest(List<Integer> nums) {
        // TODO: TreeSet<Integer> set = new TreeSet<>(nums) tự bỏ trùng và sắp tăng;
        // set.size() < 2 thì ném lỗi; set.lower(set.last())
        return 0;
    }

    /**
     * 7. [try-catch] Đọc số nguyên hợp lệ, bỏ qua null, rỗng, "abc", "12.5".
     * [" 42 ", "abc", null, "-7", "12.5"] -> [42, -7] null -> []
     */
    static List<Integer> parseValidIntegers(List<String> raw) {
        // TODO: bỏ null; Integer.parseInt(s.trim()) đặt trong try, catch
        // (NumberFormatException e) thì bỏ qua
        return new ArrayList<>();
    }

    /**
     * 8. [String: trim, split("\\s+"), substring, join] Chuẩn hoá họ tên.
     * " jOHN smith " -> "John Smith" " " hoặc null -> ""
     */
    static String normalizeName(String raw) {
        // TODO: raw.trim().split("\\s+"); mỗi từ: chữ đầu toUpperCase() + phần còn lại
        // toLowerCase(); String.join(" ", list)
        return "";
    }

    /**
     * 9. [Map duyệt entrySet + sắp xếp] Tên các test FAIL, xếp A đến Z.
     * {login=PASS, search=FAIL, cart=FAIL} -> [cart, search] null -> []
     */
    static List<String> failedTests(Map<String, String> results) {
        // TODO: for (Map.Entry<String, String> e : results.entrySet());
        // "FAIL".equals(e.getValue()) (chuỗi hằng đứng trước, an toàn null);
        // Collections.sort(list)
        return new ArrayList<>();
    }

    /**
     * Interface 1 hàm: dùng được với lambda, ví dụ StatusRule ok = s -> s >= 200 &&
     * s < 300;
     */
    interface StatusRule {
        boolean accept(int status);
    }

    /**
     * 10. [interface + lambda] Giữ các status thoả luật.
     * filter([200, 404, 201, 500], s -> s >= 200 && s < 300) -> [200, 201]
     */
    static List<Integer> filter(List<Integer> codes, StatusRule rule) {
        // TODO: duyệt codes, rule.accept(code) đúng thì add
        return new ArrayList<>();
    }

    /**
     * 11. [Date-Time] Ngày hết hạn = ngày bắt đầu + số ngày, in dạng dd/MM/yyyy.
     * ("2026-12-18", 7) -> "25/12/2026" ("2026-12-28", 5) -> "02/01/2027"
     */
    static String dueDate(String isoStart, int days) {
        // TODO:
        // LocalDate.parse(isoStart).plusDays(days).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        return "";
    }

    /**
     * 12. [Jackson, API] Lấy tên các pet "available" trong body của GET /pets.
     * {"data":[{"name":"Buddy","status":"available"},{"name":"Max","status":"sold"}]}
     * -> [Buddy]
     */
    static List<String> availableNames(String json) throws Exception {
        // TODO: JsonNode data = MAPPER.readTree(json).path("data"); for (JsonNode pet :
        // data); "available".equals(pet.path("status").asText())
        return new ArrayList<>();
    }

    // ======================= PHẦN CHẠY, KHÔNG CẦN SỬA =======================

    public static void main(String[] args) throws Exception {
        // Check.title("1. countCharacters");
        // Check.eq("\"banana\"", "{b=1, a=3, n=2}", () ->
        // countCharacters("banana").toString());
        // Check.eq("thứ tự gặp đầu tiên của \"banana\"", "[b, a, n]",
        // () -> countCharacters("banana").keySet().toString());
        // Check.eq("null", Map.of(), () -> countCharacters(null));
        // Check.eq("\"\"", Map.of(), () -> countCharacters(""));

        // Check.title("2. countStatusGroups");
        // Check.eq("[200, 201, 404, 500, 404]", "{2xx=2, 4xx=2, 5xx=1}",
        // () -> countStatusGroups(List.of(200, 201, 404, 500, 404)).toString());
        // Check.eq("null", Map.of(), () -> countStatusGroups(null));

        Check.title("3. containsDuplicate");
        Check.eq("[1, 2, 3, 4, 3]", true, () -> containsDuplicate(new int[] { 1, 2,
                3, 4, 3 }));
        Check.eq("[1, 2, 3]", false, () -> containsDuplicate(new int[] { 1, 2, 3 }));
        Check.eq("null", false, () -> containsDuplicate(null));

        // Check.title("4. uniqueInOrder");
        // Check.eq("[A, C, A, B, C]", List.of("A", "C", "B"), () ->
        // uniqueInOrder(List.of("A", "C", "A", "B", "C")));
        // Check.eq("null", List.of(), () -> uniqueInOrder(null));

        // Check.title("5. findMinAndMax");
        // Check.eq("[14, -3, 29, 0, 8]", "[-3, 29]", () ->
        // Arrays.toString(findMinAndMax(new int[] { 14, -3, 29, 0, 8 })));
        // Check.eq("[5]", "[5, 5]", () -> Arrays.toString(findMinAndMax(new int[] { 5
        // })));
        // Check.throwsType("[] -> IllegalArgumentException",
        // IllegalArgumentException.class, () -> findMinAndMax(new int[0]));
        // Check.throwsType("null -> IllegalArgumentException",
        // IllegalArgumentException.class, () -> findMinAndMax(null));

        // Check.title("6. secondLargest");
        // Check.eq("[4, 1, 7, 3, 7, 5]", 5, () -> secondLargest(List.of(4, 1, 7, 3, 7,
        // 5)));
        // Check.eq("[-1, -5]", -5, () -> secondLargest(List.of(-1, -5)));
        // Check.throwsType("[7, 7] -> IllegalArgumentException",
        // IllegalArgumentException.class, () -> secondLargest(List.of(7, 7)));
        // Check.throwsType("null -> IllegalArgumentException",
        // IllegalArgumentException.class, () -> secondLargest(null));

        // Check.title("7. parseValidIntegers");
        // Check.eq("[\" 42 \", abc, null, -7, 12.5]", List.of(42, -7),
        // () -> parseValidIntegers(Arrays.asList(" 42 ", "abc", null, "-7", "12.5")));
        // Check.eq("null", List.of(), () -> parseValidIntegers(null));

        // Check.title("8. normalizeName");
        // Check.eq("\" jOHN smith \"", "John Smith", () -> normalizeName(" jOHN smith
        // "));
        // Check.eq("\"a\"", "A", () -> normalizeName("a"));
        // Check.eq("\" \"", "", () -> normalizeName(" "));
        // Check.eq("null", "", () -> normalizeName(null));

        // Check.title("9. failedTests");
        // Map<String, String> results = new LinkedHashMap<>();
        // results.put("login", "PASS");
        // results.put("search", "FAIL");
        // results.put("cart", "FAIL");
        // results.put("logout", null);
        // Check.eq("{login=PASS, search=FAIL, cart=FAIL, logout=null}", List.of("cart",
        // "search"), () -> failedTests(results));
        // Check.eq("null", List.of(), () -> failedTests(null));

        // Check.title("10. filter (interface + lambda)");
        // Check.eq("2xx từ [200, 404, 201, 500]", List.of(200, 201),
        // () -> filter(List.of(200, 404, 201, 500), s -> s >= 200 && s < 300));
        // Check.eq("lỗi server từ [200, 503, 500]", List.of(503, 500), () ->
        // filter(List.of(200, 503, 500), s -> s >= 500));

        // Check.title("11. dueDate");
        // Check.eq("(2026-12-18, 7)", "25/12/2026", () -> dueDate("2026-12-18", 7));
        // Check.eq("(2026-12-28, 5) qua năm mới", "02/01/2027", () ->
        // dueDate("2026-12-28", 5));
        // Check.eq("(2028-02-28, 1) năm nhuận", "29/02/2028", () ->
        // dueDate("2028-02-28", 1));

        // Check.title("12. availableNames (Jackson)");
        // String body = "{\"data\":[{\"name\":\"Buddy\",\"status\":\"available\"},"
        // +
        // "{\"name\":\"Max\",\"status\":\"sold\"},{\"name\":\"Tweety\",\"status\":\"available\"}]}";
        // Check.eq("3 pet, 2 available", List.of("Buddy", "Tweety"), () ->
        // availableNames(body));
        // Check.eq("{\"data\":[]}", List.of(), () -> availableNames("{\"data\":[]}"));
        // Check.eq("không có data", List.of(), () ->
        // availableNames("{\"error\":{\"code\":\"X\"}}"));

        Check.summary();
    }
}
