package javabasic.ch07;

import java.util.List;

/**
 * CHƯƠNG 7 – Kế thừa, abstract, interface, đa hình, equals/hashCode.
 * Chạy:  mvn test -Dtest=Ch07DaHinhTest
 */
public class Ch07DaHinh {

    /** Lớp trừu tượng cho sẵn – KHÔNG sửa. Mỗi hình con phải tự tính diện tích và chu vi. */
    public abstract static class HinhHoc {
        public abstract double dienTich();

        public abstract double chuVi();

        public String moTa() {
            return getClass().getSimpleName() + " dien tich=" + String.format("%.2f", dienTich());
        }
    }

    /**
     * Bài 1a: HinhTron kế thừa HinhHoc. dienTich = PI * r * r; chuVi = 2 * PI * r.
     * (Dùng Math.PI)
     */
    public static class HinhTron extends HinhHoc {
        // TODO: field bán kính

        public HinhTron(double banKinh) {
            throw new UnsupportedOperationException("TODO Bai 1a");
        }

        @Override
        public double dienTich() {
            throw new UnsupportedOperationException("TODO Bai 1a");
        }

        @Override
        public double chuVi() {
            throw new UnsupportedOperationException("TODO Bai 1a");
        }
    }

    /** Bài 1b: HinhChuNhat kế thừa HinhHoc. dienTich = dai * rong; chuVi = 2 * (dai + rong). */
    public static class HinhChuNhat extends HinhHoc {
        // TODO: field dài, rộng

        public HinhChuNhat(double dai, double rong) {
            throw new UnsupportedOperationException("TODO Bai 1b");
        }

        @Override
        public double dienTich() {
            throw new UnsupportedOperationException("TODO Bai 1b");
        }

        @Override
        public double chuVi() {
            throw new UnsupportedOperationException("TODO Bai 1b");
        }
    }

    /**
     * Bài 2 (đa hình): tổng diện tích của danh sách hình (có thể trộn tròn, chữ nhật, ...).
     * Chỉ cần gọi h.dienTich() – Java tự chọn đúng phiên bản của từng hình.
     */
    public static double tongDienTich(List<HinhHoc> dsHinh) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /** Interface cho sẵn: một cách giảm giá. */
    public interface GiamGia {
        double apDung(double gia);
    }

    /** Bài 3a: giảm theo phần trăm. new GiamPhanTram(10).apDung(200) -> 180 */
    public static class GiamPhanTram implements GiamGia {
        public GiamPhanTram(double phanTram) {
            throw new UnsupportedOperationException("TODO Bai 3a");
        }

        @Override
        public double apDung(double gia) {
            throw new UnsupportedOperationException("TODO Bai 3a");
        }
    }

    /** Bài 3b: giảm trừ thẳng một số tiền, nhưng giá không bao giờ âm. new GiamTienMat(50).apDung(30) -> 0 */
    public static class GiamTienMat implements GiamGia {
        public GiamTienMat(double soTien) {
            throw new UnsupportedOperationException("TODO Bai 3b");
        }

        @Override
        public double apDung(double gia) {
            throw new UnsupportedOperationException("TODO Bai 3b");
        }
    }

    /** Bài 3c: dùng interface như một "kiểu". Chỉ cần gọi g.apDung(gia). */
    public static double giaSauGiam(double gia, GiamGia g) {
        throw new UnsupportedOperationException("TODO Bai 3c");
    }

    /** Lớp cha cho sẵn – KHÔNG sửa. */
    public static class NhanVien {
        private final double luongCoBan;

        public NhanVien(double luongCoBan) {
            this.luongCoBan = luongCoBan;
        }

        public double luong() {
            return luongCoBan;
        }
    }

    /**
     * Bài 4: QuanLy kế thừa NhanVien, có thêm phụ cấp.
     * luong() = lương của NhanVien (gọi super.luong()) + phụ cấp.
     */
    public static class QuanLy extends NhanVien {
        // TODO: field phụ cấp

        public QuanLy(double luongCoBan, double phuCap) {
            super(luongCoBan);
            throw new UnsupportedOperationException("TODO Bai 4");
        }

        @Override
        public double luong() {
            throw new UnsupportedOperationException("TODO Bai 4");
        }
    }

    /**
     * Bài 5: SanPham so sánh bằng nhau theo MÃ (ma), không quan tâm tên.
     * Viết equals + hashCode (dùng java.util.Objects) và toString() trả về "ma:ten".
     */
    public static class SanPham {
        // TODO: field ma, ten

        public SanPham(String ma, String ten) {
            throw new UnsupportedOperationException("TODO Bai 5");
        }

        // TODO: equals, hashCode, toString
    }

    /**
     * Bài 6 (bổ sung từ Automation Coach M1 – Template Method): lớp cha abstract viết KHUNG chung một lần,
     * lớp con chỉ điền chỗ khác nhau (formatRow). export(rows) trả "REPORT" rồi mỗi dòng đã format, nối bằng "\n".
     * Ví dụ với lớp con format "- <dòng>": rows = {"a","b"} -> "REPORT\n- a\n- b".
     * Phần chung ở cha (không lặp code), phần khác nhau ở con (abstract).
     */
    public abstract static class XuatBaoCao {
        protected abstract String formatRow(String row);

        public final String export(String[] rows) {
            throw new UnsupportedOperationException("TODO Bai 6");
        }
    }

    /** Lớp con mẫu: định dạng "- <dòng>". (Có sẵn.) */
    public static class XuatGachDauDong extends XuatBaoCao {
        @Override
        protected String formatRow(String row) {
            return "- " + row;
        }
    }

    /**
     * Bài 7 (kiểu Object, instanceof): dữ liệu từ JSON/Map<String,Object> có thể là String, Integer, Boolean hoặc null.
     * moTa(Object value): "text:" + value cho String, "number:" + value cho Integer, "unknown" cho mọi thứ khác (kể cả null).
     * Dùng instanceof KIỂM TRA TRƯỚC rồi mới ép kiểu; ép bừa (String) 42 sẽ ném ClassCastException lúc chạy.
     * Lưu ý: null instanceof X luôn là false.
     */
    public static String moTa(Object value) {
        throw new UnsupportedOperationException("TODO Bai 7");
    }

    /**
     * Bài 8: định dạng một cặp key/value: value đúng là Boolean.TRUE -> "key=ENABLED"; còn lại "key=" + giá trị dạng chuỗi.
     * ("debug", true) -> "debug=ENABLED"; ("port", 8080) -> "port=8080"; ("x", null) -> "x=null".
     *
     * Hai "vũ khí" an toàn: Boolean.TRUE.equals(value) (chỉ true khi đúng Boolean true; null/String đều false, không ném lỗi)
     * và String.valueOf(value) (không bao giờ ném lỗi; null -> "null").
     */
    public static String formatEntry(String key, Object value) {
        throw new UnsupportedOperationException("TODO Bai 8");
    }
}
