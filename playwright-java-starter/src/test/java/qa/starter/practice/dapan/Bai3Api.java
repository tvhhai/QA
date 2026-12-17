package qa.starter.practice.dapan;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import qa.starter.practice.Check;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * BỘ 3 · API TESTING (Playwright APIRequestContext + Jackson), KHÔNG CẦN MẠNG (khoảng 2 giây).
 * main tự dựng một Pet API giả ở http://localhost:<cổng ngẫu nhiên>, giống sandbox M4:
 *   GET  /pets?status=available     200 {"data":[{"id":1,"name":"Buddy","status":"available"}, ...]}
 *   GET  /pets/{id}                 200 {"data":{...}}   hoặc 404 {"error":{"code":"PET_NOT_FOUND"}}
 *   POST /pets  (cần header X-Api-Key: qa-key, body {"name","status"})
 *                                   201 {"data":{"id":4,...}}   thiếu key 401   thiếu name 400
 * Bạn chỉ viết phía CLIENT (các hàm có // TODO). `api` đã có baseURL, nên chỉ cần đường dẫn "/pets".
 *
 * Chạy: .\run-practice.ps1 Bai3Api      (đáp án: thêm -DapAn)
 */
public class Bai3Api {

    static final ObjectMapper MAPPER = new ObjectMapper();
    static final String API_KEY = "qa-key";

    /**
     * 1. Status code của GET một đường dẫn.
     *   statusOf(api, "/pets/1") -> 200      statusOf(api, "/pets/999") -> 404
     */
    static int statusOf(APIRequestContext api, String path) {
        // >>> return 0; | api.get(path).status()
        return api.get(path).status();
        // <<<
    }

    /**
     * 2. Tên pet theo id: GET /pets/{id}, đọc data.name bằng Jackson.
     *   petName(api, 2) -> "Max"
     */
    static String petName(APIRequestContext api, int id) throws Exception {
        // >>> return ""; | APIResponse res = api.get("/pets/" + id); JsonNode root = MAPPER.readTree(res.text()); root.path("data").path("name").asText()
        APIResponse res = api.get("/pets/" + id);
        JsonNode root = MAPPER.readTree(res.text());
        return root.path("data").path("name").asText();
        // <<<
    }

    /**
     * 3. Tên các pet theo status, dùng query param (setQueryParam), không tự nối "?status=".
     *   namesByStatus(api, "available") -> [Buddy, Tweety]
     */
    static List<String> namesByStatus(APIRequestContext api, String status) throws Exception {
        // >>> return new ArrayList<>(); | api.get("/pets", RequestOptions.create().setQueryParam("status", status)); duyệt root.path("data"), add pet.path("name").asText()
        APIResponse res = api.get("/pets", RequestOptions.create().setQueryParam("status", status));
        List<String> names = new ArrayList<>();
        for (JsonNode pet : MAPPER.readTree(res.text()).path("data")) {
            names.add(pet.path("name").asText());
        }
        return names;
        // <<<
    }

    /**
     * 4. Mã lỗi khi pet không tồn tại: đọc error.code của body 404.
     *   errorCodeOf(api, 999) -> "PET_NOT_FOUND"
     */
    static String errorCodeOf(APIRequestContext api, int id) throws Exception {
        // >>> return ""; | MAPPER.readTree(api.get("/pets/" + id).text()).path("error").path("code").asText()
        return MAPPER.readTree(api.get("/pets/" + id).text()).path("error").path("code").asText();
        // <<<
    }

    /**
     * 5. Tạo pet: POST /pets kèm header X-Api-Key và body JSON {name, status}.
     *    status phải là 201, nếu khác thì ném IllegalStateException("Expected 201 but got " + status).
     *    Trả về id của pet mới (data.id).
     *   createPet(api, "Kitty", "available") -> 4 (id kế tiếp)
     */
    static int createPet(APIRequestContext api, String name, String status) throws Exception {
        // >>> return 0; | Map<String, Object> body = new LinkedHashMap<>(); put name, status; api.post("/pets", RequestOptions.create().setHeader("X-Api-Key", API_KEY).setData(body)); kiểm res.status() != 201 thì throw; đọc data.id bằng asInt()
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("name", name);
        body.put("status", status);
        APIResponse res = api.post("/pets", RequestOptions.create().setHeader("X-Api-Key", API_KEY).setData(body));
        if (res.status() != 201) {
            throw new IllegalStateException("Expected 201 but got " + res.status());
        }
        return MAPPER.readTree(res.text()).path("data").path("id").asInt();
        // <<<
    }

    /**
     * 6. Test âm (negative): POST /pets KHÔNG gửi X-Api-Key, trả status.
     *   postWithoutKey(api, "Ghost") -> 401
     */
    static int postWithoutKey(APIRequestContext api, String name) {
        // >>> return 0; | api.post("/pets", RequestOptions.create().setData(Map.of("name", name, "status", "available"))).status()
        return api.post("/pets", RequestOptions.create().setData(Map.of("name", name, "status", "available"))).status();
        // <<<
    }

    /**
     * 7. Chuỗi bước (chain): tạo pet rồi GET lại theo id vừa nhận, trả tên đọc được.
     *    Dùng lại bài 5 và bài 2.
     *   createThenRead(api, "Nemo") -> "Nemo"
     */
    static String createThenRead(APIRequestContext api, String name) throws Exception {
        // >>> return ""; | int id = createPet(api, name, "available"); return petName(api, id);
        int id = createPet(api, name, "available");
        return petName(api, id);
        // <<<
    }

    /**
     * 8. Đếm pet theo status trên toàn bộ danh sách GET /pets (không filter), giữ thứ tự gặp đầu tiên.
     *   -> {available=2, sold=1} (trước khi tạo thêm)
     */
    static Map<String, Integer> countByStatus(APIRequestContext api) throws Exception {
        // >>> return new LinkedHashMap<>(); | duyệt MAPPER.readTree(api.get("/pets").text()).path("data"); map.merge(pet.path("status").asText(), 1, Integer::sum)
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (JsonNode pet : MAPPER.readTree(api.get("/pets").text()).path("data")) {
            counts.merge(pet.path("status").asText(), 1, Integer::sum);
        }
        return counts;
        // <<<
    }

    // ======================= PHẦN CHẠY, KHÔNG CẦN SỬA =======================

    public static void main(String[] args) throws Exception {
        HttpServer server = startFakePetApi();
        String baseUrl = "http://localhost:" + server.getAddress().getPort();
        try (Playwright pw = Playwright.create()) {
            APIRequestContext api = pw.request().newContext(new APIRequest.NewContextOptions().setBaseURL(baseUrl));

            Check.title("API trên " + baseUrl);
            Check.eq("1. statusOf(/pets/1)", 200, () -> statusOf(api, "/pets/1"));
            Check.eq("1. statusOf(/pets/999)", 404, () -> statusOf(api, "/pets/999"));
            Check.eq("2. petName(2)", "Max", () -> petName(api, 2));
            Check.eq("3. namesByStatus(available)", List.of("Buddy", "Tweety"), () -> namesByStatus(api, "available"));
            Check.eq("3. namesByStatus(pending)", List.of(), () -> namesByStatus(api, "pending"));
            Check.eq("4. errorCodeOf(999)", "PET_NOT_FOUND", () -> errorCodeOf(api, 999));
            Check.eq("8. countByStatus (trước khi tạo)", "{available=2, sold=1}", () -> countByStatus(api).toString());
            Check.eq("5. createPet(Kitty)", 4, () -> createPet(api, "Kitty", "available"));
            Check.eq("5. GET lại pet 4", "Kitty", () -> petName(api, 4));
            Check.throwsType("5. createPet tên rỗng -> lỗi 400", IllegalStateException.class, () -> createPet(api, "", "sold"));
            Check.eq("6. postWithoutKey", 401, () -> postWithoutKey(api, "Ghost"));
            Check.eq("7. createThenRead(Nemo)", "Nemo", () -> createThenRead(api, "Nemo"));

            api.dispose();
        } finally {
            server.stop(0);
        }
        Check.summary();
    }

    // ---------------- Server giả (đọc cho biết, không cần sửa) ----------------

    private static final List<ObjectNode> PETS = new ArrayList<>();

    private static HttpServer startFakePetApi() throws IOException {
        PETS.add(pet(1, "Buddy", "available"));
        PETS.add(pet(2, "Max", "sold"));
        PETS.add(pet(3, "Tweety", "available"));
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        server.createContext("/pets", Bai3Api::handle);
        server.start();
        return server;
    }

    private static ObjectNode pet(int id, String name, String status) {
        return MAPPER.createObjectNode().put("id", id).put("name", name).put("status", status);
    }

    private static void handle(HttpExchange ex) throws IOException {
        String method = ex.getRequestMethod();
        String path = ex.getRequestURI().getPath();
        String query = ex.getRequestURI().getQuery();
        ObjectNode out = MAPPER.createObjectNode();
        int code;
        if ("GET".equals(method) && path.equals("/pets")) {
            String status = query != null && query.startsWith("status=") ? query.substring(7) : null;
            ArrayNode data = out.putArray("data");
            PETS.stream().filter(p -> status == null || status.equals(p.path("status").asText())).forEach(data::add);
            code = 200;
        } else if ("GET".equals(method) && path.matches("/pets/\\d+")) {
            int id = Integer.parseInt(path.substring(6));
            ObjectNode found = PETS.stream().filter(p -> p.path("id").asInt() == id).findFirst().orElse(null);
            if (found == null) {
                out.putObject("error").put("code", "PET_NOT_FOUND").put("message", "Pet " + id + " not found");
                code = 404;
            } else {
                out.set("data", found);
                code = 200;
            }
        } else if ("POST".equals(method) && path.equals("/pets")) {
            JsonNode body = MAPPER.readTree(ex.getRequestBody().readAllBytes());
            if (!API_KEY.equals(ex.getRequestHeaders().getFirst("X-Api-Key"))) {
                out.putObject("error").put("code", "UNAUTHORIZED");
                code = 401;
            } else if (body == null || body.path("name").asText().isBlank()) {
                out.putObject("error").put("code", "VALIDATION_ERROR").put("field", "name");
                code = 400;
            } else {
                ObjectNode created = pet(PETS.size() + 1, body.path("name").asText(), body.path("status").asText("available"));
                PETS.add(created);
                out.set("data", created);
                code = 201;
            }
        } else {
            out.putObject("error").put("code", "NOT_FOUND");
            code = 404;
        }
        byte[] bytes = MAPPER.writeValueAsBytes(out);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        ex.sendResponseHeaders(code, bytes.length);
        ex.getResponseBody().write(bytes);
        ex.close();
    }
}
