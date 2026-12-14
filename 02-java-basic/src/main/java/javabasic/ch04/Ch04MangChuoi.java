package javabasic.ch04;

/**
 * CHƯƠNG 4 – Mảng và String.
 * Chạy:  mvn test -Dtest=Ch04MangChuoiTest
 */
public class Ch04MangChuoi {

    /**
     * Bài 1: Tìm phần tử lớn nhất trong mảng. Mảng rỗng -> ném IllegalArgumentException.
     * Ví dụ: timMax({3, 9, 2}) -> 9
     */
    public static int timMax(int[] a) {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /**
     * Bài 2: Trả về MẢNG MỚI là bản đảo ngược; KHÔNG sửa mảng đầu vào.
     * Ví dụ: daoMang({1, 2, 3}) -> {3, 2, 1}
     */
    public static int[] daoMang(int[] a) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /**
     * Bài 3: Chuỗi đối xứng (palindrome) – bỏ qua khoảng trắng và hoa/thường.
     * Ví dụ: "Madam" -> true; "A man a plan" -> false; "race car" -> true
     */
    public static boolean laPalindrome(String s) {
        throw new UnsupportedOperationException("TODO Bai 3");
    }

    /**
     * Bài 4: Đếm nguyên âm (a, e, i, o, u – không phân biệt hoa/thường).
     * Ví dụ: demNguyenAm("Hello World") -> 3
     */
    public static int demNguyenAm(String s) {
        throw new UnsupportedOperationException("TODO Bai 4");
    }

    /**
     * Bài 5: Viết hoa chữ cái đầu mỗi từ, các từ còn lại viết thường, bỏ khoảng trắng thừa 2 đầu và giữa các từ.
     * Ví dụ: "  nguyen   VAN a " -> "Nguyen Van A"
     */
    public static String vietHoaChuDau(String s) {
        throw new UnsupportedOperationException("TODO Bai 5");
    }

    /**
     * Bài 6: Hai chuỗi là anagram nếu cùng các ký tự (cùng số lần), chỉ khác thứ tự. Bỏ qua hoa/thường.
     * Ví dụ: ("Listen", "Silent") -> true; ("abc", "abd") -> false
     * Gợi ý: toCharArray() rồi java.util.Arrays.sort(...)
     */
    public static boolean laAnagram(String a, String b) {
        throw new UnsupportedOperationException("TODO Bai 6");
    }
}
