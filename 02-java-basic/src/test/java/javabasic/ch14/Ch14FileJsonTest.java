package javabasic.ch14;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class Ch14FileJsonTest {

    @TempDir
    Path tmp;

    @Test
    @DisplayName("Bai 1: docDong")
    void bai1_docDong() throws IOException {
        Path f = tmp.resolve("a.txt");
        Files.writeString(f, "  dong 1 \n\n   \ndong 2\n");
        assertEquals(List.of("dong 1", "dong 2"), Ch14FileJson.docDong(f));
    }

    @Test
    @DisplayName("Bai 2: ghiDong (UTF-8, ghi de)")
    void bai2_ghiDong() throws IOException {
        Path f = tmp.resolve("b.txt");
        Ch14FileJson.ghiDong(f, List.of("xin chào", "Việt Nam"));
        assertEquals(List.of("xin chào", "Việt Nam"), Files.readAllLines(f, StandardCharsets.UTF_8));
        Ch14FileJson.ghiDong(f, List.of("moi"));
        assertEquals(List.of("moi"), Files.readAllLines(f));
    }

    @Test
    @DisplayName("Bai 3: docCsvDiem")
    void bai3_csv() throws IOException {
        Path f = tmp.resolve("d.csv");
        Files.writeString(f, "ten,diem\nAn,9\n\nBinh,7\n");
        Map<String, Integer> kq = Ch14FileJson.docCsvDiem(f);
        assertEquals(Map.of("An", 9, "Binh", 7), kq);
        assertEquals(List.of("An", "Binh"), List.copyOf(kq.keySet()), "giu thu tu dong");
    }

    @Test
    @DisplayName("Bai 4: toJson")
    void bai4_toJson() throws IOException {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("a", 1);
        m.put("b", "x");
        m.put("c", List.of(true, 2.5));
        assertEquals("{\"a\":1,\"b\":\"x\",\"c\":[true,2.5]}", Ch14FileJson.toJson(m));
    }

    @Test
    @DisplayName("Bai 5: fromJson")
    void bai5_fromJson() {
        Map<String, Object> m = Ch14FileJson.fromJson("{\"ten\":\"An\",\"tuoi\":20,\"mon\":[\"toan\",\"ly\"]}");
        assertEquals("An", m.get("ten"));
        assertEquals(20, m.get("tuoi"));
        assertEquals(List.of("toan", "ly"), m.get("mon"));
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> Ch14FileJson.fromJson("{khong phai json"));
        assertEquals("JSON khong hop le", e.getMessage());
    }

    /** Class mẫu để test reflection. */
    static class MauThu {
        @Ch14FileJson.ChayThu public void ban() {}
        @Ch14FileJson.ChayThu public void an() {}
        public void khongDanhDau() {}
    }

    @Test
    @DisplayName("Bai 6: timMethodChayThu (reflection)")
    void bai6_reflection() {
        assertEquals(List.of("an", "ban"), Ch14FileJson.timMethodChayThu(MauThu.class));
        assertEquals(List.of(), Ch14FileJson.timMethodChayThu(String.class));
    }
}
