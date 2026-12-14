package javabasic.vidu;

import static javabasic.chay.Chay.vd;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Ví dụ chương 13 – regex, text block, ngày giờ, BigDecimal. */
public class ViDu13 {

    public static void main(String[] args) {
        vd("ch13#1", "Regex");
        System.out.println("2026-12-14".matches("\\d{4}-\\d{2}-\\d{2}"));     // toàn bộ chuỗi phải khớp

        Pattern p = Pattern.compile("\\bDH\\d{4}\\b");      // biên dịch MỘT LẦN, dùng lại nhiều lần
        Matcher m = p.matcher("Don DH0012 va DH0345");
        while (m.find()) {                                  // tìm lần lượt từng chỗ khớp
            System.out.println(m.group());
        }

        Matcher kv = Pattern.compile("(\\w+)=(\\w+)").matcher("mau=do");   // lấy nhóm
        if (kv.matches()) {
            System.out.println("group(1) = " + kv.group(1) + ", group(2) = " + kv.group(2));
        }
        System.out.println("a1b22c".replaceAll("\\d+", "#"));

        vd("ch13#2", "Text block");
        String json = """
                {
                  "ten": "%s",
                  "tuoi": %d
                }
                """.formatted("An", 20);
        System.out.print(json);

        vd("ch13#3", "Ngày giờ (java.time)");
        LocalDate d = LocalDate.parse("2026-12-14");        // dạng ISO yyyy-MM-dd
        System.out.println("d.plusDays(30)    = " + d.plusDays(30));     // object MỚI
        System.out.println("d (không đổi)     = " + d);
        System.out.println("d.getDayOfWeek()  = " + d.getDayOfWeek());
        System.out.println("DAYS.between      = " + ChronoUnit.DAYS.between(d, d.plusDays(30)));
        try {
            LocalDate.of(2026, 2, 29);
        } catch (java.time.DateTimeException e) {
            System.out.println("LocalDate.of(2026, 2, 29) -> DateTimeException: " + e.getMessage());
        }
        var dinhDang = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(d.format(dinhDang));
        System.out.println(LocalDate.parse("14/12/2026", dinhDang));    // parse theo định dạng riêng
        System.out.println(Duration.ofMinutes(90).toHours());

        vd("ch13#4", "BigDecimal cho tiền");
        System.out.println(0.1 + 0.2);                                       // double không chính xác
        System.out.println(new BigDecimal("0.1").add(new BigDecimal("0.2")));   // chính xác

        BigDecimal gia = new BigDecimal("19.99");           // LUÔN đưa vào CHUỖI
        System.out.println(gia.multiply(new BigDecimal("1.10"))
                .setScale(2, RoundingMode.HALF_UP));          // làm tròn 2 chữ số
        System.out.println(gia.compareTo(new BigDecimal("20")) < 0);   // so sánh bằng compareTo
    }
}
