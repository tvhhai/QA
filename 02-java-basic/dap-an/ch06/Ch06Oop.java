package javabasic.ch06;

import java.util.ArrayList;
import java.util.List;

/** ĐÁP ÁN chương 6 – thử tự làm trước khi xem! */
public class Ch06Oop {

    public static class SinhVien {
        private final String ten;
        private final double diemToan;
        private final double diemLy;

        public SinhVien(String ten, double diemToan, double diemLy) {
            this.ten = ten; // this.ten = field, ten = tham số
            this.diemToan = diemToan;
            this.diemLy = diemLy;
        }

        public String getTen() {
            return ten;
        }

        public double diemTrungBinh() {
            return (diemToan + diemLy) / 2;
        }

        @Override
        public String toString() {
            return ten + " - " + diemTrungBinh();
        }
    }

    public static class TaiKhoan {
        private double soDu;

        public TaiKhoan(double soDuBanDau) {
            if (soDuBanDau < 0) throw new IllegalArgumentException("So du ban dau khong am");
            this.soDu = soDuBanDau;
        }

        public void nap(double soTien) {
            if (soTien <= 0) throw new IllegalArgumentException("So tien nap phai > 0");
            soDu += soTien;
        }

        public void rut(double soTien) {
            if (soTien <= 0) throw new IllegalArgumentException("So tien rut phai > 0");
            if (soTien > soDu) throw new IllegalArgumentException("Khong du so du");
            soDu -= soTien;
        }

        public double getSoDu() {
            return soDu;
        }
    }

    public static class Diem {
        private final double x;
        private final double y;

        public Diem(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }

        public double khoangCach(Diem khac) {
            double dx = x - khac.x;
            double dy = y - khac.y;
            return Math.sqrt(dx * dx + dy * dy);
        }

        public Diem dichChuyen(double dx, double dy) {
            return new Diem(x + dx, y + dy);
        }
    }

    public static class DoiTuongDem {
        private static int soLuong = 0; // static: dùng chung cho cả class

        public DoiTuongDem() {
            soLuong++;
        }

        public static int soLuongDaTao() {
            return soLuong;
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
            this.env = env;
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
            return new ArrayList<>(members);
        }
    }
}
