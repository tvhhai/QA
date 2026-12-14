package javabasic.ch06;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;


import javabasic.ch06.Ch06Oop.Diem;
import javabasic.ch06.Ch06Oop.DoiTuongDem;
import javabasic.ch06.Ch06Oop.SinhVien;
import javabasic.ch06.Ch06Oop.TaiKhoan;

/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch06OopChay {
    @Chay.Ten("Bai 1: SinhVien")
    void bai1_sinhVien() {
        SinhVien sv = new SinhVien("An", 8, 6);
        assertEquals("sv.getTen()", "An", sv.getTen());
        assertEquals("sv.diemTrungBinh()", 7.0, sv.diemTrungBinh(), 0.0001);
        assertEquals("sv.toString()", "An - 7.0", sv.toString());
        assertEquals("new SinhVien(\"Binh\", 10, 9).toString()", "Binh - 9.5", new SinhVien("Binh", 10, 9).toString());
    }
    @Chay.Ten("Bai 2: TaiKhoan")
    void bai2_taiKhoan() {
        TaiKhoan tk = new TaiKhoan(100);
        tk.nap(50);
        assertEquals("tk.getSoDu()", 150, tk.getSoDu(), 0.0001);
        tk.rut(30);
        assertEquals("tk.getSoDu()", 120, tk.getSoDu(), 0.0001);
        tk.rut(120); // rút hết vẫn được
        assertEquals("tk.getSoDu()", 0, tk.getSoDu(), 0.0001);
    }
    @Chay.Ten("Bai 2: TaiKhoan nem loi khi du lieu sai")
    void bai2_taiKhoanLoi() {
        assertThrows("ném lỗi khi chạy: new TaiKhoan(-1)", IllegalArgumentException.class, () -> new TaiKhoan(-1));
        TaiKhoan tk = new TaiKhoan(100);
        assertThrows("ném lỗi khi chạy: tk.nap(0)", IllegalArgumentException.class, () -> tk.nap(0));
        assertThrows("ném lỗi khi chạy: tk.nap(-5)", IllegalArgumentException.class, () -> tk.nap(-5));
        assertThrows("ném lỗi khi chạy: tk.rut(0)", IllegalArgumentException.class, () -> tk.rut(0));
        assertThrows("ném lỗi khi chạy: tk.rut(100.01)", IllegalArgumentException.class, () -> tk.rut(100.01));
        assertEquals("tk.getSoDu()", 100, tk.getSoDu(), 0.0001, "loi thi so du khong duoc thay doi");
    }
    @Chay.Ten("Bai 3: Diem bat bien")
    void bai3_diem() {
        Diem a = new Diem(0, 0);
        Diem b = new Diem(3, 4);
        assertEquals("a.khoangCach(b)", 5.0, a.khoangCach(b), 0.0001);
        assertEquals("b.khoangCach(a)", 5.0, b.khoangCach(a), 0.0001);

        Diem c = a.dichChuyen(1, 2);
        assertNotSame("c", a, c);
        assertEquals("c.getX()", 1, c.getX(), 0.0001);
        assertEquals("c.getY()", 2, c.getY(), 0.0001);
        assertEquals("a.getX()", 0, a.getX(), 0.0001, "diem goc khong duoc bi doi");
        assertEquals("a.getY()", 0, a.getY(), 0.0001);
    }
    @Chay.Ten("Bai 4: static dem so object")
    void bai4_static() {
        int truoc = DoiTuongDem.soLuongDaTao();
        new DoiTuongDem();
        new DoiTuongDem();
        new DoiTuongDem();
        assertEquals("DoiTuongDem.soLuongDaTao()", truoc + 3, DoiTuongDem.soLuongDaTao());
    }
    @Chay.Ten("Bai 5: this.env = env")
    void bai5_thisField() {
        Ch06Oop.CauHinh h = new Ch06Oop.CauHinh();
        assertEquals("h.getEnv()", "informal", h.getEnv());
        h.setEnvironment("staging");
        assertEquals("h.getEnv()", "staging", h.getEnv());
    }
    @Chay.Ten("Bai 6: getMembers tra ban sao (defensive copy)")
    void bai6_defensiveCopy() {
        Ch06Oop.DanhSachThanhVien ds = new Ch06Oop.DanhSachThanhVien();
        ds.add("An");
        ds.add("Binh");
        ds.getMembers().clear();
        assertEquals("ds.getMembers().size()", 2, ds.getMembers().size());
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch06OopChay());
    }
}
