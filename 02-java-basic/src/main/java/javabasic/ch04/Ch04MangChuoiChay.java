package javabasic.ch04;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;



/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch04MangChuoiChay {
    @Chay.Ten("Bai 1: timMax")
    void bai1_timMax() {
        assertEquals("Ch04MangChuoi.timMax(new int[] {3, 9, 2})", 9, Ch04MangChuoi.timMax(new int[] {3, 9, 2}));
        assertEquals("Ch04MangChuoi.timMax(new int[] {-5, -1, -9})", -1, Ch04MangChuoi.timMax(new int[] {-5, -1, -9}));
        assertEquals("Ch04MangChuoi.timMax(new int[] {7})", 7, Ch04MangChuoi.timMax(new int[] {7}));
        assertThrows("ném lỗi khi chạy: Ch04MangChuoi.timMax(new int[] {})", IllegalArgumentException.class, () -> Ch04MangChuoi.timMax(new int[] {}));
    }
    @Chay.Ten("Bai 2: daoMang (khong sua mang goc)")
    void bai2_daoMang() {
        int[] goc = {1, 2, 3, 4};
        assertArrayEquals("Ch04MangChuoi.daoMang(goc)", new int[] {4, 3, 2, 1}, Ch04MangChuoi.daoMang(goc));
        assertArrayEquals("goc", new int[] {1, 2, 3, 4}, goc, "mang goc khong duoc bi sua");
        assertArrayEquals("Ch04MangChuoi.daoMang(new int[] {})", new int[] {}, Ch04MangChuoi.daoMang(new int[] {}));
    }
    @Chay.Ten("Bai 3: laPalindrome")
    void bai3_palindrome() {
        assertTrue("Ch04MangChuoi.laPalindrome(\"Madam\")", Ch04MangChuoi.laPalindrome("Madam"));
        assertTrue("Ch04MangChuoi.laPalindrome(\"race car\")", Ch04MangChuoi.laPalindrome("race car"));
        assertTrue("Ch04MangChuoi.laPalindrome(\"\")", Ch04MangChuoi.laPalindrome(""));
        assertFalse("Ch04MangChuoi.laPalindrome(\"A man a plan\")", Ch04MangChuoi.laPalindrome("A man a plan"));
        assertFalse("Ch04MangChuoi.laPalindrome(\"hello\")", Ch04MangChuoi.laPalindrome("hello"));
    }
    @Chay.Ten("Bai 4: demNguyenAm")
    void bai4_nguyenAm() {
        assertEquals("Ch04MangChuoi.demNguyenAm(\"Hello World\")", 3, Ch04MangChuoi.demNguyenAm("Hello World"));
        assertEquals("Ch04MangChuoi.demNguyenAm(\"AEIOU\")", 5, Ch04MangChuoi.demNguyenAm("AEIOU"));
        assertEquals("Ch04MangChuoi.demNguyenAm(\"rhythm\")", 0, Ch04MangChuoi.demNguyenAm("rhythm"));
        assertEquals("Ch04MangChuoi.demNguyenAm(\"\")", 0, Ch04MangChuoi.demNguyenAm(""));
    }
    @Chay.Ten("Bai 5: vietHoaChuDau")
    void bai5_vietHoa() {
        assertEquals("Ch04MangChuoi.vietHoaChuDau(\" nguyen VAN a \")", "Nguyen Van A", Ch04MangChuoi.vietHoaChuDau("  nguyen   VAN a "));
        assertEquals("Ch04MangChuoi.vietHoaChuDau(\"hELLO\")", "Hello", Ch04MangChuoi.vietHoaChuDau("hELLO"));
        assertEquals("Ch04MangChuoi.vietHoaChuDau(\" \")", "", Ch04MangChuoi.vietHoaChuDau("   "));
    }
    @Chay.Ten("Bai 6: laAnagram")
    void bai6_anagram() {
        assertTrue("Ch04MangChuoi.laAnagram(\"Listen\", \"Silent\")", Ch04MangChuoi.laAnagram("Listen", "Silent"));
        assertTrue("Ch04MangChuoi.laAnagram(\"abc\", \"CBA\")", Ch04MangChuoi.laAnagram("abc", "CBA"));
        assertFalse("Ch04MangChuoi.laAnagram(\"abc\", \"abd\")", Ch04MangChuoi.laAnagram("abc", "abd"));
        assertFalse("Ch04MangChuoi.laAnagram(\"aab\", \"ab\")", Ch04MangChuoi.laAnagram("aab", "ab"));
    }
    @Chay.Ten("Bai 7: hoCuoi (trim + split \\s+)")
    void bai7_hoCuoi() {
        assertEquals("Ch04MangChuoi.hoCuoi(\" Minh Van Nguyen \")", "Nguyen", Ch04MangChuoi.hoCuoi(" Minh   Van   Nguyen "));
        assertEquals("Ch04MangChuoi.hoCuoi(\"An\")", "An", Ch04MangChuoi.hoCuoi("An"));
    }
    @Chay.Ten("Bai 8: maHoaDon (String.format)")
    void bai8_maHoaDon() {
        assertEquals("Ch04MangChuoi.maHoaDon(\"qa\", 42)", "INV-QA-0042", Ch04MangChuoi.maHoaDon("qa", 42));
        assertEquals("Ch04MangChuoi.maHoaDon(\"Dev\", 7)", "INV-DEV-0007", Ch04MangChuoi.maHoaDon("Dev", 7));
    }
    @Chay.Ten("Bai 9: chuanHoaTen (String bat bien)")
    void bai9_chuanHoaTen() {
        assertEquals("Ch04MangChuoi.chuanHoaTen(\" qa lead \")", "QA LEAD", Ch04MangChuoi.chuanHoaTen("  qa lead  "));
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch04MangChuoiChay());
    }
}
