package javabasic.vidu;

import static javabasic.chay.Chay.vd;

import java.util.Arrays;

/** Ví dụ chương 4 – mảng và String. */
public class ViDu04 {

    public static void main(String[] args) {
        vd("ch04#1", "Mảng cơ bản");
        int[] a = {3, 9, 2};         // khai báo kèm giá trị
        int[] b = new int[5];        // 5 phần tử, mặc định 0
        a[0] = 10;                   // gán
        int n = a.length;            // độ dài (không có dấu ngoặc)
        System.out.println("b = " + Arrays.toString(b));
        System.out.println("a.length = " + n);
        try {
            System.out.println(a[3]);    // chỉ số hợp lệ: 0 .. length-1
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("a[3] -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        for (int i = 0; i < a.length; i++) {          // cần chỉ số
            System.out.println("a[" + i + "] = " + a[i]);
        }
        for (int x : a) {                              // chỉ cần giá trị
            System.out.print(x + " ");
        }
        System.out.println();
        System.out.println(Arrays.toString(a));        // in mảng
        Arrays.sort(a);                                // sắp xếp tại chỗ
        System.out.println("sau sort: " + Arrays.toString(a));

        vd("ch04#2", "Mảng là tham chiếu");
        int[] p = {1, 2, 3};
        int[] q = p;          // q và p là một
        q[0] = 99;
        System.out.println(p[0]);   // 99 !
        int[] c = p.clone();  // bản sao thật
        c[0] = 5;
        System.out.println("p[0] = " + p[0] + ", c[0] = " + c[0]);

        vd("ch04#3", "Các hàm String hay dùng");
        String s = "  Hello Java  ";
        s.trim();                    // s vẫn như cũ!
        System.out.println("[" + s + "]");
        s = s.trim().toUpperCase();  // phải gán lại
        System.out.println("[" + s + "]");
        System.out.println("Hello".length());
        System.out.println("Hello".charAt(1));
        System.out.println("Hello".substring(1, 3));
        System.out.println(Arrays.toString("a,b,c".split(",")));
        System.out.println("Hello".indexOf("l"));
        System.out.println("Hello".contains("ell"));
        System.out.println("Hello".replace("l", "L"));
        System.out.println(String.join("-", "a", "b"));

        vd("ch04#4", "StringBuilder");
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 3; i++) sb.append(i).append(',');
        sb.setLength(sb.length() - 1);        // bỏ dấu phẩy cuối
        String kq = sb.toString();
        System.out.println(kq);
        System.out.println(new StringBuilder("abc").reverse().toString());
    }
}
