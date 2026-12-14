package javabasic.ch05;

/** ĐÁP ÁN chương 5 – thử tự làm trước khi xem! */
public class Ch05Method {

    public static int tong(int... so) {
        int t = 0;
        for (int x : so) t += x; // 'so' thực chất là một mảng int[]
        return t;
    }

    public static int lonNhat(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static double lonNhat(double a, double b) {
        return a > b ? a : b;
    }

    public static int ucln(int a, int b) {
        if (b == 0) return a; // điều kiện dừng
        return ucln(b, a % b);
    }

    public static long luyThua(int coSo, int soMu) {
        if (soMu < 0) throw new IllegalArgumentException("soMu phai >= 0");
        if (soMu == 0) return 1;
        return coSo * luyThua(coSo, soMu - 1);
    }

    public static void hoanVi(int[] a, int i, int j) {
        int tam = a[i];
        a[i] = a[j];
        a[j] = tam;
    }

    /**
     * Bài 6 (bổ sung từ Automation Coach M1 – overloading): hai method CÙNG TÊN formatGia, KHÁC danh sách tham số.
     *   formatGia(12.5)         -> "12.50 USD"   (mặc định USD, 2 chữ số thập phân)
     *   formatGia(12.5, "VND")  -> "12.50 VND"
     *
     * Overloading = cùng tên, khác số lượng / kiểu / thứ tự tham số. Kiểu trả về và tên biến KHÔNG thuộc "chữ ký" method:
     * hai method chỉ khác kiểu trả về là lỗi "already defined".
     * Phần 1 (một tham số) — gợi ý: gọi lại bản hai tham số.
     */
    public static String formatGia(double soTien) {
        return formatGia(soTien, "USD");
    }

    /** Bài 6 (phần 2): bản hai tham số. Gợi ý: String.format("%.2f %s", soTien, donVi). */
    public static String formatGia(double soTien, String donVi) {
        return String.format("%.2f %s", soTien, donVi);
    }

    /**
     * Bài 7 (overload nào được chọn?): đọc 3 method dưới rồi trả về tên overload được gọi khi truyền một biến kiểu byte:
     *   moTa(int) -> "int", moTa(long) -> "long", moTa(Integer) -> "Integer"
     * Hãy HOÀN THIỆN method layMoTaCuaByte: khai báo byte b = 1; gọi moTa(b) và trả kết quả.
     * Thứ tự Java chọn: khớp đúng kiểu -> mở rộng kiểu nguyên thủy (widening: byte -> short -> int -> long) -> đóng gói (boxing).
     * Vì widening đi trước boxing nên kết quả là "int" (byte lên int là bước gần nhất), không phải "Integer".
     */
    static String moTa(int v) {
        return "int";
    }

    static String moTa(long v) {
        return "long";
    }

    static String moTa(Integer v) {
        return "Integer";
    }

    public static String layMoTaCuaByte() {
        byte b = 1;
        return moTa(b);
    }
}
