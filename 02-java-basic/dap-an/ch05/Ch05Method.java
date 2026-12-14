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
}
