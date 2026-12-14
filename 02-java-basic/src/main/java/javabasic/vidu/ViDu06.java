package javabasic.vidu;

import static javabasic.chay.Chay.vd;

/** Ví dụ chương 6 – class, object, constructor, đóng gói, static. */
public class ViDu06 {

    public static class SinhVien {
        private String ten;          // field (dữ liệu)
        private double diemToan;

        public SinhVien(String ten, double diemToan) {   // constructor: chạy khi `new`
            this.ten = ten;           // this.ten = field,  ten = tham số
            this.diemToan = diemToan;
        }

        public double getDiemToan() { return diemToan; }  // getter

        @Override
        public String toString() { return ten + " - " + diemToan; }   // println(sv) tự gọi toString
    }

    public static class TaiKhoan {
        private double soDu;

        public TaiKhoan(double soDu) { this.soDu = soDu; }

        public void rut(double soTien) {
            if (soTien <= 0 || soTien > soDu)
                throw new IllegalArgumentException("Số tiền không hợp lệ");
            soDu -= soTien;
        }
        public double getSoDu() { return soDu; }
    }

    public static class DoiTuongDem {
        private static int soLuong = 0;                 // một bản duy nhất
        public DoiTuongDem() { soLuong++; }
        public static int soLuongDaTao() { return soLuong; }
    }

    public static void main(String[] args) {
        vd("ch06#1", "Class, constructor, getter");
        SinhVien sv = new SinhVien("An", 8);
        System.out.println(sv.getDiemToan());

        vd("ch06#2", "Đóng gói: field private, method giữ luật");
        TaiKhoan tk = new TaiKhoan(100);
        tk.rut(30);
        System.out.println("sau khi rút 30, số dư = " + tk.getSoDu());
        try {
            tk.rut(500);
        } catch (IllegalArgumentException e) {
            System.out.println("rút 500 -> lỗi: " + e.getMessage());
        }

        vd("ch06#3", "Field static dùng chung");
        new DoiTuongDem();
        new DoiTuongDem();
        System.out.println(DoiTuongDem.soLuongDaTao());

        vd("ch06#4", "toString và NullPointerException");
        System.out.println(sv);          // tự gọi toString()
        SinhVien x = null;
        try {
            x.getDiemToan();
        } catch (NullPointerException e) {
            System.out.println("x.getDiemToan() -> NullPointerException");
        }
    }
}
