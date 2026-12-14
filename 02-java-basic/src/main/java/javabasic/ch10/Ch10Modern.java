package javabasic.ch10;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * CHƯƠNG 10 – Java hiện đại: enum, record, lambda, Stream, Optional.
 * Chạy:  mvn test -Dtest=Ch10ModernTest
 */
public class Ch10Modern {

    /** Enum cho sẵn: tập giá trị cố định. */
    public enum TrangThai {
        PASS, FAIL, SKIP;

        /** Bài 1a: true khi là FAIL. */
        public boolean laThatBai() {
            throw new UnsupportedOperationException("TODO Bai 1a");
        }
    }

    /**
     * Bài 1b: chuyển chuỗi thành TrangThai, không phân biệt hoa/thường ("pass" -> PASS).
     * Chuỗi null hoặc không khớp tên nào -> SKIP.
     */
    public static TrangThai tuChuoi(String s) {
        throw new UnsupportedOperationException("TODO Bai 1b");
    }

    /** record = class bất biến gọn nhẹ: tự có constructor, getter (ten(), trangThai()...), equals, toString. */
    public record TestCase(String ten, TrangThai trangThai, int thoiGianMs) {}

    /**
     * Bài 2: Tên các test case FAIL, giữ thứ tự gốc. Dùng Stream: filter + map + toList.
     */
    public static List<String> tenCacCaseFail(List<TestCase> ds) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /**
     * Bài 3: Tổng bình phương của các số CHẴN. Ví dụ: [1, 2, 3, 4] -> 2*2 + 4*4 = 20.
     * Dùng Stream: filter, mapToInt, sum.
     */
    public static int tongBinhPhuongSoChan(List<Integer> ds) {
        throw new UnsupportedOperationException("TODO Bai 3");
    }

    /**
     * Bài 4: Đếm số test case theo từng trạng thái. Chỉ có mặt những trạng thái xuất hiện.
     * Gợi ý: Collectors.groupingBy(TestCase::trangThai, Collectors.counting())
     */
    public static Map<TrangThai, Long> demTheoTrangThai(List<TestCase> ds) {
        throw new UnsupportedOperationException("TODO Bai 4");
    }

    /**
     * Bài 5: Test case chạy chậm nhất (thoiGianMs lớn nhất). Danh sách rỗng -> Optional.empty().
     * Gợi ý: stream().max(Comparator.comparingInt(TestCase::thoiGianMs))
     */
    public static Optional<TestCase> caseChamNhat(List<TestCase> ds) {
        throw new UnsupportedOperationException("TODO Bai 5");
    }

    /**
     * Bài 6: Lọc danh sách theo điều kiện được TRUYỀN VÀO (một lambda / Predicate). Giữ thứ tự gốc.
     * Ví dụ: loc(List.of(1,2,3,4), n -> n % 2 == 0) -> [2, 4]
     */
    public static <T> List<T> loc(List<T> ds, Predicate<T> dieuKien) {
        throw new UnsupportedOperationException("TODO Bai 6");
    }
}
