package javabasic.ch13;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.time.format.DateTimeFormatter;

/** ĐÁP ÁN chương 13 – thử tự làm trước khi xem! */
public class Ch13XuLy {

    private static final Pattern EMAIL = Pattern.compile("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+");
    private static final Pattern MA_DON = Pattern.compile("\\bDH\\d{4}\\b");

    public static boolean laEmailHopLe(String s) {
        return s != null && EMAIL.matcher(s).matches();
    }

    public static List<String> timMaDon(String text) {
        List<String> kq = new ArrayList<>();
        Matcher m = MA_DON.matcher(text);
        while (m.find()) kq.add(m.group());
        return kq;
    }

    public static String taoJson(String ten, int tuoi) {
        return """
                {
                  "ten": "%s",
                  "tuoi": %d
                }
                """.formatted(ten, tuoi);
    }

    public static long soNgayGiua(String tu, String den) {
        return ChronoUnit.DAYS.between(LocalDate.parse(tu), LocalDate.parse(den));
    }

    public static String thuTrongTuan(String ngayIso) {
        DayOfWeek d = LocalDate.parse(ngayIso).getDayOfWeek();
        return switch (d) {
            case MONDAY -> "Thu Hai";
            case TUESDAY -> "Thu Ba";
            case WEDNESDAY -> "Thu Tu";
            case THURSDAY -> "Thu Nam";
            case FRIDAY -> "Thu Sau";
            case SATURDAY -> "Thu Bay";
            case SUNDAY -> "Chu Nhat";
        };
    }

    public static BigDecimal tongCoVat(List<String> gia) {
        BigDecimal tong = BigDecimal.ZERO;
        for (String g : gia) tong = tong.add(new BigDecimal(g));
        return tong.multiply(new BigDecimal("1.10")).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Bài 7 (bổ sung từ Automation Coach M1 – LocalDate bất biến): ngayGoc cộng thêm soNgay ngày, định dạng "yyyy-MM-dd".
     * Ví dụ: 2026-11-10 + 3 -> "2026-11-13".
     *
     * LocalDate BẤT BIẾN (immutable): plusDays() KHÔNG sửa object cũ mà trả về object MỚI.
     * Gọi ngay.plusDays(3); mà không dùng/gán kết quả thì bị vứt đi, ngay vẫn như cũ.
     */
    public static String ngayTuongLai(LocalDate ngayGoc, int soNgay) {
        return ngayGoc.plusDays(soNgay).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    /**
     * Bài 8 (cộng tháng vào ngày 31): đoạn
     *   LocalDate start = LocalDate.of(2026, 1, 31);
     *   LocalDate next = start.plusMonths(1);
     * Trả về chuỗi "<start> -> <next>". Tháng 2/2026 chỉ có 28 ngày nên LocalDate KHÔNG ném lỗi mà lùi về ngày
     * cuối tháng hợp lệ; còn start không đổi vì bất biến. Kết quả mong đợi: "2026-01-31 -> 2026-02-28".
     */
    public static String traceCuoiThang() {
        LocalDate start = LocalDate.of(2026, 1, 31);
        LocalDate next = start.plusMonths(1);
        return start + " -> " + next;
    }
}
