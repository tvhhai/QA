package lamquen;

import java.util.List;

/**
 * Kết quả kiểm tra mật khẩu: HOẶC là Valid, HOẶC là Invalid kèm danh sách lỗi. Không có khả năng thứ ba.
 *
 * "sealed" (niêm phong) = chỉ những kiểu được liệt kê (ở đây là Valid và Invalid, khai báo ngay bên dưới) mới
 * được implements interface này. Giống union type trong TypeScript:  type Result = Valid | Invalid
 * Lợi ích: ai dùng ValidationResult cũng biết CHẮC chỉ có 2 trường hợp, trình biên dịch kiểm tra được.
 *
 * "record" = gói dữ liệu bất biến. Chỉ cần khai báo các trường; Java tự sinh constructor, getter (errors()),
 * equals, hashCode, toString. Giống một object readonly trong TypeScript.
 */
public sealed interface ValidationResult {

    /** Mật khẩu hợp lệ. Không cần dữ liệu đi kèm nên record không có trường nào. */
    record Valid() implements ValidationResult {
    }

    /** Mật khẩu không hợp lệ, kèm các mã lỗi. */
    record Invalid(List<PasswordError> errors) implements ValidationResult {
        // "Compact constructor": chạy trước khi gán trường. List.copyOf tạo bản sao KHÔNG sửa được,
        // nên dù người gọi sửa danh sách gốc sau đó, kết quả này vẫn không bị đổi theo.
        public Invalid {
            errors = List.copyOf(errors);
        }
    }

    /** Nhà máy: danh sách lỗi rỗng thì là Valid, ngược lại là Invalid. */
    static ValidationResult of(List<PasswordError> errors) {
        return errors.isEmpty() ? new Valid() : new Invalid(errors);
    }
}
