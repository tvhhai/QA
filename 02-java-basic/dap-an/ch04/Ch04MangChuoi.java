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

    /**
     * Bài 7 (bổ sung từ Automation Coach M1): lấy HỌ CUỐI (từ cuối cùng) của họ tên, tên có thể thừa khoảng trắng.
     * Ví dụ: " Minh   Van   Nguyen " -> "Nguyen"
     *
     * Gợi ý: trim() bỏ khoảng trắng 2 đầu, rồi split("\\s+") (\\s+ = một hoặc nhiều khoảng trắng).
     * Bẫy: split(" ") (1 dấu cách) với nhiều dấu cách sẽ sinh phần tử rỗng "" làm lệch chỉ số.
     */
    public static String hoCuoi(String hoTen) {
        String[] parts = hoTen.trim().split("\\s+");
        return parts[parts.length - 1];
    }

    /**
     * Bài 8: mã hóa đơn dạng "INV-<PHONGBAN>-<số 4 chữ số>": maHoaDon("qa", 42) -> "INV-QA-0042".
     * Gợi ý: String.format("INV-%s-%04d", ...) — %s = chuỗi, %04d = số nguyên rộng 4, đệm số 0 bên trái.
     */
    public static String maHoaDon(String phongBan, int soThuTu) {
        return String.format("INV-%s-%04d", phongBan.toUpperCase(), soThuTu);
    }

    /**
     * Bài 9 (String bất biến): chuẩn hóa tên: bỏ khoảng trắng hai đầu và viết HOA toàn bộ.
     * chuanHoaTen("  qa lead  ") -> "QA LEAD".
     *
     * Bẫy: name.trim(); name.toUpperCase();  (không gán lại) KHÔNG làm đổi name, vì String bất biến —
     * các method này trả về String MỚI. Phải dùng kết quả trả về.
     */
    public static String chuanHoaTen(String ten) {
        return ten.trim().toUpperCase();
    }
}
