package javabasic.ch07;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javabasic.ch07.Ch07DaHinh.GiamGia;
import javabasic.ch07.Ch07DaHinh.GiamPhanTram;
import javabasic.ch07.Ch07DaHinh.GiamTienMat;
import javabasic.ch07.Ch07DaHinh.HinhChuNhat;
import javabasic.ch07.Ch07DaHinh.HinhHoc;
import javabasic.ch07.Ch07DaHinh.HinhTron;
import javabasic.ch07.Ch07DaHinh.NhanVien;
import javabasic.ch07.Ch07DaHinh.QuanLy;
import javabasic.ch07.Ch07DaHinh.SanPham;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch07DaHinhTest {

    @Test
    @DisplayName("Bai 1: HinhTron, HinhChuNhat")
    void bai1_hinh() {
        HinhHoc tron = new HinhTron(2);
        assertEquals(Math.PI * 4, tron.dienTich(), 0.0001);
        assertEquals(Math.PI * 4, tron.chuVi(), 0.0001);

        HinhHoc cn = new HinhChuNhat(3, 4);
        assertEquals(12, cn.dienTich(), 0.0001);
        assertEquals(14, cn.chuVi(), 0.0001);
        assertEquals("HinhChuNhat dien tich=12.00", cn.moTa());
    }

    @Test
    @DisplayName("Bai 2: tongDienTich (da hinh)")
    void bai2_tongDienTich() {
        List<HinhHoc> ds = List.of(new HinhChuNhat(2, 3), new HinhChuNhat(1, 1), new HinhTron(1));
        assertEquals(6 + 1 + Math.PI, Ch07DaHinh.tongDienTich(ds), 0.0001);
        assertEquals(0, Ch07DaHinh.tongDienTich(List.of()), 0.0001);
    }

    @Test
    @DisplayName("Bai 3: interface GiamGia")
    void bai3_giamGia() {
        assertEquals(180, new GiamPhanTram(10).apDung(200), 0.0001);
        assertEquals(150, new GiamTienMat(50).apDung(200), 0.0001);
        assertEquals(0, new GiamTienMat(50).apDung(30), 0.0001, "gia khong duoc am");

        GiamGia g = new GiamPhanTram(50);
        assertEquals(50, Ch07DaHinh.giaSauGiam(100, g), 0.0001);
        // dùng lambda cũng là một GiamGia (interface chỉ có 1 method)
        assertEquals(99, Ch07DaHinh.giaSauGiam(100, gia -> gia - 1), 0.0001);
    }

    @Test
    @DisplayName("Bai 4: QuanLy ke thua NhanVien")
    void bai4_quanLy() {
        NhanVien nv = new NhanVien(1000);
        NhanVien ql = new QuanLy(1000, 300); // biến kiểu cha, object con
        assertEquals(1000, nv.luong(), 0.0001);
        assertEquals(1300, ql.luong(), 0.0001);
    }

    @Test
    @DisplayName("Bai 5: SanPham equals/hashCode/toString")
    void bai5_sanPham() {
        SanPham a = new SanPham("SP01", "Chuot");
        SanPham b = new SanPham("SP01", "Chuot khong day");
        SanPham c = new SanPham("SP02", "Chuot");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
        assertNotEquals(a, null);
        assertEquals("SP01:Chuot", a.toString());

        Set<SanPham> set = new HashSet<>(List.of(a, c));
        set.add(b);
        assertEquals(2, set.size(), "b trung ma voi a nen khong them vao Set");
    }

    @Test
    @DisplayName("Bai 6: Template Method (XuatBaoCao)")
    void bai6_templateMethod() {
        assertEquals("REPORT\n- a\n- b", new Ch07DaHinh.XuatGachDauDong().export(new String[] {"a", "b"}));
        assertEquals("REPORT", new Ch07DaHinh.XuatGachDauDong().export(new String[] {}));
    }

    @Test
    @DisplayName("Bai 7: moTa (instanceof truoc khi ep kieu)")
    void bai7_moTa() {
        assertEquals("text:abc", Ch07DaHinh.moTa("abc"));
        assertEquals("number:42", Ch07DaHinh.moTa(42));
        assertEquals("unknown", Ch07DaHinh.moTa(3.14));
        assertEquals("unknown", Ch07DaHinh.moTa(null));
    }

    @Test
    @DisplayName("Bai 8: formatEntry (Boolean.TRUE.equals + String.valueOf)")
    void bai8_formatEntry() {
        assertEquals("debug=ENABLED", Ch07DaHinh.formatEntry("debug", true));
        assertEquals("debug=false", Ch07DaHinh.formatEntry("debug", false));
        assertEquals("port=8080", Ch07DaHinh.formatEntry("port", 8080));
        assertEquals("x=null", Ch07DaHinh.formatEntry("x", null));
        assertEquals("flag=true", Ch07DaHinh.formatEntry("flag", "true"));
    }
}
