package javabasic.ch10;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;


import java.util.List;
import java.util.Map;
import javabasic.ch10.Ch10Modern.TestCase;
import javabasic.ch10.Ch10Modern.TrangThai;

/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch10ModernChay {

    private final List<TestCase> ds = List.of(
            new TestCase("dang nhap", TrangThai.PASS, 120),
            new TestCase("dang ky", TrangThai.FAIL, 300),
            new TestCase("thanh toan", TrangThai.FAIL, 950),
            new TestCase("tim kiem", TrangThai.SKIP, 0),
            new TestCase("dang xuat", TrangThai.PASS, 80));
    @Chay.Ten("Bai 1: enum TrangThai")
    void bai1_enum() {
        assertTrue("TrangThai.FAIL.laThatBai()", TrangThai.FAIL.laThatBai());
        assertFalse("TrangThai.PASS.laThatBai()", TrangThai.PASS.laThatBai());
        assertFalse("TrangThai.SKIP.laThatBai()", TrangThai.SKIP.laThatBai());

        assertEquals("Ch10Modern.tuChuoi(\"pass\")", TrangThai.PASS, Ch10Modern.tuChuoi("pass"));
        assertEquals("Ch10Modern.tuChuoi(\"FAIL\")", TrangThai.FAIL, Ch10Modern.tuChuoi("FAIL"));
        assertEquals("Ch10Modern.tuChuoi(\"khong biet\")", TrangThai.SKIP, Ch10Modern.tuChuoi("khong biet"));
        assertEquals("Ch10Modern.tuChuoi(null)", TrangThai.SKIP, Ch10Modern.tuChuoi(null));
    }
    @Chay.Ten("Bai 2: tenCacCaseFail (stream)")
    void bai2_tenFail() {
        assertEquals("Ch10Modern.tenCacCaseFail(ds)", List.of("dang ky", "thanh toan"), Ch10Modern.tenCacCaseFail(ds));
        assertEquals("Ch10Modern.tenCacCaseFail(List.of())", List.of(), Ch10Modern.tenCacCaseFail(List.of()));
    }
    @Chay.Ten("Bai 3: tongBinhPhuongSoChan")
    void bai3_binhPhuong() {
        assertEquals("Ch10Modern.tongBinhPhuongSoChan(List.of(1, 2, 3, 4))", 20, Ch10Modern.tongBinhPhuongSoChan(List.of(1, 2, 3, 4)));
        assertEquals("Ch10Modern.tongBinhPhuongSoChan(List.of(1, 3, 5))", 0, Ch10Modern.tongBinhPhuongSoChan(List.of(1, 3, 5)));
        assertEquals("Ch10Modern.tongBinhPhuongSoChan(List.of())", 0, Ch10Modern.tongBinhPhuongSoChan(List.of()));
    }
    @Chay.Ten("Bai 4: demTheoTrangThai (groupingBy)")
    void bai4_demTheoTrangThai() {
        Map<TrangThai, Long> kq = Ch10Modern.demTheoTrangThai(ds);
        assertEquals("kq", Map.of(TrangThai.PASS, 2L, TrangThai.FAIL, 2L, TrangThai.SKIP, 1L), kq);
        assertEquals("Ch10Modern.demTheoTrangThai(List.of())", Map.of(), Ch10Modern.demTheoTrangThai(List.of()));
    }
    @Chay.Ten("Bai 5: caseChamNhat (Optional)")
    void bai5_chamNhat() {
        assertEquals("Ch10Modern.caseChamNhat(ds).orElseThrow().ten()", "thanh toan", Ch10Modern.caseChamNhat(ds).orElseThrow().ten());
        assertTrue("Ch10Modern.caseChamNhat(List.of()).isEmpty()", Ch10Modern.caseChamNhat(List.of()).isEmpty());
    }
    @Chay.Ten("Bai 6: loc voi lambda (Predicate)")
    void bai6_loc() {
        assertEquals("Ch10Modern.loc(List.of(1, 2, 3, 4), n -> n % 2 == 0)", List.of(2, 4), Ch10Modern.loc(List.of(1, 2, 3, 4), n -> n % 2 == 0));
        assertEquals("Ch10Modern.loc(List.of(\"a\", \"abc\", \"de\"), s -> s.length() > 1)", List.of("abc", "de"), Ch10Modern.loc(List.of("a", "abc", "de"), s -> s.length() > 1));
        assertEquals("Ch10Modern.loc(List.of(1, 3), n -> n > 5)", List.of(), Ch10Modern.loc(List.of(1, 3), n -> n > 5));
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch10ModernChay());
    }
}
