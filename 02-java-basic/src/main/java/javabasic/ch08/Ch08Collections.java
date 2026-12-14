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

    /**
     * Bài 6 (bổ sung từ Automation Coach M1): vị trí 1-based của target trong headers; không có thì -1.
     * Ví dụ: ["ID","Name","Dept"], "Name" -> 2; "X" -> -1
     *
     * indexOf: phần tử đầu = 0, KHÔNG có = -1. Hiển thị cho người thì +1.
     * Bẫy: quên kiểm tra -1 thì "không tìm thấy" + 1 = 0 – nhìn như một vị trí hợp lệ. Phải check < 0 trước.
     */
    public static int viTriTuMot(List<String> headers, String target) {
        throw new UnsupportedOperationException("TODO Bai 6");
    }

    /**
     * Bài 7: chuyển map thành danh sách "key=value" THEO ĐÚNG THỨ TỰ duyệt của map; value null -> "null".
     * Truyền LinkedHashMap thì ra đúng thứ tự put. HashMap thì KHÔNG đảm bảo thứ tự (TreeMap thì sắp theo key).
     */
    public static List<String> inMap(Map<String, Object> fields) {
        throw new UnsupportedOperationException("TODO Bai 7");
    }

    /**
     * Bài 8 (map lồng): bảng lưu theo cột: tên cột -> danh sách giá trị các dòng. Lấy giá trị ô ở cột column, dòng row (0-based).
     * Ví dụ: Department = [Finance, Engineering, QA]; layO(grid, "Department", 2) -> "QA".
     * row quá lớn thì IndexOutOfBoundsException (cứ để ném ra, đừng nuốt).
     */
    public static String layO(Map<String, List<String>> grid, String column, int row) {
        throw new UnsupportedOperationException("TODO Bai 8");
    }
}
