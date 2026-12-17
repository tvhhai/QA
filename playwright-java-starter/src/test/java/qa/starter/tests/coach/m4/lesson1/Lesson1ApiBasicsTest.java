package qa.starter.tests.coach.m4.lesson1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import qa.starter.coach.m4.lesson1.HttpStatusClassifier;
import qa.starter.coach.m4.lesson1.PetPayloadValidator;
import qa.starter.coach.m4.lesson1.SandboxUrlBuilder;

/** Test cho 3 bài Live Coding M4 L1. Chỉ Java thuần, không cần mạng. */
class Lesson1ApiBasicsTest {

    private static final String BASE = "http://host:3000/api/sandbox/api-lab";

    @Test
    void bai1_stripsTrailingSlashAndAppendsPets() {
        assertEquals(BASE + "/pets", SandboxUrlBuilder.buildPetsUrl(BASE + "/", Map.of()));
    }

    @Test
    void bai1_encodesKeysAndValues() {
        Map<String, String> q = new LinkedHashMap<>();
        q.put("status", "available");
        q.put("category", "Sea Fish");
        assertEquals(BASE + "/pets?status=available&category=Sea+Fish",
                SandboxUrlBuilder.buildPetsUrl(BASE + "/", q));
    }

    @Test
    void bai1_skipsBlankAndNullValues() {
        Map<String, String> q = new LinkedHashMap<>();
        q.put("status", "available");
        q.put("sort", "");
        q.put("page", null);
        q.put("tag", "  ");
        assertEquals(BASE + "/pets?status=available", SandboxUrlBuilder.buildPetsUrl(BASE, q));
    }

    @Test
    void bai2_classifiesFamilies() {
        assertEquals("INFORMATIONAL", HttpStatusClassifier.classify(101));
        assertEquals("SUCCESS", HttpStatusClassifier.classify(201));
        assertEquals("SUCCESS", HttpStatusClassifier.classify(299));
        assertEquals("REDIRECT", HttpStatusClassifier.classify(302));
        assertEquals("CLIENT_ERROR", HttpStatusClassifier.classify(422));
        assertEquals("CLIENT_ERROR", HttpStatusClassifier.classify(418));
        assertEquals("SERVER_ERROR", HttpStatusClassifier.classify(503));
        assertEquals("UNKNOWN", HttpStatusClassifier.classify(99));
        assertEquals("UNKNOWN", HttpStatusClassifier.classify(600));
    }

    @Test
    void bai2_retriesOnly429And502To504() {
        for (int s : new int[] { 429, 502, 503, 504 }) {
            assertTrue(HttpStatusClassifier.isRetryable(s), "phải retry " + s);
        }
        for (int s : new int[] { 200, 400, 401, 403, 404, 409, 415, 422, 500 }) {
            assertFalse(HttpStatusClassifier.isRetryable(s), "không retry " + s);
        }
    }

    @Test
    void bai3_validPayloadHasNoErrors() throws Exception {
        assertEquals(List.of(), PetPayloadValidator.validatePet("{\"name\":\"Nemo\",\"status\":\"available\"}"));
        assertEquals(List.of(),
                PetPayloadValidator.validatePet("{\"name\":\"Nemo\",\"status\":\"sold\",\"price\":12.5}"));
    }

    @Test
    void bai3_rejectsMissingBlankOrNonTextName() throws Exception {
        assertEquals(List.of("name is required"),
                PetPayloadValidator.validatePet("{\"name\":\" \",\"status\":\"available\"}"));
        assertEquals(List.of("name is required"),
                PetPayloadValidator.validatePet("{\"status\":\"available\"}"));
        assertEquals(List.of("name is required"),
                PetPayloadValidator.validatePet("{\"name\":123,\"status\":\"available\"}"));
    }

    @Test
    void bai3_enforcesStatusEnum() throws Exception {
        assertEquals(List.of("status must be available|pending|sold"),
                PetPayloadValidator.validatePet("{\"name\":\"Nemo\",\"status\":\"lost\"}"));
    }

    @Test
    void bai3_priceMustBeNumberWhenPresent() throws Exception {
        assertEquals(List.of("price must be a number"),
                PetPayloadValidator.validatePet("{\"name\":\"Nemo\",\"status\":\"sold\",\"price\":\"ten\"}"));
    }
}
