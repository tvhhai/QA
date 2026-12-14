package javabasic.chay;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/**
 * Bộ "chạy thử": gọi code của bạn với dữ liệu mẫu rồi IN kết quả ra màn hình (không cần JUnit).
 *
 * Mỗi chương có một class tên ChNN...Chay (ví dụ Ch05MethodChay) với hàm main. Chạy nó, bạn sẽ thấy từng dòng:
 *   ✓ Ch05Method.tong(1, 2, 3)  ->  6                     (đúng như mong đợi)
 *   ✗ Ch05Method.tong(1, 2, 3)  ->  0   (mong đợi: 6)      (chưa đúng)
 *   … chưa làm: TODO Bai 1                                  (bài còn để nguyên throw)
 * Class này chỉ lo việc in và đếm; bạn KHÔNG cần đọc hay sửa nó.
 */
public final class Chay {

    private Chay() {}

    /** Gắn tên hiển thị cho một bài (đọc bằng reflection). */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    public @interface Ten {
        String value();
    }

    /** Mã nhỏ để dừng một bài khi một bước không thể tiếp tục. */
    private static final class DungBai extends RuntimeException {
        DungBai() {
            super(null, null, false, false);
        }
    }

    private static int dung;
    private static int sai;
    private static int chuaLam;

    // ----- dùng cho các chương trình ví dụ (package javabasic.vidu) -----

    /** In tiêu đề một ví dụ. Dòng này cũng là mốc để web tài liệu tách phần kết quả của từng ví dụ. */
    public static void vd(String id, String tieuDe) {
        System.out.println();
        System.out.println("── Ví dụ " + id + ": " + tieuDe + " ──");
    }

    // ----- chạy cả một class chạy thử -----

    public static void chay(Object doiTuong) {
        dung = 0;
        sai = 0;
        chuaLam = 0;
        Class<?> k = doiTuong.getClass();
        Method[] cacBai = Arrays.stream(k.getDeclaredMethods())
                .filter(m -> m.getName().matches("bai\\d+_.*"))
                .sorted(Comparator.comparingInt(m -> Integer.parseInt(m.getName().replaceAll("^bai(\\d+)_.*$", "$1"))))
                .toArray(Method[]::new);
        Method khoiTao = null;
        try {
            khoiTao = k.getDeclaredMethod("setUp");
            khoiTao.setAccessible(true);
        } catch (NoSuchMethodException e) {
            // không có thì thôi
        }
        for (Method m : cacBai) {
            Ten ten = m.getAnnotation(Ten.class);
            System.out.println();
            System.out.println("▶ " + (ten != null ? ten.value() : m.getName()));
            try {
                m.setAccessible(true);
                if (khoiTao != null) {
                    khoiTao.invoke(doiTuong);
                }
                m.invoke(doiTuong);
            } catch (InvocationTargetException e) {
                xuLyLoi(e.getCause());
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException(e);
            }
        }
        System.out.println();
        System.out.println("=== Tổng kết: " + dung + " đúng, " + sai + " chưa đúng, " + chuaLam + " bài chưa làm ===");
    }

    private static void xuLyLoi(Throwable loi) {
        if (loi instanceof DungBai) {
            return;
        }
        if (loi instanceof UnsupportedOperationException u
                && u.getMessage() != null && u.getMessage().startsWith("TODO")) {
            chuaLam++;
            System.out.println("  … chưa làm: " + u.getMessage());
            return;
        }
        sai++;
        System.out.println("  ✗ bị lỗi khi chạy: " + loi);
    }

    // ----- in từng dòng -----

    private static void ok(String bieuThuc, Object thucTe) {
        dung++;
        System.out.println("  ✓ " + bieuThuc + "  ->  " + hienThi(thucTe));
    }

    private static void loi(String bieuThuc, Object thucTe, String moTaMongDoi) {
        sai++;
        System.out.println("  ✗ " + bieuThuc + "  ->  " + hienThi(thucTe) + "   (mong đợi: " + moTaMongDoi + ")");
    }

    private static String hienThi(Object o) {
        if (o == null) {
            return "null";
        }
        if (o instanceof String s) {
            return "\"" + s.replace("\n", "\\n") + "\"";
        }
        if (o instanceof char[] c) {
            return Arrays.toString(c);
        }
        if (o instanceof int[] a) {
            return Arrays.toString(a);
        }
        if (o instanceof long[] a) {
            return Arrays.toString(a);
        }
        if (o instanceof double[] a) {
            return Arrays.toString(a);
        }
        if (o instanceof Object[] a) {
            return Arrays.deepToString(a);
        }
        return String.valueOf(o);
    }

    // ----- các hàm so sánh (cùng tên với JUnit để dễ đọc) -----

