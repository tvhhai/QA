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
}
