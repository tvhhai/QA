package javabasic.ch05;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;



/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch05MethodChay {
    @Chay.Ten("Bai 1: tong (varargs)")
    void bai1_tong() {
        assertEquals("Ch05Method.tong()", 0, Ch05Method.tong());
        assertEquals("Ch05Method.tong(5)", 5, Ch05Method.tong(5));
        assertEquals("Ch05Method.tong(1, 2, 3)", 6, Ch05Method.tong(1, 2, 3));
        assertEquals("Ch05Method.tong(new int[] {1, 2, 3, 4})", 10, Ch05Method.tong(new int[] {1, 2, 3, 4}));
    }
    @Chay.Ten("Bai 2: lonNhat (overloading)")
    void bai2_lonNhat() {
        assertEquals("Ch05Method.lonNhat(3, 9, 5)", 9, Ch05Method.lonNhat(3, 9, 5));
        assertEquals("Ch05Method.lonNhat(-1, -5, -9)", -1, Ch05Method.lonNhat(-1, -5, -9));
        assertEquals("Ch05Method.lonNhat(1.5, 2.5)", 2.5, Ch05Method.lonNhat(1.5, 2.5), 0.0001);
        assertEquals("Ch05Method.lonNhat(-0.5, -3.0)", -0.5, Ch05Method.lonNhat(-0.5, -3.0), 0.0001);
    }
    @Chay.Ten("Bai 3: ucln (de quy)")
    void bai3_ucln() {
        assertEquals("Ch05Method.ucln(12, 18)", 6, Ch05Method.ucln(12, 18));
        assertEquals("Ch05Method.ucln(17, 5)", 1, Ch05Method.ucln(17, 5));
        assertEquals("Ch05Method.ucln(7, 0)", 7, Ch05Method.ucln(7, 0));
        assertEquals("Ch05Method.ucln(100, 75)", 25, Ch05Method.ucln(100, 75));
    }
    @Chay.Ten("Bai 4: luyThua (de quy)")
    void bai4_luyThua() {
        assertEquals("Ch05Method.luyThua(5, 0)", 1L, Ch05Method.luyThua(5, 0));
        assertEquals("Ch05Method.luyThua(2, 10)", 1024L, Ch05Method.luyThua(2, 10));
        assertEquals("Ch05Method.luyThua(-3, 3)", -27L, Ch05Method.luyThua(-3, 3));
        assertEquals("Ch05Method.luyThua(2, 40)", 1L << 40, Ch05Method.luyThua(2, 40));
        assertThrows("ném lỗi khi chạy: Ch05Method.luyThua(2, -1)", IllegalArgumentException.class, () -> Ch05Method.luyThua(2, -1));
    }
    @Chay.Ten("Bai 5: hoanVi (sua truc tiep mang)")
    void bai5_hoanVi() {
        int[] a = {1, 2, 3};
        Ch05Method.hoanVi(a, 0, 2);
        assertArrayEquals("a", new int[] {3, 2, 1}, a);
        Ch05Method.hoanVi(a, 1, 1);
        assertArrayEquals("a", new int[] {3, 2, 1}, a);
    }
    @Chay.Ten("Bai 6: formatGia (overloading)")
    void bai6_formatGia() {
        assertEquals("Ch05Method.formatGia(12.5)", "12.50 USD", Ch05Method.formatGia(12.5));
        assertEquals("Ch05Method.formatGia(12.5, \"VND\")", "12.50 VND", Ch05Method.formatGia(12.5, "VND"));
        assertEquals("Ch05Method.formatGia(3, \"EUR\")", "3.00 EUR", Ch05Method.formatGia(3, "EUR"));
    }
    @Chay.Ten("Bai 7: byte -> overload int (widening truoc boxing)")
    void bai7_layMoTaCuaByte() {
        assertEquals("Ch05Method.layMoTaCuaByte()", "int", Ch05Method.layMoTaCuaByte());
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch05MethodChay());
    }
}
