package javabasic.ch07;

import java.util.List;
import java.util.Locale;
import java.util.Objects;

/** ĐÁP ÁN chương 7 – thử tự làm trước khi xem! */
public class Ch07DaHinh {

    public abstract static class HinhHoc {
        public abstract double dienTich();

        public abstract double chuVi();

        public String moTa() {
            return getClass().getSimpleName() + " dien tich=" + String.format(Locale.ROOT, "%.2f", dienTich());
        }
    }

    public static class HinhTron extends HinhHoc {
        private final double banKinh;

        public HinhTron(double banKinh) {
            this.banKinh = banKinh;
        }

        @Override
        public double dienTich() {
            return Math.PI * banKinh * banKinh;
        }

        @Override
        public double chuVi() {
            return 2 * Math.PI * banKinh;
        }
    }

    public static class HinhChuNhat extends HinhHoc {
        private final double dai;
        private final double rong;

        public HinhChuNhat(double dai, double rong) {
            this.dai = dai;
            this.rong = rong;
        }

        @Override
        public double dienTich() {
            return dai * rong;
        }

        @Override
        public double chuVi() {
            return 2 * (dai + rong);
        }
    }

    public static double tongDienTich(List<HinhHoc> dsHinh) {
        double tong = 0;
        for (HinhHoc h : dsHinh) {
            tong += h.dienTich(); // đa hình: tự gọi đúng bản của HinhTron / HinhChuNhat
        }
        return tong;
    }

    public interface GiamGia {
        double apDung(double gia);
    }

    public static class GiamPhanTram implements GiamGia {
        private final double phanTram;

        public GiamPhanTram(double phanTram) {
            this.phanTram = phanTram;
        }

        @Override
        public double apDung(double gia) {
            return gia * (100 - phanTram) / 100;
        }
    }

    public static class GiamTienMat implements GiamGia {
        private final double soTien;

        public GiamTienMat(double soTien) {
            this.soTien = soTien;
        }

        @Override
        public double apDung(double gia) {
            return Math.max(0, gia - soTien);
        }
    }

    public static double giaSauGiam(double gia, GiamGia g) {
        return g.apDung(gia);
    }

    public static class NhanVien {
        private final double luongCoBan;

        public NhanVien(double luongCoBan) {
            this.luongCoBan = luongCoBan;
        }

        public double luong() {
            return luongCoBan;
        }
    }

    public static class QuanLy extends NhanVien {
        private final double phuCap;

        public QuanLy(double luongCoBan, double phuCap) {
            super(luongCoBan);
            this.phuCap = phuCap;
        }

        @Override
        public double luong() {
            return super.luong() + phuCap;
        }
    }

    public static class SanPham {
        private final String ma;
        private final String ten;

        public SanPham(String ma, String ten) {
            this.ma = ma;
            this.ten = ten;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            SanPham that = (SanPham) o;
            return Objects.equals(ma, that.ma);
        }

        @Override
        public int hashCode() {
            return Objects.hash(ma);
        }

        @Override
        public String toString() {
            return ma + ":" + ten;
        }
    }
}
