package javabasic.ch12;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/** ĐÁP ÁN chương 12 – thử tự làm trước khi xem! */
public class Ch12Generics {

    public static <T extends Comparable<T>> T lonNhat(List<T> ds) {
        if (ds.isEmpty()) throw new IllegalArgumentException("Danh sach rong");
        T max = ds.get(0);
        for (T x : ds) {
            if (x.compareTo(max) > 0) max = x;
        }
        return max;
    }

    public static class Cap<A, B> {
        private final A trai;
        private final B phai;

        public Cap(A trai, B phai) {
            this.trai = trai;
            this.phai = phai;
        }

        public A getTrai() { return trai; }

        public B getPhai() { return phai; }

        public Cap<B, A> dao() {
            return new Cap<>(phai, trai);
        }
    }

    public static class HocSinh implements Comparable<HocSinh> {
        private final String ten;
        private final double diem;

        public HocSinh(String ten, double diem) {
            this.ten = ten;
            this.diem = diem;
        }

        public String getTen() { return ten; }

        public double getDiem() { return diem; }

        @Override
        public int compareTo(HocSinh khac) {
            int c = Double.compare(khac.diem, this.diem); // đảo vế: điểm cao -> "nhỏ hơn" -> đứng trước
            return c != 0 ? c : this.ten.compareTo(khac.ten);
        }
    }

    public static List<String> sapXepTheoDoDai(List<String> ds) {
        List<String> kq = new ArrayList<>(ds);
        kq.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        return kq;
    }

    public static Iterator<Integer> dem(int tu, int den) {
        return new Iterator<Integer>() {
            private int hienTai = tu; // anonymous class "nhìn thấy" biến tu, den của method bao ngoài

            @Override
            public boolean hasNext() {
                return hienTai <= den;
            }

            @Override
            public Integer next() {
                if (!hasNext()) throw new NoSuchElementException();
                return hienTai++;
            }
        };
    }

    public static double tong(List<? extends Number> ds) {
        double t = 0;
        for (Number n : ds) t += n.doubleValue();
        return t;
    }
}
