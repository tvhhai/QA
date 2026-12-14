package javabasic.vidu;

import static javabasic.chay.Chay.vd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Bài thi M1 trên Automation Coach (đạt 84%): 8 câu viết hàm. Đây là bản ĐÚNG của các câu hay bị trừ điểm.
 * Chạy: .\tools\chay.ps1 vidumthi   (hoặc bấm Run ở main)
 */
public class ViDuM1Thi {

    // Q1 (8/10 vì gõ sai: Interger, reuturn, HashSet() thiếu <>)
    static boolean containsDuplicate(int[] nums) {
        if (nums == null || nums.length == 0) {
            return false;
        }
        Set<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (!seen.add(n)) {      // add() trả false nếu đã có => trùng
                return true;
            }
        }
        return false;
    }

    // Q2 (3/10 vì thiếu dấu } đóng khối if => vòng for và return nằm trong if)
    static Map<Character, Integer> countCharacters(String input) {
        Map<Character, Integer> result = new LinkedHashMap<>();
        if (input == null || input.isEmpty()) {
            return result;
        }                                        // <-- dấu } này bị thiếu trong bài thi
        for (char c : input.toCharArray()) {      // toCharArray (không phải toChartArray)
            result.put(c, result.getOrDefault(c, 0) + 1);   // nhớ dấu ;
        }
        return result;
    }

    // Q4 (8/10 vì thiếu ; sau throw và sau return)
    static int[] findMinAndMax(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("values must not be null or empty");
        }
        int min = values[0];
        int max = values[0];
        for (int v : values) {
            min = Math.min(min, v);
            max = Math.max(max, v);
        }
        return new int[] {min, max};
    }

    // Q5 (8/10 vì gõ StringBuider thay vì StringBuilder)
    static String removeVowels(String input) {
        if (input == null) {
            return "";
        }
        String vowels = "aeiouAEIOU";
        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (vowels.indexOf(c) == -1) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        vd("m1thi#1", "Q1 containsDuplicate");
        System.out.println(containsDuplicate(new int[] {1, 2, 3, 4, 3}));
        System.out.println(containsDuplicate(new int[] {1, 2, 3, 4, 5}));
        System.out.println(containsDuplicate(null));

        vd("m1thi#2", "Q2 countCharacters");
        System.out.println(countCharacters("banana"));
        System.out.println(countCharacters(""));
        System.out.println(countCharacters(null));

        vd("m1thi#3", "Q4 findMinAndMax");
        System.out.println(Arrays.toString(findMinAndMax(new int[] {14, -3, 29, 0, 8})));
        try {
            findMinAndMax(new int[0]);
        } catch (IllegalArgumentException e) {
            System.out.println("mảng rỗng -> " + e.getMessage());
        }

        vd("m1thi#4", "Q5 removeVowels");
        System.out.println(removeVowels("automation"));
        System.out.println(removeVowels("Hello"));
        System.out.println("null -> [" + removeVowels(null) + "]");

        List<String> ghiChu = new ArrayList<>();
        ghiChu.add("Cách đếm ngắn hơn: result.merge(c, 1, Integer::sum)");
        System.out.println(ghiChu.get(0));
    }
}
