package javabasic.ch09;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import javabasic.ch09.Ch09Exception.SoDuKhongDuException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch09ExceptionTest {

    @Test
    @DisplayName("Bai 1: parseIntAnToan")
    void bai1_parse() {
        assertEquals(42, Ch09Exception.parseIntAnToan("42", -1));
        assertEquals(-7, Ch09Exception.parseIntAnToan("-7", 0));
        assertEquals(-1, Ch09Exception.parseIntAnToan("abc", -1));
        assertEquals(-1, Ch09Exception.parseIntAnToan("12x", -1));
        assertEquals(-1, Ch09Exception.parseIntAnToan("", -1));
        assertEquals(-1, Ch09Exception.parseIntAnToan(null, -1));
    }

    @Test
    @DisplayName("Bai 2: chia")
    void bai2_chia() {
        assertEquals(2.5, Ch09Exception.chia(10, 4), 0.0001);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> Ch09Exception.chia(1, 0));
        assertEquals("Mau so phai khac 0", e.getMessage());
    }

    @Test
    @DisplayName("Bai 3: exception tu dinh nghia SoDuKhongDuException")
    void bai3_soDuKhongDu() throws Exception {
        assertEquals(70.0, Ch09Exception.rut(100, 30), 0.0001);
        assertEquals(0.0, Ch09Exception.rut(100, 100), 0.0001);

        SoDuKhongDuException e = assertThrows(SoDuKhongDuException.class, () -> Ch09Exception.rut(100, 130));
        assertEquals(30.0, e.getThieu(), 0.0001);
        assertEquals("Thieu 30.0", e.getMessage());
    }

    @Test
    @DisplayName("Bai 4: finally luon chay (khong loi)")
    void bai4_khongLoi() {
        List<String> log = new ArrayList<>();
        Ch09Exception.chayCoDong(log, false);
        assertEquals(List.of("mo", "lam", "dong"), log);
    }

    @Test
    @DisplayName("Bai 4: finally luon chay (co loi)")
    void bai4_coLoi() {
        List<String> log = new ArrayList<>();
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> Ch09Exception.chayCoDong(log, true));
        assertEquals("loi", e.getMessage());
        assertEquals(List.of("mo", "dong"), log);
    }

    @Test
    @DisplayName("Bai 5: catch (Exception) khong bat Error, finally van chay")
    void bai5_errorVsException() {
        StringBuilder log = new StringBuilder();
        org.junit.jupiter.api.Assertions.assertThrows(OutOfMemoryError.class, () -> Ch09Exception.chayDemoError(log));
        org.junit.jupiter.api.Assertions.assertEquals("Cleanup;", log.toString());
    }

    @Test
    @DisplayName("Bai 6: laChecked")
    void bai6_laChecked() {
        org.junit.jupiter.api.Assertions.assertTrue(Ch09Exception.laChecked(java.io.IOException.class));
        org.junit.jupiter.api.Assertions.assertTrue(Ch09Exception.laChecked(Exception.class));
        org.junit.jupiter.api.Assertions.assertFalse(Ch09Exception.laChecked(IllegalArgumentException.class));
        org.junit.jupiter.api.Assertions.assertFalse(Ch09Exception.laChecked(NullPointerException.class));
        org.junit.jupiter.api.Assertions.assertFalse(Ch09Exception.laChecked(OutOfMemoryError.class));
    }

    @Test
    @DisplayName("Bai 7: kiemTraTatCa gom het loi roi moi nem")
    void bai7_kiemTraTatCa() {
        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> Ch09Exception.kiemTraTatCa(List.of("a", "b")));
        IllegalArgumentException ex = org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class,
                () -> Ch09Exception.kiemTraTatCa(java.util.Arrays.asList("a", "", null)));
        org.junit.jupiter.api.Assertions.assertEquals("1: empty\n2: empty", ex.getMessage());
    }
}
