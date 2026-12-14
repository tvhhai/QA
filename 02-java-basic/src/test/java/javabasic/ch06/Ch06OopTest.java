package javabasic.ch06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import javabasic.ch06.Ch06Oop.Diem;
import javabasic.ch06.Ch06Oop.DoiTuongDem;
import javabasic.ch06.Ch06Oop.SinhVien;
import javabasic.ch06.Ch06Oop.TaiKhoan;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch06OopTest {

    @Test
    @DisplayName("Bai 1: SinhVien")
    void bai1_sinhVien() {
        SinhVien sv = new SinhVien("An", 8, 6);
        assertEquals("An", sv.getTen());
        assertEquals(7.0, sv.diemTrungBinh(), 0.0001);
        assertEquals("An - 7.0", sv.toString());
        assertEquals("Binh - 9.5", new SinhVien("Binh", 10, 9).toString());
    }

    @Test
    @DisplayName("Bai 2: TaiKhoan")
    void bai2_taiKhoan() {
        TaiKhoan tk = new TaiKhoan(100);
        tk.nap(50);
        assertEquals(150, tk.getSoDu(), 0.0001);
        tk.rut(30);
        assertEquals(120, tk.getSoDu(), 0.0001);
        tk.rut(120); // rút hết vẫn được
        assertEquals(0, tk.getSoDu(), 0.0001);
    }

    @Test
    @DisplayName("Bai 2: TaiKhoan nem loi khi du lieu sai")
    void bai2_taiKhoanLoi() {
        assertThrows(IllegalArgumentException.class, () -> new TaiKhoan(-1));
        TaiKhoan tk = new TaiKhoan(100);
        assertThrows(IllegalArgumentException.class, () -> tk.nap(0));
        assertThrows(IllegalArgumentException.class, () -> tk.nap(-5));
        assertThrows(IllegalArgumentException.class, () -> tk.rut(0));
        assertThrows(IllegalArgumentException.class, () -> tk.rut(100.01));
        assertEquals(100, tk.getSoDu(), 0.0001, "loi thi so du khong duoc thay doi");
    }

    @Test
    @DisplayName("Bai 3: Diem bat bien")
    void bai3_diem() {
        Diem a = new Diem(0, 0);
        Diem b = new Diem(3, 4);
        assertEquals(5.0, a.khoangCach(b), 0.0001);
        assertEquals(5.0, b.khoangCach(a), 0.0001);

        Diem c = a.dichChuyen(1, 2);
        assertNotSame(a, c);
        assertEquals(1, c.getX(), 0.0001);
        assertEquals(2, c.getY(), 0.0001);
        assertEquals(0, a.getX(), 0.0001, "diem goc khong duoc bi doi");
        assertEquals(0, a.getY(), 0.0001);
    }

    @Test
    @DisplayName("Bai 4: static dem so object")
    void bai4_static() {
        int truoc = DoiTuongDem.soLuongDaTao();
        new DoiTuongDem();
        new DoiTuongDem();
        new DoiTuongDem();
        assertEquals(truoc + 3, DoiTuongDem.soLuongDaTao());
    }

    @Test
    @DisplayName("Bai 5: this.env = env")
    void bai5_thisField() {
        Ch06Oop.CauHinh h = new Ch06Oop.CauHinh();
        assertEquals("informal", h.getEnv());
        h.setEnvironment("staging");
        assertEquals("staging", h.getEnv());
    }

    @Test
    @DisplayName("Bai 6: getMembers tra ban sao (defensive copy)")
    void bai6_defensiveCopy() {
        Ch06Oop.DanhSachThanhVien ds = new Ch06Oop.DanhSachThanhVien();
        ds.add("An");
        ds.add("Binh");
        ds.getMembers().clear();
        assertEquals(2, ds.getMembers().size());
    }
}
