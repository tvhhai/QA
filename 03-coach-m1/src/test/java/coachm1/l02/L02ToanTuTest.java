package coachm1.l02;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class L02ToanTuTest {

    @Test
    @DisplayName("Bai 1: resolveTimeout (ternary)")
    void bai1_resolveTimeout() {
        assertEquals(30, L02ToanTu.resolveTimeout(30));
        assertEquals(15, L02ToanTu.resolveTimeout(0));
        assertEquals(15, L02ToanTu.resolveTimeout(-5));
    }

    @Test
    @DisplayName("Bai 2: clampRetries")
    void bai2_clampRetries() {
        assertEquals(3, L02ToanTu.clampRetries(10));
        assertEquals(2, L02ToanTu.clampRetries(2));
        assertEquals(3, L02ToanTu.clampRetries(3));
        assertEquals("APAC", L02ToanTu.DEFAULT_REGION);
    }

    @Test
    @DisplayName("Bai 3: && short-circuit, null khong ne loi")
    void bai3_containsSuccess() {
        assertFalse(L02ToanTu.containsSuccess(null));
        assertTrue(L02ToanTu.containsSuccess("Login Success"));
        assertFalse(L02ToanTu.containsSuccess("Failed"));
    }

    @Test
    @DisplayName("Bai 4: & don KHONG short-circuit -> NPE voi null")
    void bai4_containsSuccessNoShortCircuit() {
        assertThrows(NullPointerException.class, () -> L02ToanTu.containsSuccessNoShortCircuit(null));
        assertTrue(L02ToanTu.containsSuccessNoShortCircuit("Success"));
        assertFalse(L02ToanTu.containsSuccessNoShortCircuit("nope"));
    }

    @Test
    @DisplayName("Bai 5: trace ternary")
    void bai5_traceTimeout() {
        assertEquals("Timeout=15", L02ToanTu.traceTimeout(false));
        assertEquals("Timeout=60", L02ToanTu.traceTimeout(true));
    }
}
