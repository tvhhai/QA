package javabasic.ch01;

/**
 * CHƯƠNG 1 – Biến, kiểu dữ liệu, ép kiểu.
 * Cách làm: sửa phần "TODO" (xóa dòng throw, viết code thật), rồi chạy: mvn
 * test -Dtest=Ch01CoBanTest
 */
public class Ch01CoBan {

    /**
     * Bài 1: Tính tuổi = năm hiện tại - năm sinh.
     * Ví dụ: tinhTuoi(2000, 2026) -> 26
     */
    public static int tinhTuoi(int namSinh, int namHienTai) {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /**
     * Bài 2: Trung bình cộng của 2 số nguyên, kết quả là số thực (có phần lẻ).
     * Ví dụ: trungBinhCong(3, 4) -> 3.5 (coi chừng chia 2 số nguyên cho nhau!)
     */
    public static double trungBinhCong(int a, int b) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /**
     * Bài 3: Đổi độ C sang độ F. F = C * 9 / 5 + 32
     * Ví dụ: doCSangF(100) -> 212.0
     */
    public static double doCSangF(double doC) {
        throw new UnsupportedOperationException("TODO Bai 3");
    }

    /**
     * Bài 4: Đổi tổng số giây thành chuỗi "hh:mm:ss" (mỗi phần luôn 2 chữ số).
     * Ví dụ: doiGiay(3725) -> "01:02:05"
     * Gợi ý: chia lấy nguyên (/) và chia lấy dư (%), rồi
     * String.format("%02d:%02d:%02d", ...)
     */
    public static String doiGiay(int tongGiay) {
        throw new UnsupportedOperationException("TODO Bai 4");
    }

    /**
     * Bài 5: Chỉ số BMI = cân nặng (kg) / (chiều cao (m) * chiều cao (m)), làm tròn
     * 1 chữ số thập phân.
     * Ví dụ: bmi(70, 1.75) -> 22.9
     * Gợi ý: Math.round(x * 10) / 10.0
     */
    public static double bmi(double kg, double met) {
        throw new UnsupportedOperationException("TODO Bai 5");
    }

    private String env = "informal";

    public void setEnvironment(String envs) {
        System.out.println(env);
        env = envs;
    }

    public void printEnvironment() {
        setEnvironment("staging");
        System.out.println(this.env);
    }

    public static void main(String[] args) {
        int total = 7;
        int passed = 5;
        double rate = passed / (double) total * 100;
        System.out.println(rate);
    }

    /**
     * Bài 6 (bổ sung từ Automation Coach M1): So sánh 2 chuỗi theo CẢ HAI cách, trả về dạng "<a == b> / <a.equals(b)>".
     * Ví dụ: a = "Admin", b = new String("Admin")  ->  "false / true"
     *
     * Nhớ: "==" so ĐỊA CHỈ (hai biến có trỏ cùng một object không); new String(...) luôn tạo object MỚI nên ra false.
     * ".equals" so NỘI DUNG nên ra true. Vì vậy so chuỗi thì LUÔN dùng equals.
     */
    public static String soSanhChuoi(String a, String b) {
        throw new UnsupportedOperationException("TODO Bai 6");
    }

    /**
     * Bài 7 (bổ sung từ Automation Coach M1): true nếu text (bỏ khoảng trắng 2 đầu) bằng "Active", KHÔNG phân biệt hoa thường.
     * text = null thì trả false, KHÔNG được ném NullPointerException.
     * Ví dụ: " Active " -> true; "active" -> true; null -> false; "Inactive" -> false
     *
     * Gợi ý: gọi equals trên chuỗi cố định ("Active".equalsIgnoreCase(x)) hoặc kiểm tra null trước rồi mới trim().
     */
    public static boolean isStatusActive(String text) {
        throw new UnsupportedOperationException("TODO Bai 7");
    }
}
