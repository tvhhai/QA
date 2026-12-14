package javabasic.ch09;

import java.util.List;

/**
 * CHƯƠNG 9 – Exception: try / catch / finally, throw, throws, exception tự định nghĩa.
 * Chạy:  mvn test -Dtest=Ch09ExceptionTest
 */
public class Ch09Exception {

    /**
     * Bài 1: Chuyển chuỗi thành số nguyên. Chuỗi null hoặc không phải số (vd "abc", "12x", "") -> trả macDinh.
     * Ví dụ: parseIntAnToan("42", -1) -> 42;  parseIntAnToan("abc", -1) -> -1
     * Gợi ý: Integer.parseInt ném NumberFormatException khi sai định dạng.
     */
    public static int parseIntAnToan(String s, int macDinh) {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /**
     * Bài 2: Chia 2 số thực. Nếu mẫu số bằng 0 -> ném IllegalArgumentException("Mau so phai khac 0").
     * Ví dụ: chia(10, 4) -> 2.5
     */
    public static double chia(double tu, double mau) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /**
     * Exception tự định nghĩa (checked – kế thừa Exception nên bắt buộc xử lý hoặc khai báo throws).
     * Cho sẵn khung, bạn viết constructor và getThieu().
     */
    public static class SoDuKhongDuException extends Exception {
        // TODO: field thieu (số tiền còn thiếu)

        public SoDuKhongDuException(double thieu) {
            super("TODO"); // TODO: message = "Thieu " + thieu
            throw new UnsupportedOperationException("TODO Bai 3a");
        }

        public double getThieu() {
            throw new UnsupportedOperationException("TODO Bai 3a");
        }
    }

    /**
     * Bài 3b: Rút tiền. Nếu soTien > soDu -> ném SoDuKhongDuException với thieu = soTien - soDu.
     * Ngược lại trả về số dư mới. Ví dụ: rut(100, 30) -> 70.0
     */
    public static double rut(double soDu, double soTien) throws SoDuKhongDuException {
        throw new UnsupportedOperationException("TODO Bai 3b");
    }

    /**
     * Bài 4 (finally): Ghi lại vào log theo đúng thứ tự:
     *   thêm "mo" -> (nếu nemLoi thì ném IllegalStateException("loi"); nếu không thì thêm "lam") -> LUÔN thêm "dong".
     * Dù có lỗi hay không, "dong" PHẢI được ghi (đó là tác dụng của finally).
     * Ví dụ: không lỗi -> log = [mo, lam, dong]; có lỗi -> log = [mo, dong] và exception vẫn bay ra ngoài.
     */
    public static void chayCoDong(List<String> log, boolean nemLoi) {
        throw new UnsupportedOperationException("TODO Bai 4");
    }
}
