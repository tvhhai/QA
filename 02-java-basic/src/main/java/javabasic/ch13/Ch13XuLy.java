package javabasic.ch13;

import java.math.BigDecimal;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * CHƯƠNG 13 – Regex, text block, ngày giờ (java.time), BigDecimal.
 * Chạy:  mvn test -Dtest=Ch13XuLyTest
 */
public class Ch13XuLy {

    /**
     * Bài 1: Email hợp lệ đơn giản: phần trước @ gồm chữ/số/_ . + -, sau @ là tên miền có ít nhất một dấu chấm.
     * Hợp lệ: "an.nguyen@mail.com", "a+b@x.co.uk".  Không hợp lệ: "an@", "@mail.com", "an@mail", "a b@x.com", null.
     * Gợi ý: String.matches(regex) hoặc Pattern.compile(...).matcher(s).matches(). Regex gợi ý:
     *   "[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+"
     */
    public static boolean laEmailHopLe(String s) {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /**
     * Bài 2: Tìm TẤT CẢ mã đơn hàng trong văn bản; mã có dạng "DH" + đúng 4 chữ số (DH0001). Giữ thứ tự xuất hiện.
     * Ví dụ: "Don DH0012 va DH0345, loi DH12" -> ["DH0012", "DH0345"]
     * Gợi ý: Pattern.compile("DH\\d{4}").matcher(text); while (m.find()) { m.group() }
     * Lưu ý: "DH12345" chứa "DH1234" -> hãy dùng \\b (ranh giới từ) để chỉ lấy mã đứng riêng: "\\bDH\\d{4}\\b".
     */
    public static List<String> timMaDon(String text) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /**
     * Bài 3 (TEXT BLOCK): Trả về chuỗi JSON đúng định dạng sau, bằng text block + formatted():
     *
     * {
     *   "ten": "An",
     *   "tuoi": 20
     * }
     *
     * (kết thúc bằng một dấu xuống dòng \n vì """ đóng nằm ở dòng riêng). Dùng "%s" và "%d" trong text block.
     */
    public static String taoJson(String ten, int tuoi) {
        throw new UnsupportedOperationException("TODO Bai 3");
    }

    /**
     * Bài 4: Số ngày giữa hai ngày dạng ISO "yyyy-MM-dd" (đến - từ; có thể âm).
     * Ví dụ: soNgayGiua("2026-01-01", "2026-03-01") -> 59
     * Gợi ý: LocalDate.parse(...) và ChronoUnit.DAYS.between(a, b)
     */
    public static long soNgayGiua(String tu, String den) {
        throw new UnsupportedOperationException("TODO Bai 4");
    }

    /**
     * Bài 5: Thứ trong tuần của một ngày ISO, trả "Thu Hai" ... "Thu Bay", "Chu Nhat" (dùng switch trên DayOfWeek).
     * Ví dụ: "2026-12-14" -> "Thu Hai"
     */
    public static String thuTrongTuan(String ngayIso) {
        throw new UnsupportedOperationException("TODO Bai 5");
    }

    /**
     * Bài 6 (BigDecimal): Cộng các giá tiền (cho dạng chuỗi), cộng 10% VAT, làm tròn 2 chữ số thập phân HALF_UP.
     * Ví dụ: ["0.1", "0.2"] -> 0.33;   ["19.99", "5.01"] -> 27.50
     * Gợi ý: new BigDecimal("0.1") (đưa CHUỖI, không đưa double), add, multiply, setScale(2, RoundingMode.HALF_UP)
     */
    public static BigDecimal tongCoVat(List<String> gia) {
        throw new UnsupportedOperationException("TODO Bai 6");
    }

    /**
     * Bài 7 (bổ sung từ Automation Coach M1 – LocalDate bất biến): ngayGoc cộng thêm soNgay ngày, định dạng "yyyy-MM-dd".
     * Ví dụ: 2026-11-10 + 3 -> "2026-11-13".
     *
     * LocalDate BẤT BIẾN (immutable): plusDays() KHÔNG sửa object cũ mà trả về object MỚI.
     * Gọi ngay.plusDays(3); mà không dùng/gán kết quả thì bị vứt đi, ngay vẫn như cũ.
     */
    public static String ngayTuongLai(LocalDate ngayGoc, int soNgay) {
        throw new UnsupportedOperationException("TODO Bai 7");
    }

    /**
     * Bài 8 (cộng tháng vào ngày 31): đoạn
     *   LocalDate start = LocalDate.of(2026, 1, 31);
     *   LocalDate next = start.plusMonths(1);
     * Trả về chuỗi "<start> -> <next>". Tháng 2/2026 chỉ có 28 ngày nên LocalDate KHÔNG ném lỗi mà lùi về ngày
     * cuối tháng hợp lệ; còn start không đổi vì bất biến. Kết quả mong đợi: "2026-01-31 -> 2026-02-28".
     */
    public static String traceCuoiThang() {
        throw new UnsupportedOperationException("TODO Bai 8");
    }
}
