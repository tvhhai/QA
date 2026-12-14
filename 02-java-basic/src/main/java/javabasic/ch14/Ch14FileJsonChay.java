package javabasic.ch14;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch14FileJsonChay {

    Path tmp;

    void setUp() throws Exception {
        tmp = java.nio.file.Files.createTempDirectory("chay");   // thư mục tạm cho mỗi bài
    }
    @Chay.Ten("Bai 1: docDong")
    void bai1_docDong() throws IOException {
        Path f = tmp.resolve("a.txt");
        Files.writeString(f, "  dong 1 \n\n   \ndong 2\n");
        assertEquals("Ch14FileJson.docDong(f)", List.of("dong 1", "dong 2"), Ch14FileJson.docDong(f));
    }
    @Chay.Ten("Bai 2: ghiDong (UTF-8, ghi de)")
    void bai2_ghiDong() throws IOException {
        Path f = tmp.resolve("b.txt");
        Ch14FileJson.ghiDong(f, List.of("xin chào", "Việt Nam"));
        assertEquals("Files.readAllLines(f, StandardCharsets.UTF_8)", List.of("xin chào", "Việt Nam"), Files.readAllLines(f, StandardCharsets.UTF_8));
        Ch14FileJson.ghiDong(f, List.of("moi"));
        assertEquals("Files.readAllLines(f)", List.of("moi"), Files.readAllLines(f));
    }
    @Chay.Ten("Bai 3: docCsvDiem")
    void bai3_csv() throws IOException {
        Path f = tmp.resolve("d.csv");
        Files.writeString(f, "ten,diem\nAn,9\n\nBinh,7\n");
        Map<String, Integer> kq = Ch14FileJson.docCsvDiem(f);
        assertEquals("kq", Map.of("An", 9, "Binh", 7), kq);
        assertEquals("List.copyOf(kq.keySet())", List.of("An", "Binh"), List.copyOf(kq.keySet()), "giu thu tu dong");
    }
    @Chay.Ten("Bai 4: toJson")
    void bai4_toJson() throws IOException {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("a", 1);
        m.put("b", "x");
        m.put("c", List.of(true, 2.5));
        assertEquals("Ch14FileJson.toJson(m)", "{\"a\":1,\"b\":\"x\",\"c\":[true,2.5]}", Ch14FileJson.toJson(m));
    }
    @Chay.Ten("Bai 5: fromJson")
    void bai5_fromJson() {
        Map<String, Object> m = Ch14FileJson.fromJson("{\"ten\":\"An\",\"tuoi\":20,\"mon\":[\"toan\",\"ly\"]}");
        assertEquals("m.get(\"ten\")", "An", m.get("ten"));
        assertEquals("m.get(\"tuoi\")", 20, m.get("tuoi"));
        assertEquals("m.get(\"mon\")", List.of("toan", "ly"), m.get("mon"));
        IllegalArgumentException e = assertThrows("ném lỗi khi chạy: Ch14FileJson.fromJson(\"{khong phai json\")", IllegalArgumentException.class, () -> Ch14FileJson.fromJson("{khong phai json"));
        assertEquals("e.getMessage()", "JSON khong hop le", e.getMessage());
    }

    /** Class mẫu để test reflection. */
    static class MauThu {
        @Ch14FileJson.ChayThu public void ban() {}
        @Ch14FileJson.ChayThu public void an() {}
        public void khongDanhDau() {}
    }
    @Chay.Ten("Bai 6: timMethodChayThu (reflection)")
    void bai6_reflection() {
        assertEquals("Ch14FileJson.timMethodChayThu(MauThu.class)", List.of("an", "ban"), Ch14FileJson.timMethodChayThu(MauThu.class));
        assertEquals("Ch14FileJson.timMethodChayThu(String.class)", List.of(), Ch14FileJson.timMethodChayThu(String.class));
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch14FileJsonChay());
    }
}
