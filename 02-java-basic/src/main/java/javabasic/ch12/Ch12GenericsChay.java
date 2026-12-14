package javabasic.ch12;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javabasic.ch12.Ch12Generics.Cap;
import javabasic.ch12.Ch12Generics.HocSinh;

/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch12GenericsChay {
    @Chay.Ten("Bai 1: lonNhat generic")
    void bai1_lonNhat() {
        assertEquals("Ch12Generics.lonNhat(List.of(3, 9, 2))", 9, Ch12Generics.lonNhat(List.of(3, 9, 2)));
        assertEquals("Ch12Generics.lonNhat(List.of(\"b\", \"z\", \"a\"))", "z", Ch12Generics.lonNhat(List.of("b", "z", "a")));
        assertEquals("Ch12Generics.lonNhat(List.of(1.5, 2.5))", 2.5, Ch12Generics.lonNhat(List.of(1.5, 2.5)));
        assertThrows("ném lỗi khi chạy: Ch12Generics.lonNhat(List.<Integer>of())", IllegalArgumentException.class, () -> Ch12Generics.lonNhat(List.<Integer>of()));
    }
    @Chay.Ten("Bai 2: Cap<A,B>")
    void bai2_cap() {
        Cap<String, Integer> c = new Cap<>("tuoi", 30);
        assertEquals("c.getTrai()", "tuoi", c.getTrai());
        assertEquals("c.getPhai()", 30, c.getPhai());
        Cap<Integer, String> d = c.dao();
        assertNotSame("d", c, d);
        assertEquals("d.getTrai()", 30, d.getTrai());
        assertEquals("d.getPhai()", "tuoi", d.getPhai());
    }
    @Chay.Ten("Bai 3: HocSinh Comparable")
    void bai3_hocSinh() {
        List<HocSinh> ds = new ArrayList<>(List.of(
                new HocSinh("Chi", 7), new HocSinh("An", 9), new HocSinh("Binh", 9), new HocSinh("Dung", 5)));
        Collections.sort(ds);
        assertEquals("ds.stream().map(HocSinh::getTen).toList()", List.of("An", "Binh", "Chi", "Dung"), ds.stream().map(HocSinh::getTen).toList());
        assertTrue("new HocSinh(\"A\", 9).compareTo(new HocSinh(\"B\", 5)) < 0", new HocSinh("A", 9).compareTo(new HocSinh("B", 5)) < 0, "diem cao dung truoc");
        assertEquals("new HocSinh(\"A\", 5).compareTo(new HocSinh(\"A\", 5))", 0, new HocSinh("A", 5).compareTo(new HocSinh("A", 5)));
    }
    @Chay.Ten("Bai 4: sapXepTheoDoDai")
    void bai4_sapXep() {
        List<String> goc = List.of("ccc", "b", "aa", "a");
        assertEquals("Ch12Generics.sapXepTheoDoDai(goc)", List.of("a", "b", "aa", "ccc"), Ch12Generics.sapXepTheoDoDai(goc));
        assertEquals("goc", List.of("ccc", "b", "aa", "a"), goc, "khong duoc sua danh sach goc");
    }
    @Chay.Ten("Bai 5: Iterator (anonymous class)")
    void bai5_iterator() {
        Iterator<Integer> it = Ch12Generics.dem(3, 5);
        List<Integer> kq = new ArrayList<>();
        while (it.hasNext()) kq.add(it.next());
        assertEquals("kq", List.of(3, 4, 5), kq);
        assertFalse("it.hasNext()", it.hasNext());
        assertThrows("ném lỗi khi chạy: it::next", NoSuchElementException.class, it::next);
        assertFalse("Ch12Generics.dem(5, 3).hasNext()", Ch12Generics.dem(5, 3).hasNext(), "tu > den thi rong");
    }
    @Chay.Ten("Bai 6: tong voi wildcard")
    void bai6_tong() {
        assertEquals("Ch12Generics.tong(List.of(1, 2))", 3.0, Ch12Generics.tong(List.of(1, 2)), 0.0001);
        assertEquals("Ch12Generics.tong(List.of(1.5, 2.5))", 4.0, Ch12Generics.tong(List.of(1.5, 2.5)), 0.0001);
        assertEquals("Ch12Generics.tong(List.of())", 0.0, Ch12Generics.tong(List.of()), 0.0001);
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch12GenericsChay());
    }
}
