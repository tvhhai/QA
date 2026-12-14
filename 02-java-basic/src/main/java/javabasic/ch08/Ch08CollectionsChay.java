package javabasic.ch08;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;


import java.util.List;
import java.util.Map;

/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch08CollectionsChay {
    @Chay.Ten("Bai 1: boTrung giu thu tu")
    void bai1_boTrung() {
        assertEquals("Ch08Collections.boTrung(List.of(3, 1, 3, 2, 1))", List.of(3, 1, 2), Ch08Collections.boTrung(List.of(3, 1, 3, 2, 1)));
        assertEquals("Ch08Collections.boTrung(List.of())", List.of(), Ch08Collections.boTrung(List.of()));
        assertEquals("Ch08Collections.boTrung(List.of(5, 5, 5))", List.of(5), Ch08Collections.boTrung(List.of(5, 5, 5)));
    }
    @Chay.Ten("Bai 2: demTu")
    void bai2_demTu() {
        assertEquals("Ch08Collections.demTu(\"To be or not to be\")", Map.of("to", 2, "be", 2, "or", 1, "not", 1), Ch08Collections.demTu("To be or not to be"));
        assertEquals("Ch08Collections.demTu(\"\")", Map.of(), Ch08Collections.demTu(""));
        assertEquals("Ch08Collections.demTu(\"a A a\")", Map.of("a", 3), Ch08Collections.demTu("a  A   a"));
    }
    @Chay.Ten("Bai 3: nhomTheoDoDai")
    void bai3_nhom() {
        Map<Integer, List<String>> kq = Ch08Collections.nhomTheoDoDai(List.of("a", "bb", "c", "dd", "eee"));
        assertEquals("kq", Map.of(1, List.of("a", "c"), 2, List.of("bb", "dd"), 3, List.of("eee")), kq);
        assertEquals("Ch08Collections.nhomTheoDoDai(List.of())", Map.of(), Ch08Collections.nhomTheoDoDai(List.of()));
    }
    @Chay.Ten("Bai 4: tuXuatHienNhieuNhat")
    void bai4_tuNhieuNhat() {
        assertEquals("Ch08Collections.tuXuatHienNhieuNhat(\"b a b a c\")", "b", Ch08Collections.tuXuatHienNhieuNhat("b a b a c"));
        assertEquals("Ch08Collections.tuXuatHienNhieuNhat(\"Hi there HI\")", "hi", Ch08Collections.tuXuatHienNhieuNhat("Hi there HI"));
        assertEquals("Ch08Collections.tuXuatHienNhieuNhat(\"x\")", "x", Ch08Collections.tuXuatHienNhieuNhat("x"));
        assertNull("Ch08Collections.tuXuatHienNhieuNhat(\" \")", Ch08Collections.tuXuatHienNhieuNhat("   "));
    }
    @Chay.Ten("Bai 5: giaoNhau")
    void bai5_giao() {
        assertEquals("Ch08Collections.giaoNhau(List.of(4, 1, 2, 2, 9), List.of(2, 4, 4, 7))", List.of(2, 4), Ch08Collections.giaoNhau(List.of(4, 1, 2, 2, 9), List.of(2, 4, 4, 7)));
        assertEquals("Ch08Collections.giaoNhau(List.of(1, 2), List.of(3, 4))", List.of(), Ch08Collections.giaoNhau(List.of(1, 2), List.of(3, 4)));
        assertEquals("Ch08Collections.giaoNhau(List.of(), List.of(1))", List.of(), Ch08Collections.giaoNhau(List.of(), List.of(1)));
    }
    @Chay.Ten("Bai 6: viTriTuMot (indexOf, -1 khong phai 0)")
    void bai6_viTriTuMot() {
        List<String> headers = List.of("ID", "Name", "Dept");
        assertEquals("Ch08Collections.viTriTuMot(headers, \"ID\")", 1, Ch08Collections.viTriTuMot(headers, "ID"));
        assertEquals("Ch08Collections.viTriTuMot(headers, \"Name\")", 2, Ch08Collections.viTriTuMot(headers, "Name"));
        assertEquals("Ch08Collections.viTriTuMot(headers, \"X\")", -1, Ch08Collections.viTriTuMot(headers, "X"));
    }
    @Chay.Ten("Bai 7: inMap giu thu tu LinkedHashMap")
    void bai7_inMap() {
        Map<String, Object> m = new java.util.LinkedHashMap<>();
        m.put("Step 3", "Pay");
        m.put("Step 1", "Login");
        m.put("Step 2", null);
        assertEquals("Ch08Collections.inMap(m)", List.of("Step 3=Pay", "Step 1=Login", "Step 2=null"), Ch08Collections.inMap(m));
    }
    @Chay.Ten("Bai 8: layO (map long List)")
    void bai8_layO() {
        Map<String, List<String>> grid = Map.of("Department", List.of("Finance", "Engineering", "QA"));
        assertEquals("Ch08Collections.layO(grid, \"Department\", 2)", "QA", Ch08Collections.layO(grid, "Department", 2));
        assertEquals("Ch08Collections.layO(grid, \"Department\", 0)", "Finance", Ch08Collections.layO(grid, "Department", 0));
        assertThrows("ném lỗi khi chạy: Ch08Collections.layO(grid, \"Department\", 3)", IndexOutOfBoundsException.class,
                () -> Ch08Collections.layO(grid, "Department", 3));
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch08CollectionsChay());
    }
}
