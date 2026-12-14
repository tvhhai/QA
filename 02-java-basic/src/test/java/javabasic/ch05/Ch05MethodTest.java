package javabasic.ch05;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch05MethodTest {

    @Test
    @DisplayName("Bai 1: tong (varargs)")
    void bai1_tong() {
        assertEquals(0, Ch05Method.tong());
        assertEquals(5, Ch05Method.tong(5));
        assertEquals(6, Ch05Method.tong(1, 2, 3));
        assertEquals(10, Ch05Method.tong(new int[] {1, 2, 3, 4}));
    }

    @Test
    @DisplayName("Bai 2: lonNhat (overloading)")
    void bai2_lonNhat() {
        assertEquals(9, Ch05Method.lonNhat(3, 9, 5));
        assertEquals(-1, Ch05Method.lonNhat(-1, -5, -9));
        assertEquals(2.5, Ch05Method.lonNhat(1.5, 2.5), 0.0001);
        assertEquals(-0.5, Ch05Method.lonNhat(-0.5, -3.0), 0.0001);
    }

    @Test
    @DisplayName("Bai 3: ucln (de quy)")
    void bai3_ucln() {
        assertEquals(6, Ch05Method.ucln(12, 18));
        assertEquals(1, Ch05Method.ucln(17, 5));
        assertEquals(7, Ch05Method.ucln(7, 0));
        assertEquals(25, Ch05Method.ucln(100, 75));
    }

    @Test
    @DisplayName("Bai 4: luyThua (de quy)")
    void bai4_luyThua() {
        assertEquals(1L, Ch05Method.luyThua(5, 0));
        assertEquals(1024L, Ch05Method.luyThua(2, 10));
        assertEquals(-27L, Ch05Method.luyThua(-3, 3));
        assertEquals(1L << 40, Ch05Method.luyThua(2, 40));
        assertThrows(IllegalArgumentException.class, () -> Ch05Method.luyThua(2, -1));
    }

    @Test
    @DisplayName("Bai 5: hoanVi (sua truc tiep mang)")
    void bai5_hoanVi() {
        int[] a = {1, 2, 3};
        Ch05Method.hoanVi(a, 0, 2);
        assertArrayEquals(new int[] {3, 2, 1}, a);
        Ch05Method.hoanVi(a, 1, 1);
        assertArrayEquals(new int[] {3, 2, 1}, a);
    }

    @Test
    @DisplayName("Bai 6: formatGia (overloading)")
    void bai6_formatGia() {
        assertEquals("12.50 USD", Ch05Method.formatGia(12.5));
        assertEquals("12.50 VND", Ch05Method.formatGia(12.5, "VND"));
        assertEquals("3.00 EUR", Ch05Method.formatGia(3, "EUR"));
    }

    @Test
    @DisplayName("Bai 7: byte -> overload int (widening truoc boxing)")
    void bai7_layMoTaCuaByte() {
        assertEquals("int", Ch05Method.layMoTaCuaByte());
    }
}
