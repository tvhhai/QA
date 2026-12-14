package javabasic.ch02;

/** ĐÁP ÁN chương 2 – thử tự làm trước khi xem! */
public class Ch02RenhNhanh {

    public static boolean laNamNhuan(int nam) {
        return nam % 400 == 0 || (nam % 4 == 0 && nam % 100 != 0);
    }

    public static String xepLoai(double diem) {
        if (diem < 0 || diem > 10) return "KHONG HOP LE";
        if (diem >= 8) return "GIOI";
        if (diem >= 6.5) return "KHA";
        if (diem >= 5) return "TRUNG BINH";
        return "YEU";
    }

    public static int soNgayTrongThang(int thang, int nam) {
        return switch (thang) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> laNamNhuan(nam) ? 29 : 28;
            default -> throw new IllegalArgumentException("Thang khong hop le: " + thang);
        };
    }

    public static int tienDien(int soKwh) {
        int tong = 0;
        // bậc 1: tối đa 50 số
        tong += Math.min(soKwh, 50) * 1800;
        // bậc 2: phần từ 51 đến 100
        if (soKwh > 50) tong += (Math.min(soKwh, 100) - 50) * 2000;
        // bậc 3: phần từ 101 trở đi
        if (soKwh > 100) tong += (soKwh - 100) * 2500;
        return tong;
    }

    public static String chanLe(int n) {
        return n % 2 == 0 ? "CHAN" : "LE";
    }
}
