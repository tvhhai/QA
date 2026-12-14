package coachm1.l02;

/**
 * LESSON 2 – Toán tử, short-circuit &&, ternary ? :, static và final.
 * Chạy:  mvn test -Dtest=L02ToanTuTest
 */
public class L02ToanTu {

    /**
     * static final = HẰNG SỐ DÙNG CHUNG:
     *  - static : thuộc về class, gọi L02ToanTu.DEFAULT_REGION, không cần new.
     *  - final  : gán 1 lần, không gán lại được.
     * (Hằng số có sẵn, không phải làm.)
     */
    public static final String DEFAULT_REGION = "APAC";

    public static final int DEFAULT_MAX_RETRIES = 3;

    /**
     * Bài 1: Số giây timeout. customSec > 0 thì dùng customSec, ngược lại dùng 15. Viết bằng ternary 1 dòng.
     * Ví dụ: 30 -> 30; 0 -> 15; -5 -> 15
     *
     * Ternary:  điềuKiện ? giáTrịNếuĐúng : giáTrịNếuSai
     */
    public static int resolveTimeout(int customSec) {
        return customSec > 0 ? customSec : 15;
    }

    /**
     * Bài 2: Giới hạn số lần retry: requested lớn hơn DEFAULT_MAX_RETRIES thì chỉ cho tối đa DEFAULT_MAX_RETRIES.
     * Ví dụ: 10 -> 3; 2 -> 2
     * Vì sao method này static? Vì nó không dùng trạng thái của object nào, chỉ tính toán từ tham số.
     */
    public static int clampRetries(int requested) {
        return requested > DEFAULT_MAX_RETRIES ? DEFAULT_MAX_RETRIES : requested;
    }

    /**
     * Bài 3 (short-circuit): true nếu text KHÁC null VÀ chứa "Success". text = null thì trả false, không lỗi.
     *
     * Dùng && (hai dấu): vế trái sai thì vế phải KHÔNG được chạy -> text.contains(...) không bao giờ gọi trên null.
     */
    public static boolean containsSuccess(String text) {
        return text != null && text.contains("Success");
    }

    /**
     * Bài 4 (bẫy & đơn): Viết y hệt bài 3 nhưng dùng toán tử & (MỘT dấu).
     * & đơn KHÔNG short-circuit: cả hai vế luôn được tính. Khi text = null thì vế phải text.contains(...)
     * vẫn chạy -> NullPointerException. Test kiểm tra đúng điều này.
     */
    public static boolean containsSuccessNoShortCircuit(String text) {
        return text != null & text.contains("Success");
    }

    /**
     * Bài 5 (đọc trace): Đoạn code gốc trên Coach:
     *   int defaultTimeout = 10;
     *   int timeoutSec = isSlowReport ? defaultTimeout * 6 : defaultTimeout + 5;
     *   System.out.println("Timeout=" + timeoutSec);
     * Viết method trả về chuỗi sẽ được in ra. isSlowReport = false -> "Timeout=15"; true -> "Timeout=60".
     */
    public static String traceTimeout(boolean isSlowReport) {
        int defaultTimeout = 10;
        int timeoutSec = isSlowReport ? defaultTimeout * 6 : defaultTimeout + 5;
        return "Timeout=" + timeoutSec;
    }
}
