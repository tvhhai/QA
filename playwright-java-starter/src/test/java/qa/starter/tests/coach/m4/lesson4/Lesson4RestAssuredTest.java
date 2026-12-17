package qa.starter.tests.coach.m4.lesson4;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import qa.starter.coach.m4.lesson4.Lesson4RestAssured;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasItem;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Chạy: mvn test -Dtest=Lesson4RestAssuredTest
 * Một bài: -Dtest=Lesson4RestAssuredTest#bai1*   (bai2*, bai3*)
 * Test gọi thật vào sandbox với session riêng "m4-l4-test" và /reset trước mỗi test.
 * Test sẽ FAIL cho tới khi bạn điền thân hàm trong Lesson4RestAssured.
 */
class Lesson4RestAssuredTest {

    private static final String BASE = "http://11.11.7.37:3000/api/sandbox/api-lab";
    private static final String SESSION = "m4-l4-test";

    private RequestSpecification spec;
    private String learnerToken;

    @BeforeEach
    void resetAndLogin() {
        spec = new RequestSpecBuilder()
                .setBaseUri(BASE)
                .addHeader("X-Lab-Session", SESSION)
                .setContentType(ContentType.JSON)
                .build();
        given().spec(spec).when().post("/reset").then().statusCode(200);
        learnerToken = given().spec(spec)
                .body(Map.of("username", "learner", "password", "lab-password"))
                .when().post("/auth/token")
                .then().statusCode(200)
                .extract().path("accessToken");
    }

    @Test
    void bai1_createsPetAndChecksResponse() {
        Lesson4RestAssured.RestAssuredCreatePet.createPet(BASE, SESSION, learnerToken, "Nemo");
        Response res = given().spec(spec).when().get("/pets/106");
        assertEquals(200, res.statusCode(), "createPet phải tạo ra pet id 106");
        assertEquals("Nemo", res.path("name"));
        assertEquals("Fish", res.path("category"));
    }

    @Test
    void bai1_failsWhenTokenIsWrong() {
        assertThrows(AssertionError.class,
                () -> Lesson4RestAssured.RestAssuredCreatePet.createPet(BASE, SESSION, "token-sai", "Nemo"));
    }

    @Test
    void bai2_createsThenReadsBack() {
        int id = Lesson4RestAssured.ChainedPetFlow.createAndRead(BASE, SESSION, learnerToken, "Nemo-2");
        assertTrue(id > 101, "id mới phải lớn hơn id seed, nhận được " + id);
        given().spec(spec).when().get("/pets/{id}", id)
                .then().statusCode(200).extract().path("name");
        assertEquals("Nemo-2", given().spec(spec).when().get("/pets/{id}", id).path("name"));
    }

    @Test
    void bai3_returnsAvailableNames() {
        assertEquals(List.of("Buddy", "Whiskers", "Tweety"), Lesson4RestAssured.AvailablePetsQuery.availablePetNames(spec));
    }

    @Test
    void bai3_changesWhenAPetIsSold() {
        given().spec(spec).header("Authorization", "Bearer " + learnerToken)
                .body(Map.of("status", "sold")).when().patch("/pets/101").then().statusCode(200);
        assertEquals(List.of("Whiskers", "Tweety"), Lesson4RestAssured.AvailablePetsQuery.availablePetNames(spec));
    }

    // ===== Demo: kiểm chứng các điều Q&A và Checkpoint nói (không phải bài tập) =====
    @Test
    void demo_hamcrestEveryItemAndHasItem() {
        given().spec(spec).queryParam("status", "available")
                .when().get("/pets")
                .then().statusCode(200)
                .body("data.status", everyItem(equalTo("available")))
                .body("data.name", hasItem("Buddy"));
    }

    @Test
    void demo_schemaFileIsReadFromTestClasspath() {
        given().spec(spec).when().get("/pets")
                .then().statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/pet-list.schema.json"));
    }

    @Test
    void demo_extractPathGivesTheNewId() {
        int id = given().spec(spec).header("Authorization", "Bearer " + learnerToken)
                .body(Map.of("name", "Demo", "status", "available", "category", "Fish"))
                .when().post("/pets")
                .then().statusCode(201)
                .extract().path("id");
        System.out.println("[demo] extract().path(\"id\") = " + id);
        assertTrue(id > 101);
    }
}
