package coachm1.l03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class L03DieuKhienLuongTest {

    @Test
    @DisplayName("Bai 1: trace break/continue")
    void bai1_trace() {
        assertEquals("0 1 3 Done:4", L03DieuKhienLuong.traceBreakContinue());
    }

    @Test
    @DisplayName("Bai 2: findFirstValidOrder")
    void bai2_findFirstValidOrder() {
        assertEquals("ORD-7", L03DieuKhienLuong.findFirstValidOrder(Arrays.asList("", null, " ORD-7 ", "ORD-9"), "ORD"));
        assertEquals("ORD-1", L03DieuKhienLuong.findFirstValidOrder(List.of("  ", "ORD-1"), "ORD"));
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> L03DieuKhienLuong.findFirstValidOrder(List.of("A-1", "B-2"), "ORD"));
        assertEquals("No matching order: ORD", ex.getMessage());
    }

    @Test
    @DisplayName("Bai 3: findFirstBatchIndex (break de lay cai DAU TIEN)")
    void bai3_findFirstBatchIndex() {
        List<List<String>> batches = List.of(
                List.of("ORD-10", "ORD-20"), List.of("ORD-30"), List.of("ORD-20", "ORD-40"));
        assertEquals(0, L03DieuKhienLuong.findFirstBatchIndex(batches, "ORD-20"));
        assertEquals(1, L03DieuKhienLuong.findFirstBatchIndex(batches, "ORD-30"));
        assertEquals(-1, L03DieuKhienLuong.findFirstBatchIndex(batches, "ORD-99"));
    }
}
