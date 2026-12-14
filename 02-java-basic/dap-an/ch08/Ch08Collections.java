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
}
