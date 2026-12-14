package coachm1.l09;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class L09DateTimeExceptionTest {

    @Test
    @DisplayName("Bai 1: formatFutureDate")
    void bai1_formatFutureDate() {
        assertEquals("2026-11-13", L09DateTimeException.formatFutureDate(LocalDate.of(2026, 11, 10), 3));
        assertEquals("2027-01-01", L09DateTimeException.formatFutureDate(LocalDate.of(2026, 12, 30), 2));
    }

    @Test
    @DisplayName("Bai 2: parsePortOrDefault")
    void bai2_parsePortOrDefault() {
        assertEquals(8080, L09DateTimeException.parsePortOrDefault(" 8080 ", 1));
        assertEquals(8080, L09DateTimeException.parsePortOrDefault("abc", 8080));
        assertEquals(9, L09DateTimeException.parsePortOrDefault("", 9));
    }

    @Test
    @DisplayName("Bai 3: LocalDate bat bien")
    void bai3_traceImmutable() {
        assertEquals("2026-11-10 -> 2026-11-15", L09DateTimeException.traceImmutable());
    }

    @Test
    @DisplayName("Bai 4: catch (Exception) khong bat Error, finally van chay")
    void bai4_errorVsException() {
        StringBuilder log = new StringBuilder();
        assertThrows(OutOfMemoryError.class, () -> L09DateTimeException.runErrorDemo(log));
        assertEquals("Cleanup;", log.toString());
    }

    @Test
    @DisplayName("Bai 5: checked vs unchecked")
    void bai5_isChecked() {
        assertTrue(L09DateTimeException.isChecked(IOException.class));
        assertTrue(L09DateTimeException.isChecked(Exception.class));
        assertFalse(L09DateTimeException.isChecked(IllegalArgumentException.class));
        assertFalse(L09DateTimeException.isChecked(NullPointerException.class));
        assertFalse(L09DateTimeException.isChecked(OutOfMemoryError.class));
    }
}
