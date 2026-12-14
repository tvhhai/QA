package javabasic.vidu;

import static javabasic.chay.Chay.vd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/** Ví dụ chương 8 – List, Set, Map, sắp xếp. */
public class ViDu08 {

    public static void main(String[] args) {
        vd("ch08#1", "List");
        List<String> ds = new ArrayList<>();   // <String> = generics
        ds.add("a"); ds.add("b"); ds.add("a");
        System.out.println("ds = " + ds);
        System.out.println(ds.get(0));            // chỉ số từ 0
        System.out.println(ds.size());
        System.out.println(ds.contains("b"));
        ds.remove("a");                           // xóa phần tử "a" đầu tiên
        System.out.println("sau remove(\"a\"): " + ds);
        for (String s : ds) System.out.println("duyệt: " + s);

        List<Integer> cd = List.of(1, 2, 3);      // BẤT BIẾN
        try {
            cd.add(4);
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of(...).add -> UnsupportedOperationException");
        }

        vd("ch08#2", "Set: không trùng");
        Set<Integer> s = new HashSet<>(List.of(3, 1, 3, 2));
        System.out.println(s.size());              // số 3 trùng bị loại
        System.out.println(s.contains(2));
        System.out.println(new LinkedHashSet<>(List.of(3, 1, 3, 2)));   // giữ thứ tự thêm
        System.out.println(new TreeSet<>(List.of(3, 1, 2)));            // tự sắp xếp

        vd("ch08#3", "Map");
        Map<String, Integer> tuan = new HashMap<>();
        tuan.put("thu hai", 1);
        System.out.println(tuan.get("thu hai"));
        System.out.println(tuan.get("khong co"));              // null
        System.out.println(tuan.getOrDefault("khong co", 0));
        System.out.println(tuan.containsKey("thu hai"));

        // Đếm số lần xuất hiện – mẫu cực hay dùng (TreeMap để thứ tự in ổn định)
        Map<String, Integer> dem = new TreeMap<>();
        for (String tu : "a b a".split(" ")) {
            dem.merge(tu, 1, Integer::sum);          // chưa có -> 1, có rồi -> cộng 1
        }
        System.out.println(dem);
        for (Map.Entry<String, Integer> e : dem.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }

        vd("ch08#4", "computeIfAbsent: nhóm theo độ dài");
        Map<Integer, List<String>> nhom = new TreeMap<>();
        for (String tu : List.of("an", "ba", "kiwi", "cam")) {
            nhom.computeIfAbsent(tu.length(), k -> new ArrayList<>()).add(tu);   // chưa có khóa thì tạo List rỗng
        }
        System.out.println(nhom);

        vd("ch08#5", "Sắp xếp");
        List<String> l = new ArrayList<>(List.of("kiwi", "an", "banana"));
        Collections.sort(l);                                         // theo bảng chữ cái
        System.out.println(l);
        l.sort(Comparator.comparingInt(String::length));             // theo độ dài
        System.out.println(l);
        l.sort(Comparator.comparingInt(String::length).reversed());  // giảm dần
        System.out.println(l);
    }
}
