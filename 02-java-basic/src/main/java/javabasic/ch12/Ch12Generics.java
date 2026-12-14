package javabasic.ch12;

import java.util.Iterator;
import java.util.List;

/**
 * CHƯƠNG 12 – Generics, so sánh/sắp xếp, class lồng nhau (anonymous class).
 * Chạy:  mvn test -Dtest=Ch12GenericsTest
 */
public class Ch12Generics {

    /**
     * Bài 1: Phần tử lớn nhất của danh sách BẤT KỲ kiểu nào miễn là so sánh được (Comparable).
     * Danh sách rỗng -> ném IllegalArgumentException.
     * Ví dụ: lonNhat(List.of(3, 9, 2)) -> 9;  lonNhat(List.of("b", "z", "a")) -> "z"
     * Gợi ý: a.compareTo(b) > 0 nghĩa là a lớn hơn b.
     */
    public static <T extends Comparable<T>> T lonNhat(List<T> ds) {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /**
     * Bài 2: Class generic có HAI tham số kiểu: một cặp (trái, phải).
     * - getTrai(), getPhai()
     * - dao() trả về Cap MỚI với trái/phải đổi chỗ: Cap<A,B> -> Cap<B,A>
     */
    public static class Cap<A, B> {
        // TODO: field

        public Cap(A trai, B phai) {
            throw new UnsupportedOperationException("TODO Bai 2");
        }

        public A getTrai() {
            throw new UnsupportedOperationException("TODO Bai 2");
        }

        public B getPhai() {
            throw new UnsupportedOperationException("TODO Bai 2");
        }

        public Cap<B, A> dao() {
            throw new UnsupportedOperationException("TODO Bai 2");
        }
    }

    /**
     * Bài 3: HocSinh so sánh được với nhau (implements Comparable<HocSinh>).
     * Thứ tự "nhỏ -> lớn" của compareTo: điểm CAO hơn đứng TRƯỚC; bằng điểm thì tên theo bảng chữ cái.
     * Nghĩa là Collections.sort(ds) sẽ xếp: điểm giảm dần, trùng điểm thì tên A-Z.
     */
    public static class HocSinh implements Comparable<HocSinh> {
        // TODO: field ten, diem

        public HocSinh(String ten, double diem) {
            throw new UnsupportedOperationException("TODO Bai 3");
        }

        public String getTen() {
            throw new UnsupportedOperationException("TODO Bai 3");
        }

        public double getDiem() {
            throw new UnsupportedOperationException("TODO Bai 3");
        }

        @Override
        public int compareTo(HocSinh khac) {
            throw new UnsupportedOperationException("TODO Bai 3");
        }
    }

    /**
     * Bài 4: Sắp xếp chuỗi theo ĐỘ DÀI tăng dần, cùng độ dài thì theo bảng chữ cái. Trả về danh sách MỚI.
     * Ví dụ: ["ccc", "b", "aa", "a"] -> ["a", "b", "aa", "ccc"]
     * Gợi ý: Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder())
     */
    public static List<String> sapXepTheoDoDai(List<String> ds) {
        throw new UnsupportedOperationException("TODO Bai 4");
    }

    /**
     * Bài 5: Trả về một Iterator sinh các số nguyên từ tu đến den (gồm cả hai đầu), viết bằng ANONYMOUS CLASS:
     *   return new Iterator<Integer>() { ... };
     * hasNext() cho biết còn số không; next() trả số kế tiếp (hết số thì ném java.util.NoSuchElementException).
     */
    public static Iterator<Integer> dem(int tu, int den) {
        throw new UnsupportedOperationException("TODO Bai 5");
    }

    /**
     * Bài 6: Tổng của danh sách số bất kỳ (Integer, Double, Long...). Dấu ? extends Number = "kiểu con của Number".
     * Ví dụ: tong(List.of(1, 2)) -> 3.0;  tong(List.of(1.5, 2.5)) -> 4.0
     * Gợi ý: n.doubleValue()
     */
    public static double tong(List<? extends Number> ds) {
        throw new UnsupportedOperationException("TODO Bai 6");
    }
}
