package coachm1.l08;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * LESSON 8 – Collections: List, LinkedHashMap, thứ tự chèn, vị trí 1-based, map lồng.
 * Chạy:  mvn test -Dtest=L08CollectionsTest
 */
public class L08Collections {

    /**
     * Bài 1: Vị trí 1-based của target trong headers; không có thì -1.
     * Ví dụ: ["ID","Name","Dept"], "Name" -> 2; "X" -> -1
     *
     * indexOf: phần tử đầu = 0, KHÔNG có = -1. Hiển thị cho người thì +1.
     * Bẫy: quên kiểm tra -1 thì "không tìm thấy" + 1 = 0 – nhìn như một vị trí hợp lệ. Phải check < 0 trước.
     */
    public static int findOneBasedRank(List<String> headers, String target) {
        int idx = headers.indexOf(target);
        if (idx < 0) {
            return -1;
        }
        return idx + 1;
    }

    /**
     * Bài 2: Chuyển map thành danh sách "key=value" THEO ĐÚNG THỨ TỰ duyệt của map. value null -> "null".
     * Truyền LinkedHashMap thì ra đúng thứ tự put. HashMap thì KHÔNG đảm bảo thứ tự (TreeMap thì sắp theo key).
     */
    public static List<String> formatMapEntries(Map<String, Object> fields) {
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Object> e : fields.entrySet()) {
            result.add(e.getKey() + "=" + String.valueOf(e.getValue()));
        }
        return result;
    }

    /**
     * Bài 3 (map lồng): grid là "bảng" lưu theo cột: tên cột -> danh sách giá trị các dòng.
     * Lấy giá trị ô ở cột column, dòng row (0-based).
     * Ví dụ: Department = [Finance, Engineering, QA]; cell(grid, "Department", 2) -> "QA"
     * row quá lớn -> IndexOutOfBoundsException (cứ để ném ra, đừng nuốt).
     */
    public static String cell(Map<String, List<String>> grid, String column, int row) {
        return grid.get(column).get(row);
    }
}
