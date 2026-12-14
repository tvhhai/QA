package javabasic.ch04;

import java.util.Arrays;

/** ĐÁP ÁN chương 4 – thử tự làm trước khi xem! */
public class Ch04MangChuoi {

    public static int timMax(int[] a) {
        if (a == null || a.length == 0) throw new IllegalArgumentException("Mang rong");
        int max = a[0];
        for (int x : a) {
            if (x > max) max = x;
        }
        return max;
    }

    public static int[] daoMang(int[] a) {
        int[] kq = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            kq[i] = a[a.length - 1 - i];
        }
        return kq;
    }

    public static boolean laPalindrome(String s) {
        String sach = s.replace(" ", "").toLowerCase();
        return new StringBuilder(sach).reverse().toString().equals(sach);
    }

    public static int demNguyenAm(String s) {
        int dem = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) dem++;
        }
        return dem;
    }

    public static String vietHoaChuDau(String s) {
        String[] tu = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String t : tu) {
            if (t.isEmpty()) continue;
            if (sb.length() > 0) sb.append(' ');
            sb.append(Character.toUpperCase(t.charAt(0))).append(t.substring(1).toLowerCase());
        }
        return sb.toString();
    }

    public static boolean laAnagram(String a, String b) {
        char[] ca = a.toLowerCase().toCharArray();
        char[] cb = b.toLowerCase().toCharArray();
        Arrays.sort(ca);
        Arrays.sort(cb);
        return Arrays.equals(ca, cb);
    }
}
