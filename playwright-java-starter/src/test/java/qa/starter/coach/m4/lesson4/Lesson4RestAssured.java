package qa.starter.coach.m4.lesson4;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.notNullValue;

/**
 * M4 Lesson 4: REST Assured. Gom 3 bài vào 1 file, mỗi bài là 1 class con có TÊN và CHỮ KÝ HÀM
 * giống hệt khung Coach (RestAssuredCreatePet, ChainedPetFlow, AvailablePetsQuery).
 * Khi nộp Coach: copy class con của bài đó, bỏ comment, dán thay toàn bộ ô code.
 *
 * Khung 1 request luôn là 3 khối:
 *   given()  = chuẩn bị (baseUri, header, body)
 *   when()   = hành động (get/post...)
 *   then()   = kiểm tra (statusCode, header, body) rồi extract() nếu cần lấy giá trị ra.
 * Đường dẫn trong REST Assured viết CÓ "/" đầu: post("/pets"). Khác với Playwright ở L3.
 */
public class Lesson4RestAssured {

    /** Bài 1: tạo pet bằng given/when/then. Hàm void, kiểm tra sai thì REST Assured tự ném AssertionError. */
    public static class RestAssuredCreatePet {
        public static void createPet(String baseUri, String session, String token, String name) {
            given()
                    .baseUri(baseUri)
                    .header("X-Lab-Session", session)
                    .header("Authorization", "Bearer " + token)
                    .contentType(ContentType.JSON)
                    .body(Map.of("name", name, "status", "available", "category", "Fish"))
            .when()
                    .post("/pets")
            .then()
                    .statusCode(201)
                    .header("Location", notNullValue())
                    .body("name", equalTo(name))
                    .body("id", notNullValue());
        }
    }

    /** Bài 2: gom phần lặp vào RequestSpecification, tạo pet rồi đọc lại. Ví dụ trả 106. */
    public static class ChainedPetFlow {
        public static int createAndRead(String baseUri, String session, String token, String name) {
            RequestSpecification spec = new RequestSpecBuilder()
                    .setBaseUri(baseUri)
                    .addHeader("X-Lab-Session", session)
                    .setContentType(ContentType.JSON)
                    .build();

            int id = given().spec(spec)
                    .header("Authorization", "Bearer " + token)
                    .body(Map.of("name", name, "status", "available", "category", "Fish"))
            .when()
                    .post("/pets")
            .then()
                    .statusCode(201)
                    .extract().path("id");

            given().spec(spec)
            .when()
                    .get("/pets/{id}", id)
            .then()
                    .statusCode(200)
                    .body("id", equalTo(id));

            return id;
        }
    }

    /** Bài 3: lọc, kiểm tra JSON Schema, lấy danh sách tên. Ví dụ seed: ["Buddy", "Whiskers", "Tweety"]. */
    public static class AvailablePetsQuery {
        public static List<String> availablePetNames(RequestSpecification spec) {
            JsonPath json = given().spec(spec)
                    .queryParam("status", "available")
            .when()
                    .get("/pets")
            .then()
                    .statusCode(200)
                    .body(matchesJsonSchemaInClasspath("schemas/pet-list.schema.json"))
                    .body("data.status", everyItem(equalTo("available")))
                    .extract().jsonPath();

            List<String> names = json.getList("data.name", String.class);
            if (json.getInt("pagination.total") < names.size()) {
                throw new AssertionError("pagination.total is less than the number of returned pets");
            }
            return names;
        }
    }
}
