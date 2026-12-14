package javabasic.ch08;

import java.util.List;
import java.util.Map;

/**
 * CHƯƠNG 8 – Collections: List, Set, Map.
 * Chạy:  mvn test -Dtest=Ch08CollectionsTest
 */
public class Ch08Collections {

    /**
     * Bài 1: Loại phần tử trùng nhưng GIỮ NGUYÊN thứ tự xuất hiện đầu tiên.
     * Ví dụ: [3, 1, 3, 2, 1] -> [3, 1, 2].   Gợi ý: LinkedHashSet.
     */
    public static List<Integer> boTrung(List<Integer> ds) {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /**
     * Bài 2: Đếm số lần xuất hiện mỗi từ trong câu (tách bằng khoảng trắng, không phân biệt hoa/thường, key viết thường).
     * Ví dụ: "To be or not to be" -> {to=2, be=2, or=1, not=1}.   Gợi ý: Map.getOrDefault / merge.
     */
    public static Map<String, Integer> demTu(String cau) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /**
     * Bài 3: Nhóm các chuỗi theo độ dài. Trong mỗi nhóm giữ nguyên thứ tự gốc.
     * Ví dụ: ["a", "bb", "c", "dd", "eee"] -> {1=[a, c], 2=[bb, dd], 3=[eee]}.
     */
    public static Map<Integer, List<String>> nhomTheoDoDai(List<String> ds) {
        throw new UnsupportedOperationException("TODO Bai 3");
    }

    /**
     * Bài 4: Từ xuất hiện nhiều nhất trong câu (viết thường). Nếu nhiều từ bằng nhau, lấy từ xuất hiện TRƯỚC.
     * Câu rỗng/chỉ khoảng trắng -> trả null.
     * Ví dụ: "b a b a c" -> "b"
     */
    public static String tuXuatHienNhieuNhat(String cau) {
        throw new UnsupportedOperationException("TODO Bai 4");
    }

    /**
     * Bài 5: Giao của hai danh sách: các số có ở CẢ HAI, không trùng, sắp xếp tăng dần.
     * Ví dụ: [4, 1, 2, 2, 9] & [2, 4, 4, 7] -> [2, 4].   Gợi ý: Set + retainAll + TreeSet.
     */
    public static List<Integer> giaoNhau(List<Integer> a, List<Integer> b) {
        throw new UnsupportedOperationException("TODO Bai 5");
    }
}
