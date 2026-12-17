package qa.starter.coach.m4.lesson2;

import java.util.List;

/**
 * M4 Lesson 2, bài 2: bảng test case cho POST /pets (biến loại test thành dữ liệu).
 * KHUNG: điền thân hàm, chạy test, rồi dán vào Coach (nộp code KHÔNG có comment).
 *
 * Mỗi dòng: (id, category, description, expectedStatus). Cần tối thiểu:
 *   POSITIVE   hợp lệ + token learner                 -> 201
 *   VALIDATION JSON hỏng (malformed)                  -> 400
 *   VALIDATION name rỗng                              -> 422
 *   VALIDATION status "lost"                          -> 422
 *   FORMAT     Content-Type text/plain                -> 415
 *   AUTH       không có token                         -> 401
 *   CONFLICT   id 101 đã tồn tại                      -> 409
 * Ví dụ 1 dòng: new ApiTestCase("TC-01", "POSITIVE", "valid pet with learner token", 201)
 */
public class PostPetMatrix {
    public record ApiTestCase(String id, String category, String description, int expectedStatus) {}

    public static List<ApiTestCase> buildPostPetMatrix() {
        return List.of(
                new ApiTestCase("TC-01", "POSITIVE", "valid pet with learner token", 201),
                new ApiTestCase("TC-02", "VALIDATION", "malformed JSON body", 400),
                new ApiTestCase("TC-03", "VALIDATION", "empty name", 422),
                new ApiTestCase("TC-04", "VALIDATION", "status is lost", 422),
                new ApiTestCase("TC-05", "FORMAT", "Content-Type is text/plain", 415),
                new ApiTestCase("TC-06", "AUTH", "request without token", 401),
                new ApiTestCase("TC-07", "CONFLICT", "id 101 already exists", 409));
    }
}
