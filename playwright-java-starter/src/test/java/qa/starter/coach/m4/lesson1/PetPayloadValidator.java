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
        System.out.println("[B0] Nhan JSON: " + json);

        JsonNode root = new ObjectMapper().readTree(json);
        System.out.println("[B1] Da parse thanh cay JSON: " + root);

        JsonNode name = root.get("name");
        boolean nameOk = name != null && name.isTextual() && !name.asText().isBlank();
        System.out.println("[B2] name = " + name + " -> hop le? " + nameOk);
        if (!nameOk) {
            errors.add("name is required");
        }

        JsonNode status = root.get("status");
        boolean statusOk = status != null && status.isTextual()
                && Set.of("available", "pending", "sold").contains(status.asText());
        System.out.println("[B3] status = " + status + " -> hop le? " + statusOk);
        if (!statusOk) {
            errors.add("status must be available|pending|sold");
        }

        JsonNode price = root.get("price");
        boolean priceOk = price == null || price.isNumber();
        System.out.println("[B4] price = " + price + " -> hop le? " + priceOk);
        if (!priceOk) {
            errors.add("price must be a number");
        }

        System.out.println("[B5] Ket qua: " + errors);
        return errors;
    }
}
