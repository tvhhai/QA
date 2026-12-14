package javabasic.ch15;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;


import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import javabasic.ch15.Ch15Java21.ChuNhat;
import javabasic.ch15.Ch15Java21.Diem;
import javabasic.ch15.Ch15Java21.TamGiac;
import javabasic.ch15.Ch15Java21.Tron;

/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch15Java21Chay {
    @Chay.Ten("Bai 1: moTa (instanceof pattern)")
    void bai1_moTa() {
        assertEquals("Ch15Java21.moTa(5)", "so nguyen 5", Ch15Java21.moTa(5));
        assertEquals("Ch15Java21.moTa(\"abc\")", "chuoi dai 3", Ch15Java21.moTa("abc"));
        assertEquals("Ch15Java21.moTa(2.5)", "khac", Ch15Java21.moTa(2.5));
        assertEquals("Ch15Java21.moTa(null)", "khac", Ch15Java21.moTa(null));
    }
    @Chay.Ten("Bai 2: dienTich (switch + sealed)")
    void bai2_dienTich() {
        assertEquals("Ch15Java21.dienTich(new Tron(2))", Math.PI * 4, Ch15Java21.dienTich(new Tron(2)), 0.0001);
        assertEquals("Ch15Java21.dienTich(new ChuNhat(3, 4))", 12, Ch15Java21.dienTich(new ChuNhat(3, 4)), 0.0001);
        assertEquals("Ch15Java21.dienTich(new TamGiac(3, 4))", 6, Ch15Java21.dienTich(new TamGiac(3, 4)), 0.0001);
    }
    @Chay.Ten("Bai 3: phanLoai (record pattern, guard, case null)")
    void bai3_phanLoai() {
        assertEquals("Ch15Java21.phanLoai(null)", "null", Ch15Java21.phanLoai(null));
        assertEquals("Ch15Java21.phanLoai(new Diem(0, 0))", "goc toa do", Ch15Java21.phanLoai(new Diem(0, 0)));
        assertEquals("Ch15Java21.phanLoai(new Diem(0, 5))", "tren truc", Ch15Java21.phanLoai(new Diem(0, 5)));
        assertEquals("Ch15Java21.phanLoai(new Diem(7, 0))", "tren truc", Ch15Java21.phanLoai(new Diem(7, 0)));
        assertEquals("Ch15Java21.phanLoai(new Diem(1, 2))", "diem thuong", Ch15Java21.phanLoai(new Diem(1, 2)));
        assertEquals("Ch15Java21.phanLoai(\"abc\")", "khong phai diem", Ch15Java21.phanLoai("abc"));
    }
    @Chay.Ten("Bai 4: Sequenced collections")
    void bai4_sequenced() {
        assertEquals("Ch15Java21.phanTuCuoi(List.of(\"a\", \"b\", \"c\"))", "c", Ch15Java21.phanTuCuoi(List.of("a", "b", "c")));
        assertThrows("ném lỗi khi chạy: Ch15Java21.phanTuCuoi(List.of())", NoSuchElementException.class, () -> Ch15Java21.phanTuCuoi(List.of()));

        List<Integer> goc = new ArrayList<>(List.of(1, 2, 3));
        List<Integer> d = Ch15Java21.dao(goc);
        assertEquals("d", List.of(3, 2, 1), d);
        assertEquals("goc", List.of(1, 2, 3), goc, "khong sua danh sach goc");
        d.add(99); // phai la ban sao co the sua duoc, khong phai view
        assertEquals("goc", List.of(1, 2, 3), goc);
    }
    @Chay.Ten("Bai 5: virtual threads")
    void bai5_virtualThreads() {
        assertEquals("Ch15Java21.demSongSong(1000)", 1000, Ch15Java21.demSongSong(1000));
        assertEquals("Ch15Java21.demSongSong(0)", 0, Ch15Java21.demSongSong(0));
        assertEquals("Ch15Java21.demSongSong(10_000)", 10_000, Ch15Java21.demSongSong(10_000));
    }
    @Chay.Ten("Bai 6: CompletableFuture giu thu tu")
    void bai6_completableFuture() {
        assertEquals("Ch15Java21.binhPhuongSongSong(List.of(1, 2, 3, 4))", List.of(1, 4, 9, 16), Ch15Java21.binhPhuongSongSong(List.of(1, 2, 3, 4)));
        assertEquals("Ch15Java21.binhPhuongSongSong(List.of())", List.of(), Ch15Java21.binhPhuongSongSong(List.of()));
    }
    @Chay.Ten("Bai 7: docVungHoacMacDinh (-Dapp.region)")
    void bai7_docVung() {
        try {
            System.clearProperty("app.region");
            assertEquals("Ch15Java21.docVungHoacMacDinh(\"us-east\")", "us-east", Ch15Java21.docVungHoacMacDinh("us-east"));
            System.setProperty("app.region", "apac");
            assertEquals("Ch15Java21.docVungHoacMacDinh(\"us-east\")", "apac", Ch15Java21.docVungHoacMacDinh("us-east"));
        } finally {
            System.clearProperty("app.region"); // tra lai nhu cu cho cac test khac
        }
    }
    @Chay.Ten("Bai 8: ThreadLocal - moi thread mot ban rieng")
    void bai8_threadLocal() throws Exception {
        Ch15Java21.NguCanhRequest.setTraceId("main-1");
        try {
            java.util.concurrent.atomic.AtomicReference<String> thayOThreadKhac =
                    new java.util.concurrent.atomic.AtomicReference<>("chua-chay");
            Thread t = new Thread(() -> thayOThreadKhac.set(Ch15Java21.NguCanhRequest.getTraceId()));
            t.start();
            t.join();
            assertNull("thayOThreadKhac.get()", thayOThreadKhac.get());
            assertEquals("Ch15Java21.NguCanhRequest.getTraceId()", "main-1", Ch15Java21.NguCanhRequest.getTraceId());
        } finally {
            Ch15Java21.NguCanhRequest.clear();
        }
        assertNull("Ch15Java21.NguCanhRequest.getTraceId()", Ch15Java21.NguCanhRequest.getTraceId());
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch15Java21Chay());
    }
}
