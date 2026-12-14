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
}
