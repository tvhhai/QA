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

    /**
     * Bài 6 (bổ sung từ Automation Coach M1 – short-circuit): true nếu text KHÁC null VÀ chứa "Success". text = null thì trả false.
     * Dùng && (hai dấu): vế trái sai thì vế phải KHÔNG chạy, nên text.contains(...) không bao giờ gọi trên null.
     */
    public static boolean containsSuccess(String text) {
        return text != null && text.contains("Success");
    }

    /**
     * Bài 7 (bẫy & đơn): viết y hệt bài 6 nhưng dùng toán tử & (MỘT dấu).
     * & đơn KHÔNG short-circuit: cả hai vế luôn được tính. text = null thì text.contains(...) vẫn chạy -> NullPointerException.
     * (Test kiểm tra đúng điều này. Trong code thật hầu như luôn dùng &&.)
     */
    public static boolean containsSuccessKhongShortCircuit(String text) {
        return text != null & text.contains("Success");
    }

    /**
     * Bài 8 (đọc trace tăng trước/sau): đoạn code
     *   int x = 5;
     *   int y = x++ + ++x;
     *   System.out.println(x + " " + y);
     * Trả về chuỗi được in ra. Kết quả mong đợi: "7 12".
     *
     * x++ : dùng giá trị CŨ (5) rồi mới tăng x lên 6.  ++x : tăng x lên 7 TRƯỚC rồi mới dùng (7).  y = 5 + 7 = 12.
     */
    public static String traceTangTruocSau() {
        int x = 5;
        int y = x++ + ++x;
        return x + " " + y;
    }
}
