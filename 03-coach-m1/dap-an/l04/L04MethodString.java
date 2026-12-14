package coachm1.l04;

/**
 * LESSON 4 – Method, overloading, thao tác String (trim, split, format).
 * Chạy:  mvn test -Dtest=L04MethodStringTest
 */
public class L04MethodString {

    /** Mẫu mã badge, ví dụ "[QA-0042]". %s = chuỗi, %04d = số nguyên rộng 4, đệm số 0 bên trái. (Có sẵn.) */
    public static final String BADGE_TPL = "[%s-%04d]";

    /**
     * Bài 1: Lấy HỌ CUỐI (từ cuối cùng) của họ tên. Tên có thể thừa khoảng trắng nhiều chỗ.
     * Ví dụ: " Minh   Van   Nguyen " -> "Nguyen"
     *
     * Gợi ý: trim() để bỏ khoảng trắng 2 đầu, rồi split("\\s+") (\\s+ = 1 hoặc nhiều khoảng trắng).
     * Bẫy: split(" ") (1 dấu cách) với nhiều dấu cách sẽ sinh phần tử rỗng "" làm lệch chỉ số.
     */
    public static String extractLastName(String fullName) {
        String[] parts = fullName.trim().split("\\s+");
        return parts[parts.length - 1];
    }

    /**
     * Bài 2: Tạo mã badge theo BADGE_TPL: formatBadgeCode("QA", 42) -> "[QA-0042]".
     */
    public static String formatBadgeCode(String dept, int sequence) {
        return String.format(BADGE_TPL, dept, sequence);
    }

    /**
     * Bài 3: Mã hóa đơn: invoiceCode("qa", 42) -> "INV-QA-0042" (dept viết HOA, số đủ 4 chữ số).
     * Dạng format: "INV-%s-%04d".
     */
    public static String invoiceCode(String dept, int number) {
        return String.format("INV-%s-%04d", dept.toUpperCase(), number);
    }

    /**
     * Bài 4 (overloading, phần 1): formatPrice(double) -> "12.50 USD" (2 chữ số thập phân, đơn vị USD).
     *
     * Overloading = CÙNG TÊN, KHÁC DANH SÁCH THAM SỐ (số lượng / kiểu / thứ tự).
     * Kiểu trả về và tên biến KHÔNG thuộc "chữ ký" method: formatPrice(double) trả String và
     * formatPrice(double) trả void là TRÙNG nhau -> lỗi "already defined".
     */
    public static String formatPrice(double amount) {
        return formatPrice(amount, "USD");
    }

    /** Bài 4 (overloading, phần 2): formatPrice(12.5, "VND") -> "12.50 VND". */
    public static String formatPrice(double amount, String currency) {
        return String.format("%.2f %s", amount, currency);
    }
}
