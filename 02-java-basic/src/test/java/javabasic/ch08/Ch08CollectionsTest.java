package javabasic.ch08;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch08CollectionsTest {

    @Test
    @DisplayName("Bai 1: boTrung giu thu tu")
    void bai1_boTrung() {
        assertEquals(List.of(3, 1, 2), Ch08Collections.boTrung(List.of(3, 1, 3, 2, 1)));
        assertEquals(List.of(), Ch08Collections.boTrung(List.of()));
        assertEquals(List.of(5), Ch08Collections.boTrung(List.of(5, 5, 5)));
    }

    @Test
    @DisplayName("Bai 2: demTu")
    void bai2_demTu() {
        assertEquals(Map.of("to", 2, "be", 2, "or", 1, "not", 1), Ch08Collections.demTu("To be or not to be"));
        assertEquals(Map.of(), Ch08Collections.demTu(""));
        assertEquals(Map.of("a", 3), Ch08Collections.demTu("a  A   a"));
    }

    @Test
    @DisplayName("Bai 3: nhomTheoDoDai")
    void bai3_nhom() {
        Map<Integer, List<String>> kq = Ch08Collections.nhomTheoDoDai(List.of("a", "bb", "c", "dd", "eee"));
        assertEquals(Map.of(1, List.of("a", "c"), 2, List.of("bb", "dd"), 3, List.of("eee")), kq);
        assertEquals(Map.of(), Ch08Collections.nhomTheoDoDai(List.of()));
    }

    @Test
    @DisplayName("Bai 4: tuXuatHienNhieuNhat")
    void bai4_tuNhieuNhat() {
        assertEquals("b", Ch08Collections.tuXuatHienNhieuNhat("b a b a c"));
        assertEquals("hi", Ch08Collections.tuXuatHienNhieuNhat("Hi there HI"));
        assertEquals("x", Ch08Collections.tuXuatHienNhieuNhat("x"));
        assertNull(Ch08Collections.tuXuatHienNhieuNhat("   "));
    }

    @Test
    @DisplayName("Bai 5: giaoNhau")
    void bai5_giao() {
        assertEquals(List.of(2, 4), Ch08Collections.giaoNhau(List.of(4, 1, 2, 2, 9), List.of(2, 4, 4, 7)));
        assertEquals(List.of(), Ch08Collections.giaoNhau(List.of(1, 2), List.of(3, 4)));
        assertEquals(List.of(), Ch08Collections.giaoNhau(List.of(), List.of(1)));
    }

    @Test
    @DisplayName("Bai 6: viTriTuMot (indexOf, -1 khong phai 0)")
    void bai6_viTriTuMot() {
        List<String> headers = List.of("ID", "Name", "Dept");
        assertEquals(1, Ch08Collections.viTriTuMot(headers, "ID"));
        assertEquals(2, Ch08Collections.viTriTuMot(headers, "Name"));
        assertEquals(-1, Ch08Collections.viTriTuMot(headers, "X"));
    }

    @Test
    @DisplayName("Bai 7: inMap giu thu tu LinkedHashMap")
    void bai7_inMap() {
        Map<String, Object> m = new java.util.LinkedHashMap<>();
        m.put("Step 3", "Pay");
        m.put("Step 1", "Login");
        m.put("Step 2", null);
        assertEquals(List.of("Step 3=Pay", "Step 1=Login", "Step 2=null"), Ch08Collections.inMap(m));
    }

    @Test
    @DisplayName("Bai 8: layO (map long List)")
    void bai8_layO() {
        Map<String, List<String>> grid = Map.of("Department", List.of("Finance", "Engineering", "QA"));
        assertEquals("QA", Ch08Collections.layO(grid, "Department", 2));
        assertEquals("Finance", Ch08Collections.layO(grid, "Department", 0));
        org.junit.jupiter.api.Assertions.assertThrows(IndexOutOfBoundsException.class,
                () -> Ch08Collections.layO(grid, "Department", 3));
    }
}
