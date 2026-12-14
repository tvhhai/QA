package javabasic.ch08;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/** ĐÁP ÁN chương 8 – thử tự làm trước khi xem! */
public class Ch08Collections {

    public static List<Integer> boTrung(List<Integer> ds) {
        return new ArrayList<>(new LinkedHashSet<>(ds)); // Set loại trùng, LinkedHashSet giữ thứ tự
    }

    public static Map<String, Integer> demTu(String cau) {
        Map<String, Integer> dem = new LinkedHashMap<>();
        for (String tu : cau.toLowerCase().trim().split("\\s+")) {
            if (tu.isEmpty()) continue;
            dem.merge(tu, 1, Integer::sum); // chưa có -> 1, có rồi -> cộng 1
        }
        return dem;
    }

    public static Map<Integer, List<String>> nhomTheoDoDai(List<String> ds) {
        Map<Integer, List<String>> nhom = new LinkedHashMap<>();
        for (String s : ds) {
            nhom.computeIfAbsent(s.length(), k -> new ArrayList<>()).add(s);
        }
        return nhom;
    }

    public static String tuXuatHienNhieuNhat(String cau) {
        Map<String, Integer> dem = demTu(cau); // LinkedHashMap: giữ thứ tự xuất hiện
        String tot = null;
        int max = 0;
        for (Map.Entry<String, Integer> e : dem.entrySet()) {
            if (e.getValue() > max) { // dấu > (không phải >=) nên hòa thì giữ từ đứng trước
                max = e.getValue();
                tot = e.getKey();
            }
        }
        return tot;
    }

    public static List<Integer> giaoNhau(List<Integer> a, List<Integer> b) {
        Set<Integer> giao = new HashSet<>(a);
        giao.retainAll(new HashSet<>(b));
        return new ArrayList<>(new TreeSet<>(giao)); // TreeSet tự sắp xếp tăng dần
    }

    /**
     * Bài 6 (bổ sung từ Automation Coach M1): vị trí 1-based của target trong headers; không có thì -1.
     * Ví dụ: ["ID","Name","Dept"], "Name" -> 2; "X" -> -1
     *
     * indexOf: phần tử đầu = 0, KHÔNG có = -1. Hiển thị cho người thì +1.
     * Bẫy: quên kiểm tra -1 thì "không tìm thấy" + 1 = 0 – nhìn như một vị trí hợp lệ. Phải check < 0 trước.
     */
    public static int viTriTuMot(List<String> headers, String target) {
        int idx = headers.indexOf(target);
        if (idx < 0) {
            return -1;
        }
        return idx + 1;
    }

    /**
     * Bài 7: chuyển map thành danh sách "key=value" THEO ĐÚNG THỨ TỰ duyệt của map; value null -> "null".
     * Truyền LinkedHashMap thì ra đúng thứ tự put. HashMap thì KHÔNG đảm bảo thứ tự (TreeMap thì sắp theo key).
     */
    public static List<String> inMap(Map<String, Object> fields) {
        List<String> result = new java.util.ArrayList<>();
        for (Map.Entry<String, Object> e : fields.entrySet()) {
            result.add(e.getKey() + "=" + String.valueOf(e.getValue()));
        }
        return result;
    }

    /**
     * Bài 8 (map lồng): bảng lưu theo cột: tên cột -> danh sách giá trị các dòng. Lấy giá trị ô ở cột column, dòng row (0-based).
     * Ví dụ: Department = [Finance, Engineering, QA]; layO(grid, "Department", 2) -> "QA".
     * row quá lớn thì IndexOutOfBoundsException (cứ để ném ra, đừng nuốt).
     */
    public static String layO(Map<String, List<String>> grid, String column, int row) {
        return grid.get(column).get(row);
    }
}
