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

    /**
     * Bài 7 (bổ sung từ Automation Coach M1): lấy HỌ CUỐI (từ cuối cùng) của họ tên, tên có thể thừa khoảng trắng.
     * Ví dụ: " Minh   Van   Nguyen " -> "Nguyen"
     *
     * Gợi ý: trim() bỏ khoảng trắng 2 đầu, rồi split("\\s+") (\\s+ = một hoặc nhiều khoảng trắng).
     * Bẫy: split(" ") (1 dấu cách) với nhiều dấu cách sẽ sinh phần tử rỗng "" làm lệch chỉ số.
     */
    public static String hoCuoi(String hoTen) {
        throw new UnsupportedOperationException("TODO Bai 7");
    }

    /**
     * Bài 8: mã hóa đơn dạng "INV-<PHONGBAN>-<số 4 chữ số>": maHoaDon("qa", 42) -> "INV-QA-0042".
     * Gợi ý: String.format("INV-%s-%04d", ...) — %s = chuỗi, %04d = số nguyên rộng 4, đệm số 0 bên trái.
     */
    public static String maHoaDon(String phongBan, int soThuTu) {
        throw new UnsupportedOperationException("TODO Bai 8");
    }

    /**
     * Bài 9 (String bất biến): chuẩn hóa tên: bỏ khoảng trắng hai đầu và viết HOA toàn bộ.
     * chuanHoaTen("  qa lead  ") -> "QA LEAD".
     *
     * Bẫy: name.trim(); name.toUpperCase();  (không gán lại) KHÔNG làm đổi name, vì String bất biến —
     * các method này trả về String MỚI. Phải dùng kết quả trả về.
     */
    public static String chuanHoaTen(String ten) {
        throw new UnsupportedOperationException("TODO Bai 9");
    }
}
