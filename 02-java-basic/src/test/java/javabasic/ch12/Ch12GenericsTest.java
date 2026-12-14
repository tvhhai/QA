package javabasic.ch12;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javabasic.ch12.Ch12Generics.Cap;
import javabasic.ch12.Ch12Generics.HocSinh;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch12GenericsTest {

    @Test
    @DisplayName("Bai 1: lonNhat generic")
    void bai1_lonNhat() {
        assertEquals(9, Ch12Generics.lonNhat(List.of(3, 9, 2)));
        assertEquals("z", Ch12Generics.lonNhat(List.of("b", "z", "a")));
        assertEquals(2.5, Ch12Generics.lonNhat(List.of(1.5, 2.5)));
        assertThrows(IllegalArgumentException.class, () -> Ch12Generics.lonNhat(List.<Integer>of()));
    }

    @Test
    @DisplayName("Bai 2: Cap<A,B>")
    void bai2_cap() {
        Cap<String, Integer> c = new Cap<>("tuoi", 30);
        assertEquals("tuoi", c.getTrai());
        assertEquals(30, c.getPhai());
        Cap<Integer, String> d = c.dao();
        assertNotSame(c, d);
        assertEquals(30, d.getTrai());
        assertEquals("tuoi", d.getPhai());
    }

    @Test
    @DisplayName("Bai 3: HocSinh Comparable")
    void bai3_hocSinh() {
        List<HocSinh> ds = new ArrayList<>(List.of(
                new HocSinh("Chi", 7), new HocSinh("An", 9), new HocSinh("Binh", 9), new HocSinh("Dung", 5)));
        Collections.sort(ds);
        assertEquals(List.of("An", "Binh", "Chi", "Dung"), ds.stream().map(HocSinh::getTen).toList());
        assertTrue(new HocSinh("A", 9).compareTo(new HocSinh("B", 5)) < 0, "diem cao dung truoc");
        assertEquals(0, new HocSinh("A", 5).compareTo(new HocSinh("A", 5)));
    }

    @Test
    @DisplayName("Bai 4: sapXepTheoDoDai")
    void bai4_sapXep() {
        List<String> goc = List.of("ccc", "b", "aa", "a");
        assertEquals(List.of("a", "b", "aa", "ccc"), Ch12Generics.sapXepTheoDoDai(goc));
        assertEquals(List.of("ccc", "b", "aa", "a"), goc, "khong duoc sua danh sach goc");
    }

    @Test
    @DisplayName("Bai 5: Iterator (anonymous class)")
    void bai5_iterator() {
        Iterator<Integer> it = Ch12Generics.dem(3, 5);
        List<Integer> kq = new ArrayList<>();
        while (it.hasNext()) kq.add(it.next());
        assertEquals(List.of(3, 4, 5), kq);
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
        assertFalse(Ch12Generics.dem(5, 3).hasNext(), "tu > den thi rong");
    }

    @Test
    @DisplayName("Bai 6: tong voi wildcard")
    void bai6_tong() {
        assertEquals(3.0, Ch12Generics.tong(List.of(1, 2)), 0.0001);
        assertEquals(4.0, Ch12Generics.tong(List.of(1.5, 2.5)), 0.0001);
        assertEquals(0.0, Ch12Generics.tong(List.of()), 0.0001);
    }
}
