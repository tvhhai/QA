package qa.starter.coach.m4.lesson1;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * M4 Lesson 1, bài 3: kiểm tra JSON pet bằng Jackson trước khi POST /pets.
 * KHUNG: điền thân hàm, chạy test, rồi dán vào Coach (nộp code KHÔNG có comment).
 * Cấm String.contains/indexOf để soi JSON.
 *
 * Ví dụ:
 *   {"name":"Nemo","status":"available"}           -> []
 *   {"name":" ","status":"available"}              -> ["name is required"]
 *   {"name":"Nemo","status":"lost"}                -> ["status must be available|pending|sold"]
 *   {"name":"Nemo","status":"sold","price":"ten"}  -> ["price must be a number"]
 */
public class PetPayloadValidator {

    public static List<String> validatePet(String json) throws Exception {
        List<String> errors = new ArrayList<>();
        // TODO 1: parse json thành JsonNode bằng new ObjectMapper().readTree(json)
        // TODO 2: name phải có, là chuỗi, không rỗng -> "name is required"
        // TODO 3: status phải là available|pending|sold -> "status must be available|pending|sold"
        // TODO 4: price nếu có phải là số -> "price must be a number"
        return errors;
    }
}
