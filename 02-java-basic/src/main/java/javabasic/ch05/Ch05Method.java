package javabasic.ch05;

/**
 * CHƯƠNG 5 – Method: tham số, overloading, varargs, đệ quy, truyền tham trị.
 * Chạy:  mvn test -Dtest=Ch05MethodTest
 */
public class Ch05Method {

    /**
     * Bài 1: Tổng một số lượng tham số tùy ý (varargs). Không có tham số -> 0.
     * Ví dụ: tong() -> 0; tong(1, 2, 3) -> 6
     */
    public static int tong(int... so) {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /** Bài 2a (overloading): lớn nhất trong 3 số nguyên. */
    public static int lonNhat(int a, int b, int c) {
        throw new UnsupportedOperationException("TODO Bai 2a");
    }

    /** Bài 2b (overloading): lớn nhất trong 2 số thực. Cùng tên method, khác kiểu tham số! */
    public static double lonNhat(double a, double b) {
        throw new UnsupportedOperationException("TODO Bai 2b");
    }

    /**
     * Bài 3: Ước chung lớn nhất bằng ĐỆ QUY (thuật toán Euclid):
     * ucln(a, 0) = a;   ucln(a, b) = ucln(b, a % b)
     * Ví dụ: ucln(12, 18) -> 6
     */
    public static int ucln(int a, int b) {
        throw new UnsupportedOperationException("TODO Bai 3");
    }

    /**
     * Bài 4: coSo^soMu bằng ĐỆ QUY, soMu >= 0 (soMu < 0 -> IllegalArgumentException).
     * luyThua(x, 0) = 1;  luyThua(x, n) = x * luyThua(x, n-1)
     * Ví dụ: luyThua(2, 10) -> 1024
     */
    public static long luyThua(int coSo, int soMu) {
        throw new UnsupportedOperationException("TODO Bai 4");
    }

    /**
     * Bài 5: Hoán đổi a[i] và a[j] NGAY TRONG mảng (không tạo mảng mới).
     * Mảng là tham chiếu nên sửa trong method thì bên ngoài thấy được.
     * Ví dụ: {1,2,3} hoanVi(a, 0, 2) -> a thành {3,2,1}
     */
    public static void hoanVi(int[] a, int i, int j) {
        throw new UnsupportedOperationException("TODO Bai 5");
    }
}
