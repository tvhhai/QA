package javabasic.ch06;

import java.util.ArrayList;
import java.util.List;

/**
 * CHƯƠNG 6 – OOP cơ bản: class, object, constructor, đóng gói (private + getter), static.
 * Mỗi bài là một class lồng bên trong. Hãy khai báo field private và viết lại thân method/constructor.
 * Chạy:  mvn test -Dtest=Ch06OopTest
 */
public class Ch06Oop {

    /**
     * Bài 1: SinhVien có tên, điểm Toán, điểm Lý (đều private).
     * - diemTrungBinh() = (toán + lý) / 2
     * - toString() trả về "ten - dtb", ví dụ: "An - 7.0"
     */
    public static class SinhVien {
        // TODO: khai báo field private

        public SinhVien(String ten, double diemToan, double diemLy) {
            throw new UnsupportedOperationException("TODO Bai 1");
        }

        public String getTen() {
            throw new UnsupportedOperationException("TODO Bai 1");
        }

        public double diemTrungBinh() {
            throw new UnsupportedOperationException("TODO Bai 1");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("TODO Bai 1");
        }
    }

    /**
     * Bài 2: TaiKhoan ngân hàng (đóng gói: soDu là private, chỉ đổi qua nap/rut).
     * - Constructor: số dư ban đầu < 0 -> IllegalArgumentException.
     * - nap(soTien): soTien <= 0 -> IllegalArgumentException; ngược lại cộng vào số dư.
     * - rut(soTien): soTien <= 0 hoặc soTien > soDu -> IllegalArgumentException; ngược lại trừ đi.
     */
    public static class TaiKhoan {
        // TODO: khai báo field private

        public TaiKhoan(double soDuBanDau) {
            throw new UnsupportedOperationException("TODO Bai 2");
        }

        public void nap(double soTien) {
            throw new UnsupportedOperationException("TODO Bai 2");
        }

        public void rut(double soTien) {
            throw new UnsupportedOperationException("TODO Bai 2");
        }

        public double getSoDu() {
            throw new UnsupportedOperationException("TODO Bai 2");
        }
    }

    /**
     * Bài 3: Điểm trên mặt phẳng, BẤT BIẾN (immutable): field final, không có setter.
     * - khoangCach(khac): sqrt((x1-x2)^2 + (y1-y2)^2)
     * - dichChuyen(dx, dy): KHÔNG sửa this, trả về một Diem mới.
     */
    public static class Diem {
        // TODO: khai báo field private final

        public Diem(double x, double y) {
            throw new UnsupportedOperationException("TODO Bai 3");
        }

        public double getX() {
            throw new UnsupportedOperationException("TODO Bai 3");
        }

        public double getY() {
            throw new UnsupportedOperationException("TODO Bai 3");
        }

        public double khoangCach(Diem khac) {
            throw new UnsupportedOperationException("TODO Bai 3");
        }

        public Diem dichChuyen(double dx, double dy) {
            throw new UnsupportedOperationException("TODO Bai 3");
        }
    }

    /**
     * Bài 4: static = thuộc về CLASS, dùng chung cho mọi object.
     * Mỗi lần new DoiTuongDem() thì biến static tăng 1. soLuongDaTao() trả về số object đã tạo.
     */
    public static class DoiTuongDem {
        // TODO: khai báo biến static

        public DoiTuongDem() {
            // TODO: tăng biến đếm
        }

        public static int soLuongDaTao() {
            throw new UnsupportedOperationException("TODO Bai 4");
        }
    }

    /**
     * Bài 5 (bổ sung từ Automation Coach M1 – this và shadowing): class có field env và setter có tham số CÙNG TÊN env.
     * Viết setEnvironment sao cho field env THỰC SỰ được cập nhật.
     *
     * Bẫy: "env = env;" chỉ gán tham số cho chính nó, field vẫn là giá trị cũ ("informal").
     * Cách đúng: this.env = env;   (this = "của object này", phân biệt với tham số cùng tên)
     */
    public static class CauHinh {
        private String env = "informal";

        public void setEnvironment(String env) {
            throw new UnsupportedOperationException("TODO Bai 5");
        }

        public String getEnv() {
            return env;
        }
    }

    /**
     * Bài 6 (đóng gói – defensive copy): danh sách thành viên.
     * getMembers() phải trả về BẢN SAO, để bên ngoài gọi clear()/add() không phá được list bên trong.
     *
     * Bẫy: "private final List members": final chỉ khóa THAM CHIẾU (không gán list khác được), KHÔNG khóa nội dung.
     * Trả thẳng members ra ngoài = cho người khác sửa dữ liệu của bạn.
     * Cách làm: new ArrayList<>(members) hoặc List.copyOf(members).
     */
    public static class DanhSachThanhVien {
        private final List<String> members = new ArrayList<>();

        public void add(String ten) {
            members.add(ten);
        }

        public List<String> getMembers() {
            return members; // TODO Bai 6: đừng trả thẳng list gốc
        }
    }
}
