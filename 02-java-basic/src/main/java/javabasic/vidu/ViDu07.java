package javabasic.vidu;

import static javabasic.chay.Chay.vd;

import java.util.List;

/** Ví dụ chương 7 – kế thừa, abstract, interface, đa hình, equals/hashCode. */
public class ViDu07 {

    static class NhanVien {
        protected double luongCoBan;
        NhanVien(double luongCoBan) { this.luongCoBan = luongCoBan; }
        double luong() { return luongCoBan; }
    }

    static class QuanLy extends NhanVien {
        private double phuCap;
        QuanLy(double luongCoBan, double phuCap) {
            super(luongCoBan);          // gọi constructor cha – phải là dòng ĐẦU TIÊN
            this.phuCap = phuCap;
        }
        @Override
        double luong() { return super.luong() + phuCap; }   // tái dùng bản của cha
    }

    abstract static class HinhHoc {
        abstract double dienTich();            // con BẮT BUỘC viết
        String moTa() { return "dt=" + dienTich(); }   // method thường, dùng chung
    }

    static class HinhTron extends HinhHoc {
        private double r;
        HinhTron(double r) { this.r = r; }
        @Override double dienTich() { return Math.PI * r * r; }
    }

    static class HinhChuNhat extends HinhHoc {
        private double dai, rong;
        HinhChuNhat(double dai, double rong) { this.dai = dai; this.rong = rong; }
        @Override double dienTich() { return dai * rong; }
    }

    interface GiamGia { double apDung(double gia); }

    static class SanPham {
        private final String ma;
        SanPham(String ma) { this.ma = ma; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            SanPham that = (SanPham) o;
            return java.util.Objects.equals(ma, that.ma);
        }
        @Override public int hashCode() { return java.util.Objects.hash(ma); }
    }

    public static void main(String[] args) {
        vd("ch07#1", "Kế thừa và super");
        NhanVien nv = new NhanVien(1000);
        NhanVien ql = new QuanLy(2000, 500);   // khai báo kiểu cha, object thật là con
        System.out.println("nhân viên: " + nv.luong());
        System.out.println("quản lý:   " + ql.luong());

        vd("ch07#2", "abstract class, interface, lambda");
        HinhHoc tron = new HinhTron(1);
        System.out.println(tron.moTa());
        GiamGia nuaGia = gia -> gia / 2;
        System.out.println("giảm một nửa 100 -> " + nuaGia.apDung(100));

        vd("ch07#3", "Đa hình: mỗi hình tự tính theo cách của nó");
        List<HinhHoc> ds = List.of(new HinhTron(1), new HinhChuNhat(2, 3));
        double tong = 0;
        for (HinhHoc h : ds) tong += h.dienTich();
        System.out.println("tổng diện tích = " + tong);

        vd("ch07#4", "equals và hashCode");
        SanPham a = new SanPham("SP01");
        SanPham b = new SanPham("SP01");
        System.out.println("a == b      : " + (a == b));
        System.out.println("a.equals(b) : " + a.equals(b));
        System.out.println("cùng hashCode: " + (a.hashCode() == b.hashCode()));
    }
}
