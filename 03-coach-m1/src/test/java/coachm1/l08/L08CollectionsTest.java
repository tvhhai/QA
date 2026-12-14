package coachm1.l08;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class L08CollectionsTest {

    @Test
    @DisplayName("Bai 1: findOneBasedRank")
    void bai1_findOneBasedRank() {
        List<String> headers = List.of("ID", "Name", "Dept");
        assertEquals(1, L08Collections.findOneBasedRank(headers, "ID"));
        assertEquals(2, L08Collections.findOneBasedRank(headers, "Name"));
        assertEquals(-1, L08Collections.findOneBasedRank(headers, "X")); // KHONG phai 0
    }

    @Test
    @DisplayName("Bai 2: formatMapEntries giu thu tu LinkedHashMap")
    void bai2_formatMapEntries() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Step 3", "Pay");
        m.put("Step 1", "Login");
        m.put("Step 2", null);
        assertEquals(List.of("Step 3=Pay", "Step 1=Login", "Step 2=null"), L08Collections.formatMapEntries(m));
    }

    @Test
    @DisplayName("Bai 3: cell (map long List)")
    void bai3_cell() {
        Map<String, List<String>> grid = Map.of("Department", List.of("Finance", "Engineering", "QA"));
        assertEquals("QA", L08Collections.cell(grid, "Department", 2));
        assertEquals("Finance", L08Collections.cell(grid, "Department", 0));
        assertThrows(IndexOutOfBoundsException.class, () -> L08Collections.cell(grid, "Department", 3));
    }
}
