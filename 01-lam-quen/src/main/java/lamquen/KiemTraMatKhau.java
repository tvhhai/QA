package lamquen;

/**
 * Đây là "code của ứng dụng" (không phải code test) để bạn tập viết test cho một hàm Java thuần.
 *
 * Quy tắc mật khẩu hợp lệ:
 *   1) Dài ít nhất 8 ký tự
 *   2) Có ít nhất 1 chữ HOA
 *   3) Có ít nhất 1 chữ số
 *   4) Không chứa khoảng trắng
 */
public class KiemTraMatKhau {

    // "static" nghĩa là gọi thẳng KiemTraMatKhau.hopLe("...") mà không cần tạo đối tượng.
    // "boolean" là kiểu chỉ có 2 giá trị: true (đúng) hoặc false (sai).
    public static boolean hopLe(String matKhau) {
        // null = "không có gì". Nếu không kiểm tra, dòng dưới sẽ văng lỗi NullPointerException.
        if (matKhau == null) {
            return false;
        }
        if (matKhau.length() < 8) {
            return false;
        }
        if (matKhau.contains(" ")) {
            return false;
        }

        boolean coChuHoa = false;
        boolean coChuSo = false;
        // Duyệt từng ký tự trong chuỗi
        for (char c : matKhau.toCharArray()) {
            if (Character.isUpperCase(c)) {
                coChuHoa = true;
            }
            if (Character.isDigit(c)) {
                coChuSo = true;
            }
        }
        return coChuHoa && coChuSo;
    }
}
