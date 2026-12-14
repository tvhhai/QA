package javabasic.ch07;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;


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

/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch07DaHinhChay {
    @Chay.Ten("Bai 1: HinhTron, HinhChuNhat")
    void bai1_hinh() {
        HinhHoc tron = new HinhTron(2);
        assertEquals("tron.dienTich()", Math.PI * 4, tron.dienTich(), 0.0001);
        assertEquals("tron.chuVi()", Math.PI * 4, tron.chuVi(), 0.0001);

        HinhHoc cn = new HinhChuNhat(3, 4);
        assertEquals("cn.dienTich()", 12, cn.dienTich(), 0.0001);
        assertEquals("cn.chuVi()", 14, cn.chuVi(), 0.0001);
        assertEquals("cn.moTa()", "HinhChuNhat dien tich=12.00", cn.moTa());
    }
    @Chay.Ten("Bai 2: tongDienTich (da hinh)")
    void bai2_tongDienTich() {
        List<HinhHoc> ds = List.of(new HinhChuNhat(2, 3), new HinhChuNhat(1, 1), new HinhTron(1));
        assertEquals("Ch07DaHinh.tongDienTich(ds)", 6 + 1 + Math.PI, Ch07DaHinh.tongDienTich(ds), 0.0001);
        assertEquals("Ch07DaHinh.tongDienTich(List.of())", 0, Ch07DaHinh.tongDienTich(List.of()), 0.0001);
    }
    @Chay.Ten("Bai 3: interface GiamGia")
    void bai3_giamGia() {
        assertEquals("new GiamPhanTram(10).apDung(200)", 180, new GiamPhanTram(10).apDung(200), 0.0001);
        assertEquals("new GiamTienMat(50).apDung(200)", 150, new GiamTienMat(50).apDung(200), 0.0001);
        assertEquals("new GiamTienMat(50).apDung(30)", 0, new GiamTienMat(50).apDung(30), 0.0001, "gia khong duoc am");

        GiamGia g = new GiamPhanTram(50);
        assertEquals("Ch07DaHinh.giaSauGiam(100, g)", 50, Ch07DaHinh.giaSauGiam(100, g), 0.0001);
        // dùng lambda cũng là một GiamGia (interface chỉ có 1 method)
        assertEquals("Ch07DaHinh.giaSauGiam(100, gia -> gia - 1)", 99, Ch07DaHinh.giaSauGiam(100, gia -> gia - 1), 0.0001);
    }
    @Chay.Ten("Bai 4: QuanLy ke thua NhanVien")
    void bai4_quanLy() {
        NhanVien nv = new NhanVien(1000);
        NhanVien ql = new QuanLy(1000, 300); // biến kiểu cha, object con
        assertEquals("nv.luong()", 1000, nv.luong(), 0.0001);
        assertEquals("ql.luong()", 1300, ql.luong(), 0.0001);
    }
    @Chay.Ten("Bai 5: SanPham equals/hashCode/toString")
    void bai5_sanPham() {
        SanPham a = new SanPham("SP01", "Chuot");
        SanPham b = new SanPham("SP01", "Chuot khong day");
        SanPham c = new SanPham("SP02", "Chuot");
        assertEquals("b", a, b);
        assertEquals("b.hashCode()", a.hashCode(), b.hashCode());
        assertNotEquals("c", a, c);
        assertNotEquals("null", a, null);
        assertEquals("a.toString()", "SP01:Chuot", a.toString());

        Set<SanPham> set = new HashSet<>(List.of(a, c));
        set.add(b);
        assertEquals("set.size()", 2, set.size(), "b trung ma voi a nen khong them vao Set");
    }
    @Chay.Ten("Bai 6: Template Method (XuatBaoCao)")
    void bai6_templateMethod() {
        assertEquals("new Ch07DaHinh.XuatGachDauDong().export(new String[] {\"a\", \"b\"})", "REPORT\n- a\n- b", new Ch07DaHinh.XuatGachDauDong().export(new String[] {"a", "b"}));
        assertEquals("new Ch07DaHinh.XuatGachDauDong().export(new String[] {})", "REPORT", new Ch07DaHinh.XuatGachDauDong().export(new String[] {}));
    }
    @Chay.Ten("Bai 7: moTa (instanceof truoc khi ep kieu)")
    void bai7_moTa() {
        assertEquals("Ch07DaHinh.moTa(\"abc\")", "text:abc", Ch07DaHinh.moTa("abc"));
        assertEquals("Ch07DaHinh.moTa(42)", "number:42", Ch07DaHinh.moTa(42));
        assertEquals("Ch07DaHinh.moTa(3.14)", "unknown", Ch07DaHinh.moTa(3.14));
        assertEquals("Ch07DaHinh.moTa(null)", "unknown", Ch07DaHinh.moTa(null));
    }
    @Chay.Ten("Bai 8: formatEntry (Boolean.TRUE.equals + String.valueOf)")
    void bai8_formatEntry() {
        assertEquals("Ch07DaHinh.formatEntry(\"debug\", true)", "debug=ENABLED", Ch07DaHinh.formatEntry("debug", true));
        assertEquals("Ch07DaHinh.formatEntry(\"debug\", false)", "debug=false", Ch07DaHinh.formatEntry("debug", false));
        assertEquals("Ch07DaHinh.formatEntry(\"port\", 8080)", "port=8080", Ch07DaHinh.formatEntry("port", 8080));
        assertEquals("Ch07DaHinh.formatEntry(\"x\", null)", "x=null", Ch07DaHinh.formatEntry("x", null));
        assertEquals("Ch07DaHinh.formatEntry(\"flag\", \"true\")", "flag=true", Ch07DaHinh.formatEntry("flag", "true"));
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch07DaHinhChay());
    }
}
