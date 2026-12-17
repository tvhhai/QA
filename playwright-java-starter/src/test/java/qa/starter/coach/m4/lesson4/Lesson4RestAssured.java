package qa.starter.coach.m4.lesson4;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.notNullValue;

/**
 * M4 Lesson 4: REST Assured (gom 3 bài vào 1 class, giống M3).
 * KHUNG: điền thân hàm (chỗ // TODO), chạy test, rồi dán vào Coach (nộp code KHÔNG có comment).
 *
 * Khung 1 request luôn là 3 khối:
 *   given()  = chuẩn bị (baseUri, header, body)
 *   when()   = hành động (get/post...)
 *   then()   = kiểm tra (statusCode, header, body) rồi extract() nếu cần lấy giá trị ra.
 * Đường dẫn trong REST Assured viết CÓ "/" đầu: post("/pets"). Khác với Playwright ở L3.
 */
public class Lesson4RestAssured {

    /**
     * Bài 1 (khởi động): tạo pet bằng given/when/then.
     *
     * Ví dụ: createPet(base, "alice", token, "Nemo") -> response 201, body {"id":106,"name":"Nemo",...}
     * given: baseUri, header X-Lab-Session, header Authorization "Bearer "+token, contentType JSON,
     *        body(Map.of("name",name,"status","available","category","Fish"))
     * when:  post("/pets")
     * then:  statusCode(201), header("Location", notNullValue()), body("name", equalTo(name)), body("id", notNullValue())
     * Trả về response (dùng .extract().response()).
     */
    public static Response createPet(String baseUri, String session, String token, String name) {
        // TODO 1: given().baseUri(...).header(...).header(...).contentType(ContentType.JSON).body(...)
        // TODO 2: .when().post("/pets")
        // TODO 3: .then().statusCode(201).header("Location", notNullValue()).body("name", equalTo(name)).body("id", notNullValue())
        // TODO 4: .extract().response()
        return null;
    }

    /**
     * Bài 2: gom phần lặp vào RequestSpecification, tạo pet rồi đọc lại (chuỗi 2 request).
     *
     * Ví dụ: createThenRead(base, "alice", token, "Nemo") -> 106
     * Các bước: spec = new RequestSpecBuilder().setBaseUri(..).addHeader("X-Lab-Session", ..).setContentType(JSON).build()
     *   POST /pets dùng given().spec(spec) + Bearer + body -> 201, lấy id bằng extract().path("id")
     *   GET  /pets/{id} dùng given().spec(spec) ... .get("/pets/{id}", id) -> 200, body("id", equalTo(id))
     *   trả về id.
     */
    public static int createThenRead(String baseUri, String session, String token, String name) {
        // TODO 1: dựng RequestSpecification một lần
        // TODO 2: POST /pets với given().spec(spec).header(Authorization).body(...) -> statusCode(201) -> extract().path("id")
        // TODO 3: GET /pets/{id} với path param, statusCode(200), body("id", equalTo(id))
        // TODO 4: return id
        return -1;
    }

    /**
     * Bài 3: lọc, kiểm tra JSON Schema, lấy danh sách tên.
     *
     * Ví dụ với dữ liệu seed: availablePetNames(spec) -> ["Buddy", "Whiskers", "Tweety"]
     * Các bước: given().spec(spec).queryParam("status","available").when().get("/pets")
     *   then: statusCode(200), body(matchesJsonSchemaInClasspath("schemas/pet-list.schema.json")),
     *         body("data.status", everyItem(equalTo("available")))
     *   rồi extract().jsonPath(): getList("data.name", String.class) trả về;
     *   ném AssertionError nếu getInt("pagination.total") nhỏ hơn số phần tử của danh sách.
     */
    public static List<String> availablePetNames(RequestSpecification spec) {
        // TODO 1: GET /pets với queryParam("status","available")
        // TODO 2: then(): statusCode(200), body(matchesJsonSchemaInClasspath(...)), body("data.status", everyItem(...))
        // TODO 3: extract().jsonPath(), getList("data.name", String.class)
        // TODO 4: so sánh getInt("pagination.total") với names.size(), nhỏ hơn thì throw new AssertionError(...)
        return List.of();
    }
}
