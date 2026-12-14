package javabasic.ch02;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;



/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch02RenhNhanhChay {
    @Chay.Ten("Bai 1: laNamNhuan")
    void bai1_namNhuan() {
        assertTrue("Ch02RenhNhanh.laNamNhuan(2024)", Ch02RenhNhanh.laNamNhuan(2024));
        assertTrue("Ch02RenhNhanh.laNamNhuan(2000)", Ch02RenhNhanh.laNamNhuan(2000));
        assertFalse("Ch02RenhNhanh.laNamNhuan(1900)", Ch02RenhNhanh.laNamNhuan(1900));
        assertFalse("Ch02RenhNhanh.laNamNhuan(2023)", Ch02RenhNhanh.laNamNhuan(2023));
    }
    @Chay.Ten("Bai 2: xepLoai")
    void bai2_xepLoai() {
        assertEquals("Ch02RenhNhanh.xepLoai(8)", "GIOI", Ch02RenhNhanh.xepLoai(8));
        assertEquals("Ch02RenhNhanh.xepLoai(10)", "GIOI", Ch02RenhNhanh.xepLoai(10));
        assertEquals("Ch02RenhNhanh.xepLoai(7.9)", "KHA", Ch02RenhNhanh.xepLoai(7.9));
        assertEquals("Ch02RenhNhanh.xepLoai(6.5)", "KHA", Ch02RenhNhanh.xepLoai(6.5));
        assertEquals("Ch02RenhNhanh.xepLoai(5)", "TRUNG BINH", Ch02RenhNhanh.xepLoai(5));
        assertEquals("Ch02RenhNhanh.xepLoai(4.9)", "YEU", Ch02RenhNhanh.xepLoai(4.9));
        assertEquals("Ch02RenhNhanh.xepLoai(0)", "YEU", Ch02RenhNhanh.xepLoai(0));
        assertEquals("Ch02RenhNhanh.xepLoai(-0.1)", "KHONG HOP LE", Ch02RenhNhanh.xepLoai(-0.1));
        assertEquals("Ch02RenhNhanh.xepLoai(10.5)", "KHONG HOP LE", Ch02RenhNhanh.xepLoai(10.5));
    }
    @Chay.Ten("Bai 3: soNgayTrongThang")
    void bai3_soNgayTrongThang() {
        assertEquals("Ch02RenhNhanh.soNgayTrongThang(1, 2025)", 31, Ch02RenhNhanh.soNgayTrongThang(1, 2025));
        assertEquals("Ch02RenhNhanh.soNgayTrongThang(4, 2025)", 30, Ch02RenhNhanh.soNgayTrongThang(4, 2025));
        assertEquals("Ch02RenhNhanh.soNgayTrongThang(2, 2023)", 28, Ch02RenhNhanh.soNgayTrongThang(2, 2023));
        assertEquals("Ch02RenhNhanh.soNgayTrongThang(2, 2024)", 29, Ch02RenhNhanh.soNgayTrongThang(2, 2024));
        assertEquals("Ch02RenhNhanh.soNgayTrongThang(12, 2025)", 31, Ch02RenhNhanh.soNgayTrongThang(12, 2025));
        assertThrows("ném lỗi khi chạy: Ch02RenhNhanh.soNgayTrongThang(13, 2025)", IllegalArgumentException.class, () -> Ch02RenhNhanh.soNgayTrongThang(13, 2025));
        assertThrows("ném lỗi khi chạy: Ch02RenhNhanh.soNgayTrongThang(0, 2025)", IllegalArgumentException.class, () -> Ch02RenhNhanh.soNgayTrongThang(0, 2025));
    }
    @Chay.Ten("Bai 4: tienDien bac thang")
    void bai4_tienDien() {
        assertEquals("Ch02RenhNhanh.tienDien(0)", 0, Ch02RenhNhanh.tienDien(0));
        assertEquals("Ch02RenhNhanh.tienDien(50)", 90000, Ch02RenhNhanh.tienDien(50));
        assertEquals("Ch02RenhNhanh.tienDien(100)", 190000, Ch02RenhNhanh.tienDien(100));
        assertEquals("Ch02RenhNhanh.tienDien(120)", 240000, Ch02RenhNhanh.tienDien(120));
        assertEquals("Ch02RenhNhanh.tienDien(30)", 54000, Ch02RenhNhanh.tienDien(30));
        assertEquals("Ch02RenhNhanh.tienDien(101)", 192500, Ch02RenhNhanh.tienDien(101));
    }
    @Chay.Ten("Bai 5: chanLe")
    void bai5_chanLe() {
        assertEquals("Ch02RenhNhanh.chanLe(4)", "CHAN", Ch02RenhNhanh.chanLe(4));
        assertEquals("Ch02RenhNhanh.chanLe(0)", "CHAN", Ch02RenhNhanh.chanLe(0));
        assertEquals("Ch02RenhNhanh.chanLe(7)", "LE", Ch02RenhNhanh.chanLe(7));
        assertEquals("Ch02RenhNhanh.chanLe(-3)", "LE", Ch02RenhNhanh.chanLe(-3));
    }
    @Chay.Ten("Bai 6: containsSuccess (&& short-circuit)")
    void bai6_containsSuccess() {
        assertFalse("Ch02RenhNhanh.containsSuccess(null)", Ch02RenhNhanh.containsSuccess(null));
        assertTrue("Ch02RenhNhanh.containsSuccess(\"Login Success\")", Ch02RenhNhanh.containsSuccess("Login Success"));
        assertFalse("Ch02RenhNhanh.containsSuccess(\"Failed\")", Ch02RenhNhanh.containsSuccess("Failed"));
    }
    @Chay.Ten("Bai 7: & don KHONG short-circuit -> NPE voi null")
    void bai7_containsSuccessKhongShortCircuit() {
        assertThrows("ném lỗi khi chạy: Ch02RenhNhanh.containsSuccessKhongShortCircuit(null)", NullPointerException.class, () -> Ch02RenhNhanh.containsSuccessKhongShortCircuit(null));
        assertTrue("Ch02RenhNhanh.containsSuccessKhongShortCircuit(\"Success\")", Ch02RenhNhanh.containsSuccessKhongShortCircuit("Success"));
        assertFalse("Ch02RenhNhanh.containsSuccessKhongShortCircuit(\"nope\")", Ch02RenhNhanh.containsSuccessKhongShortCircuit("nope"));
    }
    @Chay.Ten("Bai 8: trace x++ + ++x")
    void bai8_traceTangTruocSau() {
        assertEquals("Ch02RenhNhanh.traceTangTruocSau()", "7 12", Ch02RenhNhanh.traceTangTruocSau());
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch02RenhNhanhChay());
    }
}
