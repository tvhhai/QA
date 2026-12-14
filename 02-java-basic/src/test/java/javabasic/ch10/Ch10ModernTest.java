package javabasic.ch10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;
import javabasic.ch10.Ch10Modern.TestCase;
import javabasic.ch10.Ch10Modern.TrangThai;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch10ModernTest {

    private final List<TestCase> ds = List.of(
            new TestCase("dang nhap", TrangThai.PASS, 120),
            new TestCase("dang ky", TrangThai.FAIL, 300),
            new TestCase("thanh toan", TrangThai.FAIL, 950),
            new TestCase("tim kiem", TrangThai.SKIP, 0),
            new TestCase("dang xuat", TrangThai.PASS, 80));

    @Test
    @DisplayName("Bai 1: enum TrangThai")
    void bai1_enum() {
        assertTrue(TrangThai.FAIL.laThatBai());
        assertFalse(TrangThai.PASS.laThatBai());
        assertFalse(TrangThai.SKIP.laThatBai());

        assertEquals(TrangThai.PASS, Ch10Modern.tuChuoi("pass"));
        assertEquals(TrangThai.FAIL, Ch10Modern.tuChuoi("FAIL"));
        assertEquals(TrangThai.SKIP, Ch10Modern.tuChuoi("khong biet"));
        assertEquals(TrangThai.SKIP, Ch10Modern.tuChuoi(null));
    }

    @Test
    @DisplayName("Bai 2: tenCacCaseFail (stream)")
    void bai2_tenFail() {
        assertEquals(List.of("dang ky", "thanh toan"), Ch10Modern.tenCacCaseFail(ds));
        assertEquals(List.of(), Ch10Modern.tenCacCaseFail(List.of()));
    }

    @Test
    @DisplayName("Bai 3: tongBinhPhuongSoChan")
    void bai3_binhPhuong() {
        assertEquals(20, Ch10Modern.tongBinhPhuongSoChan(List.of(1, 2, 3, 4)));
        assertEquals(0, Ch10Modern.tongBinhPhuongSoChan(List.of(1, 3, 5)));
        assertEquals(0, Ch10Modern.tongBinhPhuongSoChan(List.of()));
    }

    @Test
    @DisplayName("Bai 4: demTheoTrangThai (groupingBy)")
    void bai4_demTheoTrangThai() {
        Map<TrangThai, Long> kq = Ch10Modern.demTheoTrangThai(ds);
        assertEquals(Map.of(TrangThai.PASS, 2L, TrangThai.FAIL, 2L, TrangThai.SKIP, 1L), kq);
        assertEquals(Map.of(), Ch10Modern.demTheoTrangThai(List.of()));
    }

    @Test
    @DisplayName("Bai 5: caseChamNhat (Optional)")
    void bai5_chamNhat() {
        assertEquals("thanh toan", Ch10Modern.caseChamNhat(ds).orElseThrow().ten());
        assertTrue(Ch10Modern.caseChamNhat(List.of()).isEmpty());
    }

    @Test
    @DisplayName("Bai 6: loc voi lambda (Predicate)")
    void bai6_loc() {
        assertEquals(List.of(2, 4), Ch10Modern.loc(List.of(1, 2, 3, 4), n -> n % 2 == 0));
        assertEquals(List.of("abc", "de"), Ch10Modern.loc(List.of("a", "abc", "de"), s -> s.length() > 1));
        assertEquals(List.of(), Ch10Modern.loc(List.of(1, 3), n -> n > 5));
    }
}
