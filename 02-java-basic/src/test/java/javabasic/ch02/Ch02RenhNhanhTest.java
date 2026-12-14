package javabasic.ch02;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch02RenhNhanhTest {

    @Test
    @DisplayName("Bai 1: laNamNhuan")
    void bai1_namNhuan() {
        assertTrue(Ch02RenhNhanh.laNamNhuan(2024));
        assertTrue(Ch02RenhNhanh.laNamNhuan(2000));
        assertFalse(Ch02RenhNhanh.laNamNhuan(1900));
        assertFalse(Ch02RenhNhanh.laNamNhuan(2023));
    }

    @Test
    @DisplayName("Bai 2: xepLoai")
    void bai2_xepLoai() {
        assertEquals("GIOI", Ch02RenhNhanh.xepLoai(8));
        assertEquals("GIOI", Ch02RenhNhanh.xepLoai(10));
        assertEquals("KHA", Ch02RenhNhanh.xepLoai(7.9));
        assertEquals("KHA", Ch02RenhNhanh.xepLoai(6.5));
        assertEquals("TRUNG BINH", Ch02RenhNhanh.xepLoai(5));
        assertEquals("YEU", Ch02RenhNhanh.xepLoai(4.9));
        assertEquals("YEU", Ch02RenhNhanh.xepLoai(0));
        assertEquals("KHONG HOP LE", Ch02RenhNhanh.xepLoai(-0.1));
        assertEquals("KHONG HOP LE", Ch02RenhNhanh.xepLoai(10.5));
    }

    @Test
    @DisplayName("Bai 3: soNgayTrongThang")
    void bai3_soNgayTrongThang() {
        assertEquals(31, Ch02RenhNhanh.soNgayTrongThang(1, 2025));
        assertEquals(30, Ch02RenhNhanh.soNgayTrongThang(4, 2025));
        assertEquals(28, Ch02RenhNhanh.soNgayTrongThang(2, 2023));
        assertEquals(29, Ch02RenhNhanh.soNgayTrongThang(2, 2024));
        assertEquals(31, Ch02RenhNhanh.soNgayTrongThang(12, 2025));
        assertThrows(IllegalArgumentException.class, () -> Ch02RenhNhanh.soNgayTrongThang(13, 2025));
        assertThrows(IllegalArgumentException.class, () -> Ch02RenhNhanh.soNgayTrongThang(0, 2025));
    }

    @Test
    @DisplayName("Bai 4: tienDien bac thang")
    void bai4_tienDien() {
        assertEquals(0, Ch02RenhNhanh.tienDien(0));
        assertEquals(90000, Ch02RenhNhanh.tienDien(50));
        assertEquals(190000, Ch02RenhNhanh.tienDien(100));
        assertEquals(240000, Ch02RenhNhanh.tienDien(120));
        assertEquals(54000, Ch02RenhNhanh.tienDien(30));
        assertEquals(192500, Ch02RenhNhanh.tienDien(101));
    }

    @Test
    @DisplayName("Bai 5: chanLe")
    void bai5_chanLe() {
        assertEquals("CHAN", Ch02RenhNhanh.chanLe(4));
        assertEquals("CHAN", Ch02RenhNhanh.chanLe(0));
        assertEquals("LE", Ch02RenhNhanh.chanLe(7));
        assertEquals("LE", Ch02RenhNhanh.chanLe(-3));
    }

    @Test
    @DisplayName("Bai 6: containsSuccess (&& short-circuit)")
    void bai6_containsSuccess() {
        assertFalse(Ch02RenhNhanh.containsSuccess(null));
        assertTrue(Ch02RenhNhanh.containsSuccess("Login Success"));
        assertFalse(Ch02RenhNhanh.containsSuccess("Failed"));
    }

    @Test
    @DisplayName("Bai 7: & don KHONG short-circuit -> NPE voi null")
    void bai7_containsSuccessKhongShortCircuit() {
        assertThrows(NullPointerException.class, () -> Ch02RenhNhanh.containsSuccessKhongShortCircuit(null));
        assertTrue(Ch02RenhNhanh.containsSuccessKhongShortCircuit("Success"));
        assertFalse(Ch02RenhNhanh.containsSuccessKhongShortCircuit("nope"));
    }

    @Test
    @DisplayName("Bai 8: trace x++ + ++x")
    void bai8_traceTangTruocSau() {
        assertEquals("7 12", Ch02RenhNhanh.traceTangTruocSau());
    }
}
