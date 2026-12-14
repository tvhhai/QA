package javabasic.ch13;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

class Ch13XuLyTest {

    @Test
    @DisplayName("Bai 1: laEmailHopLe")
    void bai1_email() {
        assertTrue(Ch13XuLy.laEmailHopLe("an.nguyen@mail.com"));
        assertTrue(Ch13XuLy.laEmailHopLe("a+b@x.co.uk"));
        for (String sai : new String[] {"an@", "@mail.com", "an@mail", "a b@x.com", ""}) {
            assertFalse(Ch13XuLy.laEmailHopLe(sai), sai);
        }
        assertFalse(Ch13XuLy.laEmailHopLe(null));
    }

    @Test
    @DisplayName("Bai 2: timMaDon")
    void bai2_maDon() {
        assertEquals(List.of("DH0012", "DH0345"), Ch13XuLy.timMaDon("Don DH0012 va DH0345, loi DH12"));
        assertEquals(List.of(), Ch13XuLy.timMaDon("khong co ma, DH12345 la sai"));
        assertEquals(List.of("DH0001"), Ch13XuLy.timMaDon("(DH0001)"));
    }

    @Test
    @DisplayName("Bai 3: taoJson (text block)")
    void bai3_json() {
        assertEquals("{\n  \"ten\": \"An\",\n  \"tuoi\": 20\n}\n", Ch13XuLy.taoJson("An", 20));
    }

    @Test
    @DisplayName("Bai 4: soNgayGiua")
    void bai4_soNgay() {
        assertEquals(59, Ch13XuLy.soNgayGiua("2026-01-01", "2026-03-01"));
        assertEquals(0, Ch13XuLy.soNgayGiua("2026-05-05", "2026-05-05"));
        assertEquals(-1, Ch13XuLy.soNgayGiua("2026-05-05", "2026-05-04"));
        assertEquals(366, Ch13XuLy.soNgayGiua("2024-01-01", "2025-01-01"));
    }

    @Test
    @DisplayName("Bai 5: thuTrongTuan")
    void bai5_thu() {
        assertEquals("Thu Hai", Ch13XuLy.thuTrongTuan("2026-12-14"));
        assertEquals("Chu Nhat", Ch13XuLy.thuTrongTuan("2026-12-20"));
        assertEquals("Thu Bay", Ch13XuLy.thuTrongTuan("2026-12-19"));
    }

    @Test
    @DisplayName("Bai 6: tongCoVat (BigDecimal)")
    void bai6_vat() {
        assertEquals(new BigDecimal("0.33"), Ch13XuLy.tongCoVat(List.of("0.1", "0.2")));
        assertEquals(new BigDecimal("27.50"), Ch13XuLy.tongCoVat(List.of("19.99", "5.01")));
        assertEquals(new BigDecimal("0.00"), Ch13XuLy.tongCoVat(List.of()));
    }

    @Test
    @DisplayName("Bai 7: ngayTuongLai (LocalDate bat bien)")
    void bai7_ngayTuongLai() {
        assertEquals("2026-11-13", Ch13XuLy.ngayTuongLai(LocalDate.of(2026, 11, 10), 3));
        assertEquals("2027-01-01", Ch13XuLy.ngayTuongLai(LocalDate.of(2026, 12, 30), 2));
    }

    @Test
    @DisplayName("Bai 8: cong thang vao ngay 31")
    void bai8_traceCuoiThang() {
        assertEquals("2026-01-31 -> 2026-02-28", Ch13XuLy.traceCuoiThang());
    }
}
