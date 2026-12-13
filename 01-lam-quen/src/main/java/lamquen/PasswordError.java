package lamquen;

import java.util.Objects;
import java.util.function.Predicate;
import java.util.regex.Pattern;

/**
 * Một quy tắc mật khẩu = MÃ LỖI + câu hiển thị + điều kiện để mật khẩu ĐẠT quy tắc đó.
 *
 * Mỗi quy tắc dùng một Regex NHỎ, riêng (không gộp cả vào một regex dài) để biết chính xác quy tắc NÀO sai.
 * Mọi regex ở đây đều đơn giản, không có nhóm lồng nhau hay lặp lồng nhau, nên chạy trong thời gian tuyến tính
 * theo độ dài chuỗi (không dính lỗi "ReDoS": regex bị chạy cực chậm với chuỗi do kẻ tấn công cố ý tạo ra).
 *
 * Muốn thêm quy tắc mới: thêm ĐÚNG MỘT dòng vào danh sách bên dưới.
 * Danh sách lỗi trả ra luôn theo đúng thứ tự khai báo ở đây.
 */
public enum PasswordError {

    REQUIRED("Password is required", Objects::nonNull),

    // Kiểm tra độ dài tối đa bằng length() (rất nhanh, không duyệt chuỗi). PasswordValidator kiểm tra quy tắc này
    // TRƯỚC khi chạy các regex bên dưới, để chuỗi khổng lồ bị chặn ngay (xem lý do trong PasswordValidator).
    TOO_LONG("Password is too long", p -> p.length() <= PasswordError.MAX_LENGTH),

    // (?s) = cho phép dấu chấm khớp cả ký tự xuống dòng; ".{8,}" = có một đoạn dài từ 8 ký tự trở lên
    TOO_SHORT("Password is too short", contains("(?s).{" + PasswordError.MIN_LENGTH + ",}")),

    // Chỉ nhận chữ cái ASCII A-Z. Chữ hoa có dấu (Ậ, Đ...) không tính, vì ký tự có dấu bị chặn ở INVALID_CHARACTERS.
    MISSING_UPPERCASE("Password must contain an uppercase letter", contains("[A-Z]")),
    MISSING_DIGIT("Password must contain a digit", contains("[0-9]")),

    // \p{Punct} = một trong các ký tự đặc biệt ASCII: ! " # $ % & ' ( ) * + , - . / : ; < = > ? @ [ \ ] ^ _ ` { | } ~
    MISSING_SPECIAL_CHAR("Password must contain a special character", contains("\\p{Punct}")),

    // \s = dấu cách, tab, xuống dòng...;  \p{Z} = các loại khoảng trắng Unicode (gồm cả khoảng trắng không ngắt dòng)
    CONTAINS_WHITESPACE("Password must not contain whitespace", contains("[\\s\\p{Z}]").negate()),

    // Chỉ cho phép ký tự ASCII hiển thị được, từ mã 0x20 (dấu cách) đến 0x7E (dấu ~).
    // Nghĩa là chặn: chữ tiếng Việt và mọi chữ có dấu, emoji, ký tự toàn chiều rộng (Ａ), khoảng trắng đặc biệt,
    // và ký tự điều khiển như null (\u0000), tab, xuống dòng, DEL.
    // Vì chặn toàn bộ ký tự ngoài ASCII nên KHÔNG cần chuẩn hóa Unicode (NFC/NFD) ở đây: chữ "ậ" viết kiểu gộp
    // hay kiểu tách (a + dấu) đều có ký tự ngoài ASCII và đều bị từ chối như nhau.
    INVALID_CHARACTERS("Password may only contain English letters, digits and symbols (no accents or Vietnamese letters)",
            contains("[^\\x20-\\x7E]").negate());

    // Hằng số khai báo SAU danh sách quy tắc. Trong enum, tham chiếu chúng phải kèm tên lớp (PasswordError.MIN_LENGTH).
    static final int MIN_LENGTH = 8;
    static final int MAX_LENGTH = 32;

    private final String message;
    private final Predicate<String> rule;   // "hàm nhận mật khẩu, trả true nếu mật khẩu ĐẠT quy tắc này"

    PasswordError(String message, Predicate<String> rule) {
        this.message = message;
        this.rule = rule;
    }

    public String getMessage() {
        return message;
    }

    boolean isSatisfiedBy(String password) {
        return rule.test(password);
    }

    /** Tạo điều kiện "chuỗi có CHỨA đoạn khớp regex". Regex được biên dịch MỘT lần, dùng lại cho mọi lần kiểm tra. */
    private static Predicate<String> contains(String regex) {
        Pattern pattern = Pattern.compile(regex);
        return text -> pattern.matcher(text).find();
    }
}
