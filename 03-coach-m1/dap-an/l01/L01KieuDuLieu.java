package coachm1.l01;

/**
 * LESSON 1 – Biến, kiểu dữ liệu, scope, so sánh String an toàn với null.
 * Chạy:  mvn test -Dtest=L01KieuDuLieuTest
 *
 * Ví dụ trên Coach: "false / true", "env = env", "Enabled".equals(x).
 */
public class L01KieuDuLieu {

    /**
     * Bài 1: So sánh 2 chuỗi theo CẢ HAI cách, trả về đúng dạng "<a == b> / <a.equals(b)>".
     * Ví dụ: a = "Admin", b = new String("Admin")  ->  "false / true"
     *
     * Nói cho dễ nhớ:
     *  - "==" so ĐỊA CHỈ (2 biến có trỏ cùng 1 object không?). new String(...) luôn tạo object MỚI nên ra false.
     *  - ".equals" so NỘI DUNG (các ký tự có giống nhau không?) nên ra true.
     * => So chuỗi thì LUÔN dùng equals, đừng dùng ==.
     */
    public static String soSanhChuoi(String a, String b) {
        return (a == b) + " / " + a.equals(b);
    }

    /**
     * Bài 2: true nếu text (sau khi bỏ khoảng trắng 2 đầu) bằng "Active", KHÔNG phân biệt hoa thường.
     * text = null thì trả false, KHÔNG được ném NullPointerException.
     * Ví dụ: " Active " -> true; "active" -> true; null -> false; "Inactive" -> false
     *
     * Gợi ý: kiểm tra null trước rồi mới gọi trim(). Hoặc để literal đứng trước: "Active".equalsIgnoreCase(x).
     */
    public static boolean isStatusActive(String text) {
        // null && ... -> vế phải không chạy nếu null (xem Lesson 2). Literal đứng trước cũng null-safe.
        return text != null && "Active".equalsIgnoreCase(text.trim());
    }

    /**
     * Bài 3: Bẫy "tự gán cho chính mình". Class này có field env, và setter có tham số CÙNG TÊN env.
     * Viết lại setEnvironment sao cho field env THỰC SỰ được cập nhật.
     *
     * Bẫy: viết "env = env;" thì chỉ gán tham số cho chính nó, field vẫn là giá trị cũ ("informal").
     * Cách đúng: this.env = env;   (this = "của object này", phân biệt với tham số cùng tên)
     */
    public static class ConfigHolder {
        private String env = "informal";

        public void setEnvironment(String env) {
            this.env = env;
        }

        public String getEnv() {
            return env;
        }
    }
}