    public static void assertEquals(String bt, long mongDoi, long thucTe) {
        if (mongDoi == thucTe) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, String.valueOf(mongDoi));
        }
    }

    public static void assertEquals(String bt, long mongDoi, long thucTe, String ghiChu) {
        if (mongDoi == thucTe) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, mongDoi + " - " + ghiChu);
        }
    }

    public static void assertEquals(String bt, double mongDoi, double thucTe, double sai) {
        if (Math.abs(mongDoi - thucTe) <= sai) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, String.valueOf(mongDoi));
        }
    }

    public static void assertEquals(String bt, double mongDoi, double thucTe, double sai, String ghiChu) {
        if (Math.abs(mongDoi - thucTe) <= sai) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, mongDoi + " - " + ghiChu);
        }
    }

    public static void assertEquals(String bt, Object mongDoi, Object thucTe) {
        if (Objects.equals(mongDoi, thucTe)) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, hienThi(mongDoi));
        }
    }

    public static void assertEquals(String bt, Object mongDoi, Object thucTe, String ghiChu) {
        if (Objects.equals(mongDoi, thucTe)) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, hienThi(mongDoi) + " - " + ghiChu);
        }
    }

    public static void assertEquals(String bt, int mongDoi, Integer thucTe) {
        assertEquals(bt, (Object) Integer.valueOf(mongDoi), (Object) thucTe);
    }

    public static void assertEquals(String bt, Integer mongDoi, int thucTe) {
        assertEquals(bt, (Object) mongDoi, (Object) Integer.valueOf(thucTe));
    }

    public static void assertEquals(String bt, Integer mongDoi, Integer thucTe) {
        assertEquals(bt, (Object) mongDoi, (Object) thucTe);
    }

    public static void assertNotEquals(String bt, Object khongMongDoi, Object thucTe) {
        if (!Objects.equals(khongMongDoi, thucTe)) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, "khác " + hienThi(khongMongDoi));
        }
    }

    public static void assertArrayEquals(String bt, int[] mongDoi, int[] thucTe) {
        if (Arrays.equals(mongDoi, thucTe)) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, hienThi(mongDoi));
        }
    }

    public static void assertArrayEquals(String bt, Object[] mongDoi, Object[] thucTe) {
        if (Arrays.deepEquals(mongDoi, thucTe)) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, hienThi(mongDoi));
        }
    }

    public static void assertArrayEquals(String bt, char[] mongDoi, char[] thucTe) {
        if (Arrays.equals(mongDoi, thucTe)) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, hienThi(mongDoi));
        }
    }

    public static void assertArrayEquals(String bt, int[] mongDoi, int[] thucTe, String ghiChu) {
        if (Arrays.equals(mongDoi, thucTe)) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, hienThi(mongDoi) + " - " + ghiChu);
        }
    }

    public static void assertArrayEquals(String bt, Object[] mongDoi, Object[] thucTe, String ghiChu) {
        if (Arrays.deepEquals(mongDoi, thucTe)) {
            ok(bt, thucTe);
        } else {
            loi(bt, thucTe, hienThi(mongDoi) + " - " + ghiChu);
        }
    }

    public static void assertTrue(String bt, boolean dieuKien) {
        if (dieuKien) {
            ok(bt, true);
        } else {
            loi(bt, false, "true");
        }
    }

    public static void assertTrue(String bt, boolean dieuKien, String ghiChu) {
        if (dieuKien) {
            ok(bt, true);
        } else {
            loi(bt, false, "true - " + ghiChu);
        }
    }

    public static void assertFalse(String bt, boolean dieuKien) {
        if (!dieuKien) {
            ok(bt, false);
        } else {
            loi(bt, true, "false");
        }
    }

    public static void assertFalse(String bt, boolean dieuKien, String ghiChu) {
        if (!dieuKien) {
            ok(bt, false);
        } else {
            loi(bt, true, "false - " + ghiChu);
        }
    }

    public static void assertNull(String bt, Object thucTe) {
        if (thucTe == null) {
            ok(bt, null);
        } else {
            loi(bt, thucTe, "null");
        }
    }

    public static void assertNotSame(String bt, Object khongMongDoi, Object thucTe) {
        if (khongMongDoi != thucTe) {
            ok(bt, "(object khác nhau)");
        } else {
            loi(bt, "(cùng một object)", "hai object khác nhau");
        }
    }

    /** Việc cần chạy thử mà có thể ném lỗi. */
    @FunctionalInterface
    public interface Viec {
        void chay() throws Throwable;
    }

    public static void assertDoesNotThrow(String bt, Viec viec) {
        try {
            viec.chay();
            ok(bt, "(không ném lỗi)");
        } catch (UnsupportedOperationException u) {
            if (u.getMessage() != null && u.getMessage().startsWith("TODO")) {
                throw u;
            }
            loi(bt, "ném " + u, "không ném lỗi");
        } catch (Throwable t) {
            loi(bt, "ném " + t, "không ném lỗi");
        }
    }

    /** Trả về exception đã bắt được để test đọc tiếp message; nếu không đúng loại thì dừng bài. */
    public static <T extends Throwable> T assertThrows(String bt, Class<T> loai, Viec viec) {
        try {
            viec.chay();
        } catch (Throwable t) {
            if (loai.isInstance(t)) {
                String msg = t.getMessage() == null ? "" : "(\"" + t.getMessage() + "\")";
                ok(bt, "ném " + t.getClass().getSimpleName() + msg);
                return loai.cast(t);
            }
            if (t instanceof UnsupportedOperationException u
                    && u.getMessage() != null && u.getMessage().startsWith("TODO")) {
                throw u;
            }
            loi(bt, "ném " + t, "ném " + loai.getSimpleName());
            throw new DungBai();
        }
        loi(bt, "(không ném lỗi nào)", "ném " + loai.getSimpleName());
        throw new DungBai();
    }
}
