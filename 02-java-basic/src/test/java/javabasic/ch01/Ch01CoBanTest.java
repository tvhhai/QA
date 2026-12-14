package javabasic.ch01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch01CoBanTest {

    @Test
    @DisplayName("Bai 1: tinhTuoi")
    void bai1_tinhTuoi() {
        assertEquals(26, Ch01CoBan.tinhTuoi(2000, 2026));
        assertEquals(0, Ch01CoBan.tinhTuoi(2026, 2026));
    }

    @Test
    @DisplayName("Bai 2: trungBinhCong (phai co phan le)")
    void bai2_trungBinhCong() {
        assertEquals(3.5, Ch01CoBan.trungBinhCong(3, 4), 0.0001);
        assertEquals(5.0, Ch01CoBan.trungBinhCong(5, 5), 0.0001);
        assertEquals(-0.5, Ch01CoBan.trungBinhCong(-1, 0), 0.0001);
    }

    @Test
    @DisplayName("Bai 3: doCSangF")
    void bai3_doCSangF() {
        assertEquals(212.0, Ch01CoBan.doCSangF(100), 0.0001);
        assertEquals(32.0, Ch01CoBan.doCSangF(0), 0.0001);
        assertEquals(-40.0, Ch01CoBan.doCSangF(-40), 0.0001);
    }

    @Test
    @DisplayName("Bai 4: doiGiay")
    void bai4_doiGiay() {
        assertEquals("01:02:05", Ch01CoBan.doiGiay(3725));
        assertEquals("00:00:00", Ch01CoBan.doiGiay(0));
        assertEquals("00:01:00", Ch01CoBan.doiGiay(60));
        assertEquals("25:00:00", Ch01CoBan.doiGiay(90000));
    }

    @Test
    @DisplayName("Bai 5: bmi lam tron 1 chu so")
    void bai5_bmi() {
        assertEquals(22.9, Ch01CoBan.bmi(70, 1.75), 0.0001);
        assertEquals(18.5, Ch01CoBan.bmi(60, 1.80), 0.0001);
    }

    @Test
    @DisplayName("Bai 6: soSanhChuoi (== so dia chi, equals so noi dung)")
    void bai6_soSanhChuoi() {
        assertEquals("false / true", Ch01CoBan.soSanhChuoi("Admin", new String("Admin")));
        assertEquals("true / true", Ch01CoBan.soSanhChuoi("Admin", "Admin"));
        assertEquals("false / false", Ch01CoBan.soSanhChuoi("Admin", "admin"));
    }

    @Test
    @DisplayName("Bai 7: isStatusActive (an toan voi null)")
    void bai7_isStatusActive() {
        org.junit.jupiter.api.Assertions.assertFalse(Ch01CoBan.isStatusActive(null));
        org.junit.jupiter.api.Assertions.assertTrue(Ch01CoBan.isStatusActive(" Active "));
        org.junit.jupiter.api.Assertions.assertTrue(Ch01CoBan.isStatusActive("active"));
        org.junit.jupiter.api.Assertions.assertFalse(Ch01CoBan.isStatusActive("Inactive"));
    }
}
