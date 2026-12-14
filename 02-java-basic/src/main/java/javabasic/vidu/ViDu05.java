package javabasic.vidu;

import static javabasic.chay.Chay.vd;

import java.util.Arrays;

/** Ví dụ chương 5 – method, overloading, varargs, truyền tham trị, đệ quy. */
public class ViDu05 {

    public static int cong(int a, int b) {   // phạm vi  static  kiểu_trả_về  tên(tham số)
        return a + b;
    }

    static int lonNhat(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    static double lonNhat(double a, double b) {
        return Math.max(a, b);
    }

    static int tong(int... so) {
        int t = 0;
        for (int x : so) t += x;
        return t;
    }

    static void tangSai(int x)      { x = x + 1; }          // chỉ sửa bản sao -> vô tác dụng
    static void tangDung(int[] a)   { a[0] = a[0] + 1; }    // sửa nội dung mảng gốc -> có tác dụng
    static void doiMang(int[] a)    { a = new int[]{9, 9}; } // gán lại bản sao địa chỉ -> vô tác dụng

    static int ucln(int a, int b) {
        if (b == 0) return a;        // điều kiện dừng
        return ucln(b, a % b);       // bài toán nhỏ hơn (Euclid)
    }

    public static void main(String[] args) {
        vd("ch05#1", "Viết và gọi method");
        int kq = cong(3, 4);
        System.out.println("kq = " + kq);

        vd("ch05#2", "Overloading");
        System.out.println(lonNhat(1, 5, 3));     // gọi bản int
        System.out.println(lonNhat(1.5, 2.5));    // gọi bản double

        vd("ch05#3", "Varargs");
        System.out.println(tong());
        System.out.println(tong(1, 2, 3));

        vd("ch05#4", "Truyền tham trị");
        int x = 5;
        tangSai(x);
        System.out.println("sau tangSai:  x = " + x);
        int[] m = {1, 2};
        tangDung(m);
        System.out.println("sau tangDung: m = " + Arrays.toString(m));
        doiMang(m);
        System.out.println("sau doiMang:  m = " + Arrays.toString(m));

        vd("ch05#5", "Đệ quy");
        System.out.println("ucln(12, 18) = " + ucln(12, 18));
    }
}
