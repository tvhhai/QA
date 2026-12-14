package javabasic.ch02;

/**
 * CHƯƠNG 2 – Toán tử, if/else, switch.
 * Chạy:  mvn test -Dtest=Ch02RenhNhanhTest
 */
public class Ch02RenhNhanh {

    /**
     * Bài 1: Năm nhuận khi chia hết cho 400, HOẶC chia hết cho 4 nhưng không chia hết cho 100.
     * Ví dụ: 2024 -> true, 1900 -> false, 2000 -> true
     */
    public static boolean laNamNhuan(int nam) {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /**
     * Bài 2: Xếp loại theo điểm (thang 10):
     * >= 8 "GIOI"; >= 6.5 "KHA"; >= 5 "TRUNG BINH"; còn lại "YEU".
     * Điểm < 0 hoặc > 10 -> "KHONG HOP LE".
     */
    public static String xepLoai(double diem) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /**
     * Bài 3: Số ngày trong tháng (có xét năm nhuận cho tháng 2). Dùng switch.
     * Tháng không hợp lệ (không thuộc 1..12) -> ném IllegalArgumentException.
     */
    public static int soNgayTrongThang(int thang, int nam) {
        throw new UnsupportedOperationException("TODO Bai 3");
    }

    /**
     * Bài 4: Tiền điện bậc thang (đơn vị: đồng).
     * 50 số đầu: 1800đ/số; từ 51 đến 100: 2000đ/số; từ 101 trở đi: 2500đ/số.
     * Ví dụ: 120 số = 50*1800 + 50*2000 + 20*2500 = 240000
     */
    public static int tienDien(int soKwh) {
        throw new UnsupportedOperationException("TODO Bai 4");
    }

    /**
     * Bài 5: Trả về "CHAN" hoặc "LE". Hãy dùng toán tử 3 ngôi (điều_kiện ? a : b).
     */
    public static String chanLe(int n) {
        throw new UnsupportedOperationException("TODO Bai 5");
    }

    /**
     * Bài 6 (bổ sung từ Automation Coach M1 – short-circuit): true nếu text KHÁC null VÀ chứa "Success". text = null thì trả false.
     * Dùng && (hai dấu): vế trái sai thì vế phải KHÔNG chạy, nên text.contains(...) không bao giờ gọi trên null.
     */
    public static boolean containsSuccess(String text) {
        throw new UnsupportedOperationException("TODO Bai 6");
    }

    /**
     * Bài 7 (bẫy & đơn): viết y hệt bài 6 nhưng dùng toán tử & (MỘT dấu).
     * & đơn KHÔNG short-circuit: cả hai vế luôn được tính. text = null thì text.contains(...) vẫn chạy -> NullPointerException.
     * (Test kiểm tra đúng điều này. Trong code thật hầu như luôn dùng &&.)
     */
    public static boolean containsSuccessKhongShortCircuit(String text) {
        throw new UnsupportedOperationException("TODO Bai 7");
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
        throw new UnsupportedOperationException("TODO Bai 8");
    }
}
