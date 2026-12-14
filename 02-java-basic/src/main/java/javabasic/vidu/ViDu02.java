package javabasic.vidu;

import static javabasic.chay.Chay.vd;

/** Ví dụ chương 2 – toán tử, if/else, switch, ternary, so sánh chuỗi. */
public class ViDu02 {

    static String xepLoai(double diem) {
        String xepLoai;
        if (diem >= 8) {
            xepLoai = "GIOI";
        } else if (diem >= 6.5) {
            xepLoai = "KHA";
        } else {
            xepLoai = "TRUNG BINH";
        }
        return xepLoai;
    }

    static int soNgay(int thang) {
        int ngay = switch (thang) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> 28;
            default -> throw new IllegalArgumentException("Tháng sai: " + thang);
        };
        return ngay;
    }

    public static void main(String[] args) {
        vd("ch02#1", "Toán tử");
        int n = 17;
        boolean chan = n % 2 == 0;            // false
        boolean hopLe = n > 0 && n < 100;     // true
        int x = 5;  x += 3;  x++;             // x = 9
        System.out.println("chan = " + chan);
        System.out.println("hopLe = " + hopLe);
        System.out.println("x = " + x);

        vd("ch02#2", "if / else if / else");
        for (double diem : new double[] {9, 7, 5}) {
            System.out.println("diem " + diem + " -> " + xepLoai(diem));
        }

        vd("ch02#3", "switch kiểu mới (có giá trị trả về)");
        System.out.println("tháng 2 có " + soNgay(2) + " ngày");
        System.out.println("tháng 12 có " + soNgay(12) + " ngày");
        try {
            soNgay(13);
        } catch (IllegalArgumentException e) {
            System.out.println("tháng 13 -> lỗi: " + e.getMessage());
        }

        vd("ch02#4", "Toán tử 3 ngôi");
        String kq = (n % 2 == 0) ? "CHAN" : "LE";   // điều_kiện ? nếu_đúng : nếu_sai
        System.out.println("n = " + n + " -> " + kq);

        vd("ch02#5", "So sánh chuỗi: == hay equals");
        String a = "Admin";
        String b = new String("Admin");
        System.out.println(a == b);       // so sánh ĐỊA CHỈ (hai object khác nhau)
        System.out.println(a.equals(b));  // so sánh NỘI DUNG
        System.out.println("admin".equalsIgnoreCase(a));
    }
}
