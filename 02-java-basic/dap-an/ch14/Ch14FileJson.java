package javabasic.ch14;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** ĐÁP ÁN chương 14 – thử tự làm trước khi xem! */
public class Ch14FileJson {

    private static final ObjectMapper MAPPER = new ObjectMapper(); // tạo 1 lần dùng lại (thread-safe)

    public static List<String> docDong(Path file) throws IOException {
        return Files.readAllLines(file).stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    public static void ghiDong(Path file, List<String> dong) throws IOException {
        Files.write(file, dong); // mặc định UTF-8, tạo mới/ghi đè
    }

    public static Map<String, Integer> docCsvDiem(Path csv) throws IOException {
        Map<String, Integer> kq = new LinkedHashMap<>();
        boolean dauTien = true;
        for (String dong : Files.readAllLines(csv)) {
            if (dong.isBlank()) continue;
            if (dauTien) { // dòng tiêu đề
                dauTien = false;
                continue;
            }
            String[] cot = dong.split(",");
            kq.put(cot[0].trim(), Integer.parseInt(cot[1].trim()));
        }
        return kq;
    }

    public static String toJson(Map<String, Object> map) throws IOException {
        return MAPPER.writeValueAsString(map);
    }

    public static Map<String, Object> fromJson(String json) {
        try {
            return MAPPER.readValue(json, new TypeReference<Map<String, Object>>() {});
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("JSON khong hop le", e);
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    public @interface ChayThu {}

    public static List<String> timMethodChayThu(Class<?> cls) {
        List<String> ten = new ArrayList<>();
        for (Method m : cls.getDeclaredMethods()) {
            if (m.isAnnotationPresent(ChayThu.class)) ten.add(m.getName());
        }
        Collections.sort(ten);
        return ten;
    }
}
