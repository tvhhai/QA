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

    /**
     * Bài 6 (bổ sung từ Automation Coach M1): So sánh 2 chuỗi theo CẢ HAI cách, trả về dạng "<a == b> / <a.equals(b)>".
     * Ví dụ: a = "Admin", b = new String("Admin")  ->  "false / true"
     *
     * Nhớ: "==" so ĐỊA CHỈ (hai biến có trỏ cùng một object không); new String(...) luôn tạo object MỚI nên ra false.
     * ".equals" so NỘI DUNG nên ra true. Vì vậy so chuỗi thì LUÔN dùng equals.
     */
    public static String soSanhChuoi(String a, String b) {
        return (a == b) + " / " + a.equals(b);
    }

    /**
     * Bài 7 (bổ sung từ Automation Coach M1): true nếu text (bỏ khoảng trắng 2 đầu) bằng "Active", KHÔNG phân biệt hoa thường.
     * text = null thì trả false, KHÔNG được ném NullPointerException.
     * Ví dụ: " Active " -> true; "active" -> true; null -> false; "Inactive" -> false
     *
     * Gợi ý: gọi equals trên chuỗi cố định ("Active".equalsIgnoreCase(x)) hoặc kiểm tra null trước rồi mới trim().
     */
    public static boolean isStatusActive(String text) {
        return text != null && "Active".equalsIgnoreCase(text.trim());
    }
}
