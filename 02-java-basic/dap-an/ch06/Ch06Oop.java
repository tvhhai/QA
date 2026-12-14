package javabasic.ch06;

/** ĐÁP ÁN chương 6 – thử tự làm trước khi xem! */
public class Ch06Oop {

    public static class SinhVien {
        private final String ten;
        private final double diemToan;
        private final double diemLy;

        public SinhVien(String ten, double diemToan, double diemLy) {
            this.ten = ten; // this.ten = field, ten = tham số
            this.diemToan = diemToan;
            this.diemLy = diemLy;
        }

        public String getTen() {
            return ten;
        }

        public double diemTrungBinh() {
            return (diemToan + diemLy) / 2;
        }

        @Override
        public String toString() {
            return ten + " - " + diemTrungBinh();
        }
    }

    public static class TaiKhoan {
        private double soDu;

        public TaiKhoan(double soDuBanDau) {
            if (soDuBanDau < 0) throw new IllegalArgumentException("So du ban dau khong am");
            this.soDu = soDuBanDau;
        }

        public void nap(double soTien) {
            if (soTien <= 0) throw new IllegalArgumentException("So tien nap phai > 0");
            soDu += soTien;
        }

        public void rut(double soTien) {
            if (soTien <= 0) throw new IllegalArgumentException("So tien rut phai > 0");
            if (soTien > soDu) throw new IllegalArgumentException("Khong du so du");
            soDu -= soTien;
        }

        public double getSoDu() {
            return soDu;
        }
    }

    public static class Diem {
        private final double x;
        private final double y;

        public Diem(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }

        public double khoangCach(Diem khac) {
            double dx = x - khac.x;
            double dy = y - khac.y;
            return Math.sqrt(dx * dx + dy * dy);
        }

        public Diem dichChuyen(double dx, double dy) {
            return new Diem(x + dx, y + dy);
        }
    }

    public static class DoiTuongDem {
        private static int soLuong = 0; // static: dùng chung cho cả class

        public DoiTuongDem() {
            soLuong++;
        }

        public static int soLuongDaTao() {
            return soLuong;
        }
    }
}
