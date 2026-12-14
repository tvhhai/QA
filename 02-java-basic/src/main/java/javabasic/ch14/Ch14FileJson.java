package javabasic.ch14;

import java.io.IOException;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * CHƯƠNG 14 – Đọc/ghi file (java.nio.file), JSON với Jackson, annotation + reflection (cơ chế đằng sau @Test).
 * Chạy:  mvn test -Dtest=Ch14FileJsonTest
 */
public class Ch14FileJson {

    /**
     * Bài 1: Đọc file văn bản (UTF-8) thành danh sách dòng, BỎ dòng trống/chỉ có khoảng trắng và trim mỗi dòng.
     * Gợi ý: Files.readAllLines(file)
     */
    public static List<String> docDong(Path file) throws IOException {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /**
     * Bài 2: Ghi các dòng vào file (UTF-8), mỗi phần tử một dòng; tạo mới hoặc ghi đè nếu đã có.
     * Gợi ý: Files.write(file, dong)
     */
    public static void ghiDong(Path file, List<String> dong) throws IOException {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /**
     * Bài 3: Đọc CSV có tiêu đề "ten,diem" thành Map ten -> diem, GIỮ thứ tự dòng (LinkedHashMap).
     * Bỏ dòng tiêu đề và dòng trống. Ví dụ file:
     *   ten,diem
     *   An,9
     *   Binh,7
     * -> {An=9, Binh=7}
     */
    public static Map<String, Integer> docCsvDiem(Path csv) throws IOException {
        throw new UnsupportedOperationException("TODO Bai 3");
    }

    /**
     * Bài 4: Map -> chuỗi JSON gọn (không xuống dòng/khoảng trắng thừa), dùng Jackson ObjectMapper.
     * Ví dụ: {a=1, b="x"} (LinkedHashMap) -> {"a":1,"b":"x"}
     * Gợi ý: new ObjectMapper().writeValueAsString(map)
     */
    public static String toJson(Map<String, Object> map) throws IOException {
        throw new UnsupportedOperationException("TODO Bai 4");
    }

    /**
     * Bài 5: Chuỗi JSON -> Map<String,Object> (số nguyên thành Integer, chuỗi thành String, mảng thành List...).
     * JSON sai định dạng -> ném IllegalArgumentException("JSON khong hop le").
     * Gợi ý: new ObjectMapper().readValue(json, new TypeReference<Map<String, Object>>() {});
     *        Jackson ném JsonProcessingException (là một IOException) -> bắt và đổi thành IllegalArgumentException.
     */
    public static Map<String, Object> fromJson(String json) {
        throw new UnsupportedOperationException("TODO Bai 5");
    }

    /** Annotation tự định nghĩa (cho sẵn): "đánh dấu" method sẽ được chạy. Giống cách @Test của JUnit hoạt động. */
    @Retention(RetentionPolicy.RUNTIME) // còn tồn tại lúc chạy -> reflection đọc được
    @Target(ElementType.METHOD)
    public @interface ChayThu {}

    /**
     * Bài 6 (REFLECTION): Trả về TÊN các method được gắn @ChayThu của class, sắp xếp theo bảng chữ cái.
     * Gợi ý: cls.getDeclaredMethods() -> m.isAnnotationPresent(ChayThu.class) -> m.getName()
     */
    public static List<String> timMethodChayThu(Class<?> cls) {
        throw new UnsupportedOperationException("TODO Bai 6");
    }
}
