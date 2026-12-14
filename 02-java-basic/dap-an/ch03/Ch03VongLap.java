package javabasic.ch03;

/** ĐÁP ÁN chương 3 – thử tự làm trước khi xem! */
public class Ch03VongLap {

    public static int tongTu1DenN(int n) {
        int tong = 0;
        for (int i = 1; i <= n; i++) {
            tong += i;
        }
        return tong;
    }

    public static long giaiThua(int n) {
        if (n < 0) throw new IllegalArgumentException("n phai >= 0");
        long kq = 1;
        for (int i = 2; i <= n; i++) {
            kq *= i;
        }
        return kq;
    }

    public static boolean laSoNguyenTo(int n) {
        if (n < 2) return false;
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) return false; // gặp ước số -> dừng ngay
        }
        return true;
    }

    public static String fizzBuzz(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i > 1) sb.append(',');
            if (i % 15 == 0) sb.append("FizzBuzz");
            else if (i % 3 == 0) sb.append("Fizz");
            else if (i % 5 == 0) sb.append("Buzz");
            else sb.append(i);
        }
        return sb.toString();
    }

    public static int tongChuSo(int n) {
        int tong = 0;
        while (n > 0) {
            tong += n % 10; // lấy chữ số cuối
            n /= 10;        // bỏ chữ số cuối
        }
        return tong;
    }

    public static long fibonacci(int n) {
        long truoc = 0, sau = 1;
        for (int i = 0; i < n; i++) {
            long tiep = truoc + sau;
            truoc = sau;
            sau = tiep;
        }
        return truoc;
    }
}
