package javabasic.vidu;

import static javabasic.chay.Chay.vd;

/** Ví dụ chương 3 – vòng lặp. */
public class ViDu03 {

    static boolean laSoNguyenTo(int n) {
        if (n < 2) return false;
        // Gặp 1 ước số là biết ngay, không cần thử tiếp
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        vd("ch03#1", "Vòng for");
        for (int i = 1; i <= 5; i++) {   // (khởi tạo; điều kiện; bước nhảy)
            System.out.println("Lần " + i);
        }

        vd("ch03#2", "while và do-while");
        int n = 12345, tong = 0;
        while (n > 0) {
            tong += n % 10;   // lấy chữ số cuối
            n /= 10;          // bỏ chữ số cuối
        }
        System.out.println("tong = " + tong);

        int soLan = 0;
        do { soLan++; } while (soLan < 3);   // chạy xong mới kiểm tra
        System.out.println("soLan = " + soLan);

        vd("ch03#3", "break / return và for-each");
        System.out.println("17 là số nguyên tố? " + laSoNguyenTo(17));
        System.out.println("18 là số nguyên tố? " + laSoNguyenTo(18));
        int[] a = {4, 8, 15};
        for (int x : a) System.out.println(x);
    }
}
