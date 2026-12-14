package coachm1.l09;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * LESSON 9 – Date-Time API (LocalDate bất biến) và exception: checked vs unchecked, Error vs Exception.
 * Chạy:  mvn test -Dtest=L09DateTimeExceptionTest
 */
public class L09DateTimeException {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Bài 1: baseDate cộng thêm daysAhead ngày, định dạng "yyyy-MM-dd".
     * Ví dụ: 2026-11-10 + 3 -> "2026-11-13"
     *
     * LocalDate BẤT BIẾN (immutable): plusDays() KHÔNG sửa object cũ mà trả về object MỚI.
     * Gọi startDate.plusDays(3); mà không gán lại thì kết quả bị vứt đi.
     */
    public static String formatFutureDate(LocalDate baseDate, int daysAhead) {
        return baseDate.plusDays(daysAhead).format(DATE_FORMAT);
    }

    /**
     * Bài 2: Đổi chuỗi thành số cổng. Parse sau khi trim; sai định dạng thì trả fallback.
     * Ví dụ: " 8080 " -> 8080; "abc" -> fallback
     * Integer.parseInt ném NumberFormatException (unchecked, con của RuntimeException) -> bắt bằng try-catch.
     */
    public static int parsePortOrDefault(String rawPort, int fallback) {
        try {
            return Integer.parseInt(rawPort.trim());
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    /**
     * Bài 3 (trace ngày): Đọc đoạn code:
     *   LocalDate startDate = LocalDate.of(2026, 11, 10);
     *   startDate.plusDays(3);                       // KHÔNG gán -> bị bỏ
     *   LocalDate dueDate = startDate.plusDays(5);
     * Trả về chuỗi "<startDate> -> <dueDate>". Kết quả mong đợi: "2026-11-10 -> 2026-11-15"
     */
    public static String traceImmutable() {
        LocalDate startDate = LocalDate.of(2026, 11, 10);
        startDate.plusDays(3); // trả về ngày mới nhưng không ai giữ -> vô tác dụng
        LocalDate dueDate = startDate.plusDays(5);
        return startDate + " -> " + dueDate;
    }

    /**
     * Bài 4 (Error vs Exception): Error (như OutOfMemoryError) KHÔNG phải Exception; cả hai là anh em dưới Throwable.
     * Viết method: try { throw new OutOfMemoryError("Heap exhausted"); } catch (Exception e) { log "Caught Exception" }
     * finally { log "Cleanup" }, nhưng BỌC ngoài để test có thể thấy log. Cụ thể:
     *  - Ghi log vào StringBuilder log (tham số).
     *  - catch (Exception e) KHÔNG bắt được Error nên log KHÔNG có "Caught Exception".
     *  - finally LUÔN chạy nên log có "Cleanup".
     *  - Error vẫn lan ra khỏi method (test dùng assertThrows(OutOfMemoryError.class, ...)).
     */
    public static void runErrorDemo(StringBuilder log) {
        try {
            throw new OutOfMemoryError("Heap exhausted");
        } catch (Exception e) {
            log.append("Caught Exception;");
        } finally {
            log.append("Cleanup;");
        }
    }

    /**
     * Bài 5 (checked vs unchecked): Trả về true nếu loại exception này là CHECKED (bắt buộc throws/try-catch).
     * Checked = con của Exception nhưng KHÔNG phải con của RuntimeException (vd IOException).
     * Unchecked = RuntimeException và con (IllegalArgumentException, NullPointerException...), hoặc Error.
     */
    public static boolean isChecked(Class<? extends Throwable> type) {
        return Exception.class.isAssignableFrom(type) && !RuntimeException.class.isAssignableFrom(type);
    }
}
