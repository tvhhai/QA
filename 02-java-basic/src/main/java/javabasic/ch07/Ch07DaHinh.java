package javabasic.ch07;

import java.util.List;

/**
 * CHƯƠNG 7 – Kế thừa, abstract, interface, đa hình, equals/hashCode.
 * Chạy:  mvn test -Dtest=Ch07DaHinhTest
 */
public class Ch07DaHinh {

    /** Lớp trừu tượng cho sẵn – KHÔNG sửa. Mỗi hình con phải tự tính diện tích và chu vi. */
    public abstract static class HinhHoc {
        public abstract double dienTich();

        public abstract double chuVi();

        public String moTa() {
            return getClass().getSimpleName() + " dien tich=" + String.format("%.2f", dienTich());
        }
    }

    /**
     * Bài 1a: HinhTron kế thừa HinhHoc. dienTich = PI * r * r; chuVi = 2 * PI * r.
     * (Dùng Math.PI)
     */
    public static class HinhTron extends HinhHoc {
        // TODO: field bán kính

        public HinhTron(double banKinh) {
            throw new UnsupportedOperationException("TODO Bai 1a");
        }

        @Override
        public double dienTich() {
            throw new UnsupportedOperationException("TODO Bai 1a");
        }

        @Override
        public double chuVi() {
            throw new UnsupportedOperationException("TODO Bai 1a");
        }
    }

    /** Bài 1b: HinhChuNhat kế thừa HinhHoc. dienTich = dai * rong; chuVi = 2 * (dai + rong). */
    public static class HinhChuNhat extends HinhHoc {
        // TODO: field dài, rộng

        public HinhChuNhat(double dai, double rong) {
            throw new UnsupportedOperationException("TODO Bai 1b");
        }

        @Override
        public double dienTich() {
            throw new UnsupportedOperationException("TODO Bai 1b");
        }

        @Override
        public double chuVi() {
            throw new UnsupportedOperationException("TODO Bai 1b");
        }
    }

    /**
     * Bài 2 (đa hình): tổng diện tích của danh sách hình (có thể trộn tròn, chữ nhật, ...).
     * Chỉ cần gọi h.dienTich() – Java tự chọn đúng phiên bản của từng hình.
     */
    public static double tongDienTich(List<HinhHoc> dsHinh) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /** Interface cho sẵn: một cách giảm giá. */
    public interface GiamGia {
        double apDung(double gia);
    }

    /** Bài 3a: giảm theo phần trăm. new GiamPhanTram(10).apDung(200) -> 180 */
    public static class GiamPhanTram implements GiamGia {
        public GiamPhanTram(double phanTram) {
            throw new UnsupportedOperationException("TODO Bai 3a");
        }

        @Override
        public double apDung(double gia) {
            throw new UnsupportedOperationException("TODO Bai 3a");
        }
    }

    /** Bài 3b: giảm trừ thẳng một số tiền, nhưng giá không bao giờ âm. new GiamTienMat(50).apDung(30) -> 0 */
    public static class GiamTienMat implements GiamGia {
        public GiamTienMat(double soTien) {
            throw new UnsupportedOperationException("TODO Bai 3b");
        }

        @Override
        public double apDung(double gia) {
            throw new UnsupportedOperationException("TODO Bai 3b");
        }
    }

    /** Bài 3c: dùng interface như một "kiểu". Chỉ cần gọi g.apDung(gia). */
    public static double giaSauGiam(double gia, GiamGia g) {
        throw new UnsupportedOperationException("TODO Bai 3c");
    }

    /** Lớp cha cho sẵn – KHÔNG sửa. */
    public static class NhanVien {
        private final double luongCoBan;

        public NhanVien(double luongCoBan) {
            this.luongCoBan = luongCoBan;
        }

        public double luong() {
            return luongCoBan;
        }
    }

    /**
     * Bài 4: QuanLy kế thừa NhanVien, có thêm phụ cấp.
     * luong() = lương của NhanVien (gọi super.luong()) + phụ cấp.
     */
    public static class QuanLy extends NhanVien {
        // TODO: field phụ cấp

        public QuanLy(double luongCoBan, double phuCap) {
            super(luongCoBan);
            throw new UnsupportedOperationException("TODO Bai 4");
        }

        @Override
        public double luong() {
            throw new UnsupportedOperationException("TODO Bai 4");
        }
    }

    /**
     * Bài 5: SanPham so sánh bằng nhau theo MÃ (ma), không quan tâm tên.
     * Viết equals + hashCode (dùng java.util.Objects) và toString() trả về "ma:ten".
     */
    public static class SanPham {
        // TODO: field ma, ten

        public SanPham(String ma, String ten) {
            throw new UnsupportedOperationException("TODO Bai 5");
        }

        // TODO: equals, hashCode, toString
    }
}
