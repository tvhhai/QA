package javabasic.vidu;

import static javabasic.chay.Chay.vd;

/**
 * Ví dụ chương 1 – chạy file này để xem kết quả thật của từng ví dụ trong tài liệu.
 * Chạy: xem HUONG-DAN.md (mục "Chạy ví dụ").
 */
public class ViDu01 {

    public static void main(String[] args) {
        vd("ch01#1", "Chương trình đầu tiên");
        System.out.println("Xin chào QA!");   // in ra màn hình

        vd("ch01#2", "Khai báo biến");
        int tuoi = 25;              // số nguyên
        double diem = 8.5;          // số thực
        boolean daDangNhap = true;  // đúng / sai
        char hang = 'A';            // 1 ký tự (nháy ĐƠN)
        String ten = "Lan";         // chuỗi (nháy KÉP)
        final int MAX_THU_LAI = 3;  // final = hằng số
        var ds = new java.util.ArrayList<String>(); // var: Java tự suy ra kiểu
        ds.add("a");
        System.out.println("tuoi = " + tuoi);
        System.out.println("diem = " + diem);
        System.out.println("daDangNhap = " + daDangNhap);
        System.out.println("hang = " + hang);
        System.out.println("ten = " + ten);
        System.out.println("MAX_THU_LAI = " + MAX_THU_LAI);
        System.out.println("ds = " + ds + "  (kiểu " + ds.getClass().getSimpleName() + ")");

        vd("ch01#3", "Ép kiểu");
        long l = 100;        // int -> long: tự động
        double d = l;        // long -> double: tự động
        int i = (int) 3.99;  // double -> int: phải ép, cắt phần lẻ, KHÔNG làm tròn
        System.out.println("l = " + l);
        System.out.println("d = " + d);
        System.out.println("i = " + i);

        vd("ch01#4", "Chia số nguyên");
        System.out.println(7 / 2);                 // số nguyên chia số nguyên = số nguyên
        System.out.println(7 / 2.0);               // chỉ cần một vế là double
        System.out.println((double) 7 / 2);        // ép TRƯỚC khi chia
        System.out.println((double) (7 / 2));      // ép SAU khi đã chia sai – vô ích

        vd("ch01#5", "In và định dạng");
        System.out.println("Tổng = " + 5);          // nối chuỗi bằng dấu +
        System.out.printf(java.util.Locale.ROOT, "%.2f%n", 3.14159);       // %n = xuống dòng
        String s = String.format("%02d:%02d", 5, 7); // %02d = số nguyên, đệm 0 cho đủ 2 chữ số
        System.out.println(s);
        // Đọc từ bàn phím (cần người dùng gõ nên ví dụ này không tự chạy):
        //   var sc = new java.util.Scanner(System.in);
        //   int n = sc.nextInt();
    }
}
