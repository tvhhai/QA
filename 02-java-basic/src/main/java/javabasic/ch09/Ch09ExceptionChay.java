package javabasic.ch09;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;


import java.util.ArrayList;
import java.util.List;
import javabasic.ch09.Ch09Exception.SoDuKhongDuException;

/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch09ExceptionChay {
    @Chay.Ten("Bai 1: parseIntAnToan")
    void bai1_parse() {
        assertEquals("Ch09Exception.parseIntAnToan(\"42\", -1)", 42, Ch09Exception.parseIntAnToan("42", -1));
        assertEquals("Ch09Exception.parseIntAnToan(\"-7\", 0)", -7, Ch09Exception.parseIntAnToan("-7", 0));
        assertEquals("Ch09Exception.parseIntAnToan(\"abc\", -1)", -1, Ch09Exception.parseIntAnToan("abc", -1));
        assertEquals("Ch09Exception.parseIntAnToan(\"12x\", -1)", -1, Ch09Exception.parseIntAnToan("12x", -1));
        assertEquals("Ch09Exception.parseIntAnToan(\"\", -1)", -1, Ch09Exception.parseIntAnToan("", -1));
        assertEquals("Ch09Exception.parseIntAnToan(null, -1)", -1, Ch09Exception.parseIntAnToan(null, -1));
    }
    @Chay.Ten("Bai 2: chia")
    void bai2_chia() {
        assertEquals("Ch09Exception.chia(10, 4)", 2.5, Ch09Exception.chia(10, 4), 0.0001);
        IllegalArgumentException e = assertThrows("ném lỗi khi chạy: Ch09Exception.chia(1, 0)", IllegalArgumentException.class, () -> Ch09Exception.chia(1, 0));
        assertEquals("e.getMessage()", "Mau so phai khac 0", e.getMessage());
    }
    @Chay.Ten("Bai 3: exception tu dinh nghia SoDuKhongDuException")
    void bai3_soDuKhongDu() throws Exception {
        assertEquals("Ch09Exception.rut(100, 30)", 70.0, Ch09Exception.rut(100, 30), 0.0001);
        assertEquals("Ch09Exception.rut(100, 100)", 0.0, Ch09Exception.rut(100, 100), 0.0001);

        SoDuKhongDuException e = assertThrows("ném lỗi khi chạy: Ch09Exception.rut(100, 130)", SoDuKhongDuException.class, () -> Ch09Exception.rut(100, 130));
        assertEquals("e.getThieu()", 30.0, e.getThieu(), 0.0001);
        assertEquals("e.getMessage()", "Thieu 30.0", e.getMessage());
    }
    @Chay.Ten("Bai 4: finally luon chay (khong loi)")
    void bai4_khongLoi() {
        List<String> log = new ArrayList<>();
        Ch09Exception.chayCoDong(log, false);
        assertEquals("log", List.of("mo", "lam", "dong"), log);
    }
    @Chay.Ten("Bai 4: finally luon chay (co loi)")
    void bai4_coLoi() {
        List<String> log = new ArrayList<>();
        IllegalStateException e = assertThrows("ném lỗi khi chạy: Ch09Exception.chayCoDong(log, true)", IllegalStateException.class, () -> Ch09Exception.chayCoDong(log, true));
        assertEquals("e.getMessage()", "loi", e.getMessage());
        assertEquals("log", List.of("mo", "dong"), log);
    }
    @Chay.Ten("Bai 5: catch (Exception) khong bat Error, finally van chay")
    void bai5_errorVsException() {
        StringBuilder log = new StringBuilder();
        assertThrows("ném lỗi khi chạy: Ch09Exception.chayDemoError(log)", OutOfMemoryError.class, () -> Ch09Exception.chayDemoError(log));
        assertEquals("log.toString()", "Cleanup;", log.toString());
    }
    @Chay.Ten("Bai 6: laChecked")
    void bai6_laChecked() {
        assertTrue("Ch09Exception.laChecked(java.io.IOException.class)", Ch09Exception.laChecked(java.io.IOException.class));
        assertTrue("Ch09Exception.laChecked(Exception.class)", Ch09Exception.laChecked(Exception.class));
        assertFalse("Ch09Exception.laChecked(IllegalArgumentException.class)", Ch09Exception.laChecked(IllegalArgumentException.class));
        assertFalse("Ch09Exception.laChecked(NullPointerException.class)", Ch09Exception.laChecked(NullPointerException.class));
        assertFalse("Ch09Exception.laChecked(OutOfMemoryError.class)", Ch09Exception.laChecked(OutOfMemoryError.class));
    }
    @Chay.Ten("Bai 7: kiemTraTatCa gom het loi roi moi nem")
    void bai7_kiemTraTatCa() {
        assertDoesNotThrow("Ch09Exception.kiemTraTatCa(List.of(\"a\", \"b\"))", () -> Ch09Exception.kiemTraTatCa(List.of("a", "b")));
        IllegalArgumentException ex = assertThrows("ném lỗi khi chạy: Ch09Exception.kiemTraTatCa(java.util.Arrays.asList(\"a\", \"\", null))", IllegalArgumentException.class,
                () -> Ch09Exception.kiemTraTatCa(java.util.Arrays.asList("a", "", null)));
        assertEquals("ex.getMessage()", "1: empty\n2: empty", ex.getMessage());
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch09ExceptionChay());
    }
}
