package javabasic.vidu;

import static javabasic.chay.Chay.vd;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/** Ví dụ chương 10 – enum, record, lambda, Stream, Optional. */
public class ViDu10 {

    enum TrangThai {
        PASS, FAIL, SKIP;
        boolean laThatBai() { return this == FAIL; }      // enum có thể có method
    }

    record TestCase(String ten, TrangThai trangThai, int thoiGianMs) {}

    public static void main(String[] args) {
        vd("ch10#1", "enum");
        TrangThai t = TrangThai.valueOf("PASS");      // từ chuỗi
        System.out.println(t.name());
        System.out.println("FAIL.laThatBai() = " + TrangThai.FAIL.laThatBai());
        for (TrangThai x : TrangThai.values()) {      // duyệt mọi giá trị
            System.out.println("giá trị: " + x);
        }
        switch (t) {
            case PASS -> System.out.println("switch: đạt");
            case FAIL -> System.out.println("switch: lỗi");
            case SKIP -> System.out.println("switch: bỏ qua");
        }
        try {
            TrangThai.valueOf("khong co");
        } catch (IllegalArgumentException e) {
            System.out.println("valueOf sai tên -> IllegalArgumentException");
        }

        vd("ch10#2", "record");
        var tc = new TestCase("dang nhap", TrangThai.PASS, 120);
        System.out.println(tc.ten());                  // getter tên = tên field
        System.out.println(tc.equals(new TestCase("dang nhap", TrangThai.PASS, 120)));   // tự sinh equals/hashCode
        System.out.println(tc);                         // tự sinh toString

        vd("ch10#3", "Lambda và interface hàm");
        Predicate<Integer> laChan = n -> n % 2 == 0;     // nhận 1 giá trị, trả boolean
        Function<String, Integer> doDai = s -> s.length();
        Comparator<String> theoDai = (a, b) -> a.length() - b.length();
        System.out.println("laChan.test(4) = " + laChan.test(4));
        System.out.println("doDai.apply(\"java\") = " + doDai.apply("java"));
        System.out.println("theoDai.compare(\"a\", \"abc\") = " + theoDai.compare("a", "abc"));
        List<Integer> list = new java.util.ArrayList<>(List.of(3, -1, 4, -5));
        list.removeIf(n -> n < 0);
        System.out.println("sau removeIf: " + list);
        List<String> tu = new java.util.ArrayList<>(List.of("ccc", "a", "bb"));
        tu.sort(Comparator.comparingInt(String::length));   // String::length = tham chiếu method
        System.out.println("sắp theo độ dài: " + tu);

        vd("ch10#4", "Stream");
        int tong = List.of(1, 2, 3, 4).stream()
                .filter(n -> n % 2 == 0)       // trung gian: giữ số chẵn
                .mapToInt(n -> n * n)          // trung gian: bình phương
                .sum();                        // kết thúc
        System.out.println("tong = " + tong);

        List<TestCase> cases = List.of(
                new TestCase("dang nhap", TrangThai.PASS, 120),
                new TestCase("dang xuat", TrangThai.FAIL, 300),
                new TestCase("tim kiem", TrangThai.FAIL, 80),
                new TestCase("thanh toan", TrangThai.SKIP, 0));
        List<String> ten = cases.stream().filter(c -> c.trangThai() == TrangThai.FAIL).map(TestCase::ten).toList();
        System.out.println("các case FAIL: " + ten);
        Map<TrangThai, Long> dem = cases.stream()
                .collect(Collectors.groupingBy(TestCase::trangThai, TreeMap::new, Collectors.counting()));
        System.out.println("đếm theo trạng thái: " + dem);

        vd("ch10#5", "Optional");
        Optional<TestCase> cham = cases.stream().max(Comparator.comparingInt(TestCase::thoiGianMs));
        System.out.println(cham.isPresent());
        System.out.println(cham.map(TestCase::ten).orElse("(không có)"));
        System.out.println(cham.orElseThrow());
        Optional<TestCase> rong = List.<TestCase>of().stream().max(Comparator.comparingInt(TestCase::thoiGianMs));
        System.out.println("danh sách rỗng -> " + rong.map(TestCase::ten).orElse("(không có)"));
        try {
            rong.orElseThrow();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("rong.orElseThrow() -> NoSuchElementException");
        }
    }
}
