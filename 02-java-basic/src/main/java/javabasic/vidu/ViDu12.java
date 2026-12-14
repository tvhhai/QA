package javabasic.vidu;

import static javabasic.chay.Chay.vd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/** Ví dụ chương 12 – generics, Comparable/Comparator, nested class. */
public class ViDu12 {

    public static class Hop<T> {                     // T = "một kiểu nào đó", điền khi dùng
        private final T giaTri;
        public Hop(T giaTri) { this.giaTri = giaTri; }
        public T get() { return giaTri; }
    }

    static <T> T dauTien(List<T> ds) { return ds.get(0); }

    // T phải "so sánh được với chính nó" -> mới gọi được compareTo
    static <T extends Comparable<T>> T lonNhat(List<T> ds) {
        T max = ds.get(0);
        for (T x : ds) if (x.compareTo(max) > 0) max = x;
        return max;
    }

    // ? extends Number: nhận List<Integer>, List<Double>... (chỉ ĐỌC)
    static double tong(List<? extends Number> ds) {
        double t = 0;
        for (Number n : ds) t += n.doubleValue();
        return t;
    }

    static class HocSinh implements Comparable<HocSinh> {
        String ten; double diem;
        HocSinh(String ten, double diem) { this.ten = ten; this.diem = diem; }
        String getTen() { return ten; }
        double getDiem() { return diem; }
        @Override public int compareTo(HocSinh k) {
            return Double.compare(k.diem, this.diem);   // đảo vế -> điểm cao đứng trước
        }
        @Override public String toString() { return ten + "(" + diem + ")"; }
    }

    public static class Ngoai {
        private int x = 1;
        static class LongTinh { }              // static nested: độc lập
        class Trong { int doc() { return x; } } // inner: giữ tham chiếu tới object Ngoai, đọc được x
    }

    public static void main(String[] args) {
        vd("ch12#1", "Class generic Hop<T>");
        Hop<String> a = new Hop<>("abc");         // <> : Java tự suy ra kiểu ở vế phải
        String s = a.get();                       // không cần ép kiểu
        Hop<Integer> b = new Hop<>(5);
        System.out.println(s);
        System.out.println(b.get() + 1);

        vd("ch12#2", "Method generic");
        System.out.println(dauTien(List.of("x", "y")));
        System.out.println(dauTien(List.of(10, 20)));

        vd("ch12#3", "Giới hạn kiểu: extends / ? extends");
        System.out.println("lonNhat = " + lonNhat(List.of(3, 9, 2)));
        System.out.println("lonNhat = " + lonNhat(List.of("an", "binh", "cuong")));
        System.out.println("tong(List<Integer>) = " + tong(List.of(1, 2, 3)));
        System.out.println("tong(List<Double>)  = " + tong(List.of(1.5, 2.5)));

        vd("ch12#4", "Comparable và Comparator");
        List<HocSinh> ds = new ArrayList<>(List.of(new HocSinh("Binh", 7), new HocSinh("An", 9), new HocSinh("Chi", 7)));
        Collections.sort(ds);                    // dùng thứ tự tự nhiên (Comparable)
        System.out.println("Comparable        : " + ds);
        ds.sort(Comparator.comparing(HocSinh::getTen));                       // theo tên
        System.out.println("theo tên          : " + ds);
        ds.sort(Comparator.comparingDouble(HocSinh::getDiem).reversed()       // điểm giảm dần
                .thenComparing(HocSinh::getTen));                             // rồi theo tên
        System.out.println("điểm giảm, rồi tên: " + ds);

        vd("ch12#5", "Nested / inner / anonymous class");
        Ngoai ngoai = new Ngoai();
        Ngoai.Trong trong = ngoai.new Trong();
        System.out.println("inner đọc được x = " + trong.doc());
        System.out.println("static nested: " + new Ngoai.LongTinh().getClass().getSimpleName());
        Iterator<Integer> it = new Iterator<Integer>() {      // anonymous class
            int i = 0;
            public boolean hasNext() { return i < 3; }
            public Integer next() { return i++; }
        };
        while (it.hasNext()) System.out.println("it.next() = " + it.next());
    }
}
