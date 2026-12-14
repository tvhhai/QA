package javabasic.ch01;

/** ĐÁP ÁN chương 1 – thử tự làm trước khi xem! */
public class Ch01CoBan {

    public static int tinhTuoi(int namSinh, int namHienTai) {
        return namHienTai - namSinh;
    }

    public static double trungBinhCong(int a, int b) {
        // (a + b) / 2 là chia số nguyên -> mất phần lẻ. Chia cho 2.0 để ra số thực.
        return (a + b) / 2.0;
    }

    public static double doCSangF(double doC) {
        return doC * 9 / 5 + 32;
    }

    public static String doiGiay(int tongGiay) {
        int gio = tongGiay / 3600;
        int phut = (tongGiay % 3600) / 60;
        int giay = tongGiay % 60;
        return String.format("%02d:%02d:%02d", gio, phut, giay);
    }

    public static double bmi(double kg, double met) {
        double raw = kg / (met * met);
        return Math.round(raw * 10) / 10.0;
    }
}
