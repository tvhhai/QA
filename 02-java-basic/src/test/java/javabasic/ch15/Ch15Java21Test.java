package javabasic.ch15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import javabasic.ch15.Ch15Java21.ChuNhat;
import javabasic.ch15.Ch15Java21.Diem;
import javabasic.ch15.Ch15Java21.TamGiac;
import javabasic.ch15.Ch15Java21.Tron;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch15Java21Test {

    @Test
    @DisplayName("Bai 1: moTa (instanceof pattern)")
    void bai1_moTa() {
        assertEquals("so nguyen 5", Ch15Java21.moTa(5));
        assertEquals("chuoi dai 3", Ch15Java21.moTa("abc"));
        assertEquals("khac", Ch15Java21.moTa(2.5));
        assertEquals("khac", Ch15Java21.moTa(null));
    }

    @Test
    @DisplayName("Bai 2: dienTich (switch + sealed)")
    void bai2_dienTich() {
        assertEquals(Math.PI * 4, Ch15Java21.dienTich(new Tron(2)), 0.0001);
        assertEquals(12, Ch15Java21.dienTich(new ChuNhat(3, 4)), 0.0001);
        assertEquals(6, Ch15Java21.dienTich(new TamGiac(3, 4)), 0.0001);
    }

    @Test
    @DisplayName("Bai 3: phanLoai (record pattern, guard, case null)")
    void bai3_phanLoai() {
        assertEquals("null", Ch15Java21.phanLoai(null));
        assertEquals("goc toa do", Ch15Java21.phanLoai(new Diem(0, 0)));
        assertEquals("tren truc", Ch15Java21.phanLoai(new Diem(0, 5)));
        assertEquals("tren truc", Ch15Java21.phanLoai(new Diem(7, 0)));
        assertEquals("diem thuong", Ch15Java21.phanLoai(new Diem(1, 2)));
        assertEquals("khong phai diem", Ch15Java21.phanLoai("abc"));
    }

    @Test
    @DisplayName("Bai 4: Sequenced collections")
    void bai4_sequenced() {
        assertEquals("c", Ch15Java21.phanTuCuoi(List.of("a", "b", "c")));
        assertThrows(NoSuchElementException.class, () -> Ch15Java21.phanTuCuoi(List.of()));

        List<Integer> goc = new ArrayList<>(List.of(1, 2, 3));
        List<Integer> d = Ch15Java21.dao(goc);
        assertEquals(List.of(3, 2, 1), d);
        assertEquals(List.of(1, 2, 3), goc, "khong sua danh sach goc");
        d.add(99); // phai la ban sao co the sua duoc, khong phai view
        assertEquals(List.of(1, 2, 3), goc);
    }

    @Test
    @DisplayName("Bai 5: virtual threads")
    void bai5_virtualThreads() {
        assertEquals(1000, Ch15Java21.demSongSong(1000));
        assertEquals(0, Ch15Java21.demSongSong(0));
        assertEquals(10_000, Ch15Java21.demSongSong(10_000));
    }

    @Test
    @DisplayName("Bai 6: CompletableFuture giu thu tu")
    void bai6_completableFuture() {
        assertEquals(List.of(1, 4, 9, 16), Ch15Java21.binhPhuongSongSong(List.of(1, 2, 3, 4)));
        assertEquals(List.of(), Ch15Java21.binhPhuongSongSong(List.of()));
    }

    @Test
    @DisplayName("Bai 7: docVungHoacMacDinh (-Dapp.region)")
    void bai7_docVung() {
        try {
            System.clearProperty("app.region");
            assertEquals("us-east", Ch15Java21.docVungHoacMacDinh("us-east"));
            System.setProperty("app.region", "apac");
            assertEquals("apac", Ch15Java21.docVungHoacMacDinh("us-east"));
        } finally {
            System.clearProperty("app.region"); // tra lai nhu cu cho cac test khac
        }
    }

    @Test
    @DisplayName("Bai 8: ThreadLocal - moi thread mot ban rieng")
    void bai8_threadLocal() throws Exception {
        Ch15Java21.NguCanhRequest.setTraceId("main-1");
        try {
            java.util.concurrent.atomic.AtomicReference<String> thayOThreadKhac =
                    new java.util.concurrent.atomic.AtomicReference<>("chua-chay");
            Thread t = new Thread(() -> thayOThreadKhac.set(Ch15Java21.NguCanhRequest.getTraceId()));
            t.start();
            t.join();
            org.junit.jupiter.api.Assertions.assertNull(thayOThreadKhac.get());
            assertEquals("main-1", Ch15Java21.NguCanhRequest.getTraceId());
        } finally {
            Ch15Java21.NguCanhRequest.clear();
        }
        org.junit.jupiter.api.Assertions.assertNull(Ch15Java21.NguCanhRequest.getTraceId());
    }
}
