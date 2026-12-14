package javabasic.vidu;

import static javabasic.chay.Chay.vd;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Stream;

/** Ví dụ chương 14 – đọc/ghi file, JSON (Jackson), annotation + reflection. */
public class ViDu14 {

    public record NguoiDung(String ten, int tuoi) {}

    @Retention(RetentionPolicy.RUNTIME)   // nhãn còn tồn tại lúc chạy
    @Target(ElementType.METHOD)           // chỉ gắn được lên method
    public @interface ChayThu {}

    public static class MauThu {
        @ChayThu public void ban() { System.out.println("  (đang chạy ban())"); }
        public void khac() { System.out.println("  (khac() không được chạy)"); }
    }

    public static void main(String[] args) throws Exception {
        vd("ch14#1", "Đọc / ghi file");
        Path thuMuc = Files.createTempDirectory("vidu14");
        Path f = Path.of(thuMuc.toString(), "users.txt");          // ghép đường dẫn

        Files.writeString(f, "xin chào\n");                        // tạo mới / GHI ĐÈ
        System.out.print("readString: " + Files.readString(f));
        Files.write(f, List.of("a", "", "b"));                     // ghi nhiều dòng
        System.out.println("readAllLines: " + Files.readAllLines(f));
        Files.write(f, List.of("c"), StandardOpenOption.APPEND);   // ghi nối thêm
        System.out.println("sau APPEND: " + Files.readAllLines(f));
        System.out.println("exists: " + Files.exists(f));
        try (Stream<String> s = Files.lines(f)) {                  // file lớn: đọc dần, nhớ đóng stream
            s.filter(l -> !l.isBlank()).forEach(System.out::println);
        }
        Files.delete(f);
        System.out.println("sau delete, exists: " + Files.exists(f));
        Files.delete(thuMuc);

        vd("ch14#2", "JSON với Jackson");
        ObjectMapper mapper = new ObjectMapper();          // tạo 1 lần, dùng lại
        String json = mapper.writeValueAsString(new TreeMap<>(Map.of("ten", "An", "tuoi", 20)));
        System.out.println(json);
        Map<String, Object> m = mapper.readValue(json, new TypeReference<Map<String, Object>>() {});
        System.out.println("Map: " + m);
        NguoiDung u = mapper.readValue("{\"ten\":\"An\",\"tuoi\":20}", NguoiDung.class);
        System.out.println("record: " + u);
        System.out.println("readTree.get(\"ten\"): " + mapper.readTree(json).get("ten").asText());
        System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(u));

        vd("ch14#3", "Annotation + reflection (mini JUnit)");
        for (Method me : MauThu.class.getDeclaredMethods()) {
            if (me.isAnnotationPresent(ChayThu.class)) {
                System.out.println("tìm thấy @ChayThu: " + me.getName());
                me.invoke(new MauThu());        // gọi method bằng tên
            }
        }
        System.out.println("tổng method của MauThu: " + Arrays.stream(MauThu.class.getDeclaredMethods()).count());
    }
}
