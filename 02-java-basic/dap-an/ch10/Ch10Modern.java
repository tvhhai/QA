package javabasic.ch10;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/** ĐÁP ÁN chương 10 – thử tự làm trước khi xem! */
public class Ch10Modern {

    public enum TrangThai {
        PASS, FAIL, SKIP;

        public boolean laThatBai() {
            return this == FAIL;
        }
    }

    public static TrangThai tuChuoi(String s) {
        if (s == null) return TrangThai.SKIP;
        for (TrangThai t : TrangThai.values()) {
            if (t.name().equalsIgnoreCase(s)) return t;
        }
        return TrangThai.SKIP;
    }

    public record TestCase(String ten, TrangThai trangThai, int thoiGianMs) {}

    public static List<String> tenCacCaseFail(List<TestCase> ds) {
        return ds.stream()
                .filter(tc -> tc.trangThai().laThatBai())
                .map(TestCase::ten)
                .toList();
    }

    public static int tongBinhPhuongSoChan(List<Integer> ds) {
        return ds.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(n -> n * n)
                .sum();
    }

    public static Map<TrangThai, Long> demTheoTrangThai(List<TestCase> ds) {
        return ds.stream().collect(Collectors.groupingBy(TestCase::trangThai, Collectors.counting()));
    }

    public static Optional<TestCase> caseChamNhat(List<TestCase> ds) {
        return ds.stream().max(Comparator.comparingInt(TestCase::thoiGianMs));
    }

    public static <T> List<T> loc(List<T> ds, Predicate<T> dieuKien) {
        List<T> kq = new ArrayList<>();
        for (T x : ds) {
            if (dieuKien.test(x)) kq.add(x);
        }
        return kq;
    }
}
