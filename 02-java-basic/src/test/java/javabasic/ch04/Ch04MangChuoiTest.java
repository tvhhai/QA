package javabasic.ch04;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch04MangChuoiTest {

    @Test
    @DisplayName("Bai 1: timMax")
    void bai1_timMax() {
        assertEquals(9, Ch04MangChuoi.timMax(new int[] {3, 9, 2}));
        assertEquals(-1, Ch04MangChuoi.timMax(new int[] {-5, -1, -9}));
        assertEquals(7, Ch04MangChuoi.timMax(new int[] {7}));
        assertThrows(IllegalArgumentException.class, () -> Ch04MangChuoi.timMax(new int[] {}));
    }

    @Test
    @DisplayName("Bai 2: daoMang (khong sua mang goc)")
    void bai2_daoMang() {
        int[] goc = {1, 2, 3, 4};
        assertArrayEquals(new int[] {4, 3, 2, 1}, Ch04MangChuoi.daoMang(goc));
        assertArrayEquals(new int[] {1, 2, 3, 4}, goc, "mang goc khong duoc bi sua");
        assertArrayEquals(new int[] {}, Ch04MangChuoi.daoMang(new int[] {}));
    }

    @Test
    @DisplayName("Bai 3: laPalindrome")
    void bai3_palindrome() {
        assertTrue(Ch04MangChuoi.laPalindrome("Madam"));
        assertTrue(Ch04MangChuoi.laPalindrome("race car"));
        assertTrue(Ch04MangChuoi.laPalindrome(""));
        assertFalse(Ch04MangChuoi.laPalindrome("A man a plan"));
        assertFalse(Ch04MangChuoi.laPalindrome("hello"));
    }

    @Test
    @DisplayName("Bai 4: demNguyenAm")
    void bai4_nguyenAm() {
        assertEquals(3, Ch04MangChuoi.demNguyenAm("Hello World"));
        assertEquals(5, Ch04MangChuoi.demNguyenAm("AEIOU"));
        assertEquals(0, Ch04MangChuoi.demNguyenAm("rhythm"));
        assertEquals(0, Ch04MangChuoi.demNguyenAm(""));
    }

    @Test
    @DisplayName("Bai 5: vietHoaChuDau")
    void bai5_vietHoa() {
        assertEquals("Nguyen Van A", Ch04MangChuoi.vietHoaChuDau("  nguyen   VAN a "));
        assertEquals("Hello", Ch04MangChuoi.vietHoaChuDau("hELLO"));
        assertEquals("", Ch04MangChuoi.vietHoaChuDau("   "));
    }

    @Test
    @DisplayName("Bai 6: laAnagram")
    void bai6_anagram() {
        assertTrue(Ch04MangChuoi.laAnagram("Listen", "Silent"));
        assertTrue(Ch04MangChuoi.laAnagram("abc", "CBA"));
        assertFalse(Ch04MangChuoi.laAnagram("abc", "abd"));
        assertFalse(Ch04MangChuoi.laAnagram("aab", "ab"));
    }

    @Test
    @DisplayName("Bai 7: hoCuoi (trim + split \\s+)")
    void bai7_hoCuoi() {
        assertEquals("Nguyen", Ch04MangChuoi.hoCuoi(" Minh   Van   Nguyen "));
        assertEquals("An", Ch04MangChuoi.hoCuoi("An"));
    }

    @Test
    @DisplayName("Bai 8: maHoaDon (String.format)")
    void bai8_maHoaDon() {
        assertEquals("INV-QA-0042", Ch04MangChuoi.maHoaDon("qa", 42));
        assertEquals("INV-DEV-0007", Ch04MangChuoi.maHoaDon("Dev", 7));
    }

    @Test
    @DisplayName("Bai 9: chuanHoaTen (String bat bien)")
    void bai9_chuanHoaTen() {
        assertEquals("QA LEAD", Ch04MangChuoi.chuanHoaTen("  qa lead  "));
    }
}
