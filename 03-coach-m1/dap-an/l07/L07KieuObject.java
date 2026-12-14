package coachm1.l07;

import java.util.ArrayList;
import java.util.List;

/**
 * LESSON 7 – Xử lý dữ liệu kiểu Object: String.valueOf, Boolean.TRUE.equals, instanceof, ép kiểu, gom lỗi.
 * Chạy:  mvn test -Dtest=L07KieuObjectTest
 *
 * Bối cảnh: dữ liệu đọc từ JSON/Map<String,Object> có thể là String, Integer, Boolean hoặc null.
 * Ép kiểu bừa -> ClassCastException; unbox null -> NullPointerException.
 */
public class L07KieuObject {

    /**
     * Bài 1: Định dạng 1 cặp key/value thành chuỗi:
     *  - value đúng là Boolean.TRUE  -> "key=ENABLED"
     *  - còn lại                     -> "key=" + giá trị dạng chuỗi
     * Ví dụ: ("debug", true) -> "debug=ENABLED"; ("port", 8080) -> "port=8080"; ("x", null) -> "x=null"
     *
     * Hai "vũ khí" an toàn:
     *  - Boolean.TRUE.equals(value): chỉ true khi đúng Boolean true, còn lại (kể cả null, String) là false, không cast, không NPE.
     *  - String.valueOf(value): không bao giờ ném lỗi (null -> "null").
     */
    public static String formatEntry(String key, Object value) {
        if (Boolean.TRUE.equals(value)) {
            return key + "=ENABLED";
        }
        return key + "=" + String.valueOf(value);
    }

    /**
     * Bài 2: rawTags có thể là 1 String ("URGENT") hoặc 1 List<String>. Trả về List<String>.
     *  - String -> List.of(thatString)
     *  - List   -> ép về List<String> (an toàn vì ta biết chắc)
     * Phải dùng instanceof KIỂM TRA TRƯỚC rồi mới ép; ép thẳng (List<String>) "URGENT" -> ClassCastException lúc chạy.
     * Lưu ý: null instanceof X luôn là false.
     */
    @SuppressWarnings("unchecked")
    public static List<String> resolveTags(Object rawTags) {
        if (rawTags instanceof String) {
            return List.of((String) rawTags);
        }
        return (List<String>) rawTags;
    }

    /**
     * Bài 3 (gom lỗi): Kiểm tra từng phần tử của fields; phần tử nào null hoặc rỗng thì ghi lỗi "<index>: empty".
     * KHÔNG ném lỗi ngay ở phần tử đầu tiên; GOM hết vào danh sách, SAU vòng lặp nếu có lỗi mới
     * throw IllegalArgumentException(String.join("\n", errors)).
     * Lợi ích: người gọi thấy HẾT lỗi một lần thay vì sửa từng lỗi một.
     * Ví dụ: ["a", "", null] -> ném lỗi với message "1: empty\n2: empty"
     */
    public static void validateAll(List<String> fields) {
        List<String> errors = new ArrayList<>();
        for (int i = 0; i < fields.size(); i++) {
            String f = fields.get(i);
            if (f == null || f.isEmpty()) {
                errors.add(i + ": empty");
            }
        }
        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(String.join("\n", errors));
        }
    }
}
