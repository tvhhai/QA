package javabasic.ch03;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;


import java.util.List;

/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch03VongLapChay {
    @Chay.Ten("Bai 1: tongTu1DenN")
    void bai1_tong() {
        assertEquals("Ch03VongLap.tongTu1DenN(5)", 15, Ch03VongLap.tongTu1DenN(5));
        assertEquals("Ch03VongLap.tongTu1DenN(1)", 1, Ch03VongLap.tongTu1DenN(1));
        assertEquals("Ch03VongLap.tongTu1DenN(0)", 0, Ch03VongLap.tongTu1DenN(0));
        assertEquals("Ch03VongLap.tongTu1DenN(-4)", 0, Ch03VongLap.tongTu1DenN(-4));
        assertEquals("Ch03VongLap.tongTu1DenN(100)", 5050, Ch03VongLap.tongTu1DenN(100));
    }
    @Chay.Ten("Bai 2: giaiThua")
    void bai2_giaiThua() {
        assertEquals("Ch03VongLap.giaiThua(0)", 1L, Ch03VongLap.giaiThua(0));
        assertEquals("Ch03VongLap.giaiThua(1)", 1L, Ch03VongLap.giaiThua(1));
        assertEquals("Ch03VongLap.giaiThua(5)", 120L, Ch03VongLap.giaiThua(5));
        assertEquals("Ch03VongLap.giaiThua(10)", 3628800L, Ch03VongLap.giaiThua(10));
        assertEquals("Ch03VongLap.giaiThua(20)", 2432902008176640000L, Ch03VongLap.giaiThua(20));
        assertThrows("ném lỗi khi chạy: Ch03VongLap.giaiThua(-1)", IllegalArgumentException.class, () -> Ch03VongLap.giaiThua(-1));
    }
    @Chay.Ten("Bai 3: laSoNguyenTo")
    void bai3_nguyenTo() {
        for (int p : new int[] {2, 3, 5, 7, 11, 13, 97, 7919}) assertTrue("Ch03VongLap.laSoNguyenTo(p)", Ch03VongLap.laSoNguyenTo(p), p + " phai la so nguyen to");
        for (int c : new int[] {-5, 0, 1, 4, 9, 15, 100, 7917}) assertFalse("Ch03VongLap.laSoNguyenTo(c)", Ch03VongLap.laSoNguyenTo(c), c + " khong phai so nguyen to");
    }
    @Chay.Ten("Bai 4: fizzBuzz")
    void bai4_fizzBuzz() {
        assertEquals("Ch03VongLap.fizzBuzz(0)", "", Ch03VongLap.fizzBuzz(0));
        assertEquals("Ch03VongLap.fizzBuzz(1)", "1", Ch03VongLap.fizzBuzz(1));
        assertEquals("Ch03VongLap.fizzBuzz(5)", "1,2,Fizz,4,Buzz", Ch03VongLap.fizzBuzz(5));
        assertEquals("Ch03VongLap.fizzBuzz(15)", "1,2,Fizz,4,Buzz,Fizz,7,8,Fizz,Buzz,11,Fizz,13,14,FizzBuzz", Ch03VongLap.fizzBuzz(15));
    }
    @Chay.Ten("Bai 5: tongChuSo")
    void bai5_tongChuSo() {
        assertEquals("Ch03VongLap.tongChuSo(12345)", 15, Ch03VongLap.tongChuSo(12345));
        assertEquals("Ch03VongLap.tongChuSo(0)", 0, Ch03VongLap.tongChuSo(0));
        assertEquals("Ch03VongLap.tongChuSo(9)", 9, Ch03VongLap.tongChuSo(9));
        assertEquals("Ch03VongLap.tongChuSo(1000)", 1, Ch03VongLap.tongChuSo(1000));
    }
    @Chay.Ten("Bai 6: fibonacci")
    void bai6_fibonacci() {
        assertEquals("Ch03VongLap.fibonacci(0)", 0L, Ch03VongLap.fibonacci(0));
        assertEquals("Ch03VongLap.fibonacci(1)", 1L, Ch03VongLap.fibonacci(1));
        assertEquals("Ch03VongLap.fibonacci(2)", 1L, Ch03VongLap.fibonacci(2));
        assertEquals("Ch03VongLap.fibonacci(10)", 55L, Ch03VongLap.fibonacci(10));
        assertEquals("Ch03VongLap.fibonacci(50)", 12586269025L, Ch03VongLap.fibonacci(50));
    }
    @Chay.Ten("Bai 7: trace break/continue")
    void bai7_traceBreakContinue() {
        assertEquals("Ch03VongLap.traceBreakContinue()", "0 1 3 Done:4", Ch03VongLap.traceBreakContinue());
    }
    @Chay.Ten("Bai 8: switch fall-through")
    void bai8_traceSwitchFallThrough() {
        assertEquals("Ch03VongLap.traceSwitchFallThrough(\"FAILED\")", "FS", Ch03VongLap.traceSwitchFallThrough("FAILED"));
        assertEquals("Ch03VongLap.traceSwitchFallThrough(\"PASSED\")", "PFS", Ch03VongLap.traceSwitchFallThrough("PASSED"));
        assertEquals("Ch03VongLap.traceSwitchFallThrough(\"SKIPPED\")", "S", Ch03VongLap.traceSwitchFallThrough("SKIPPED"));
        assertEquals("Ch03VongLap.traceSwitchFallThrough(\"OTHER\")", "D", Ch03VongLap.traceSwitchFallThrough("OTHER"));
    }
    @Chay.Ten("Bai 9: timDonDauTien (guard clause)")
    void bai9_timDonDauTien() {
        assertEquals("Ch03VongLap.timDonDauTien(java.util.Arrays.asList(\"\", null, \" ORD-7 \", \"ORD-9\"), \"ORD\")", "ORD-7", Ch03VongLap.timDonDauTien(java.util.Arrays.asList("", null, " ORD-7 ", "ORD-9"), "ORD"));
        IllegalArgumentException ex = assertThrows("ném lỗi khi chạy: Ch03VongLap.timDonDauTien(List.of(\"A-1\", \"B-2\"), \"ORD\")", IllegalArgumentException.class,
                () -> Ch03VongLap.timDonDauTien(List.of("A-1", "B-2"), "ORD"));
        assertEquals("ex.getMessage()", "No matching order: ORD", ex.getMessage());
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch03VongLapChay());
    }
}
