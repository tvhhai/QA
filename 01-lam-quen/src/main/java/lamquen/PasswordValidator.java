package lamquen;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Đây là "code của ứng dụng" (không phải code test) để bạn tập viết test cho một hàm Java thuần.
 *
 * Quy tắc mật khẩu hợp lệ (chi tiết trong PasswordError):
 *   1) Dài từ 8 đến 32 ký tự
 *   2) Có ít nhất 1 chữ HOA (A-Z), 1 chữ số (0-9), 1 ký tự đặc biệt (! @ # ...)
 *   3) Không chứa khoảng trắng
 *   4) Chỉ gồm ký tự ASCII hiển thị được: không chữ tiếng Việt/có dấu, không emoji, không ký tự điều khiển
 *
 * LƯU Ý BẢO MẬT: hàm này chỉ kiểm tra "mật khẩu có đúng dạng không". Nó KHÔNG làm mật khẩu "an toàn".
 * Chuỗi như  A1';DROP--x  vẫn là mật khẩu hợp lệ về dạng. Phòng thủ thật nằm ở chỗ khác: dùng câu truy vấn có tham số
 * (không ghép chuỗi vào SQL), băm mật khẩu trước khi lưu, không ghi mật khẩu vào log, giới hạn kích thước request,
 * giới hạn số lần thử đăng nhập.
 */
public final class PasswordValidator {

    private PasswordValidator() {
        // Class chỉ có hàm static, không cho tạo đối tượng (new PasswordValidator()) vì vô nghĩa.
    }

    /** Trả về DANH SÁCH mã lỗi của các quy tắc bị vi phạm. Danh sách rỗng nghĩa là mật khẩu hợp lệ. */
    public static List<PasswordError> validate(String password) {
        // null phải xử lý trước: các quy tắc khác sẽ văng NullPointerException nếu nhận null.
        if (!PasswordError.REQUIRED.isSatisfiedBy(password)) {
            return List.of(PasswordError.REQUIRED);
        }
        // PHÒNG THỦ: chuỗi quá dài bị chặn NGAY, trước khi chạy các regex. Nếu kẻ tấn công gửi một chuỗi vài chục MB,
        // ta không tốn công duyệt nó nhiều lần. length() trả về tức thì. (Vẫn cần giới hạn kích thước ở tầng web.)
        if (!PasswordError.TOO_LONG.isSatisfiedBy(password)) {
            return List.of(PasswordError.TOO_LONG);
        }
        return Arrays.stream(PasswordError.values())
                .filter(error -> !error.isSatisfiedBy(password))   // giữ lại quy tắc mà mật khẩu KHÔNG đạt
                .toList();
    }

    // "static" nghĩa là gọi thẳng PasswordValidator.isValid("...") mà không cần tạo đối tượng.
    public static boolean isValid(String password) {
        return validate(password).isEmpty();
    }

    /** Cùng kết quả như validate(), nhưng gói thành Valid hoặc Invalid (xem ValidationResult). */
    public static ValidationResult check(String password) {
        return ValidationResult.of(validate(password));
    }

    /**
     * Lỗi ĐẦU TIÊN, hoặc "không có lỗi nào".
     *
     * Optional<T> = "một giá trị kiểu T có thể có hoặc không". Giống  T | undefined  trong TypeScript,
     * nhưng buộc người gọi phải xử lý trường hợp "không có", thay vì để null âm thầm gây lỗi sau.
     * Ví dụ dùng: firstError(pw).map(PasswordError::getMessage).orElse("OK")   (giống ?. và ?? trong TS)
     * Hợp khi giao diện chỉ muốn hiện MỘT thông báo lỗi mỗi lần.
     */
    public static Optional<PasswordError> firstError(String password) {
        return validate(password).stream().findFirst();
    }
}
