package javabasic.ch01;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;



/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch01CoBanChay {
    @Chay.Ten("Bai 1: tinhTuoi")
    void bai1_tinhTuoi() {
        assertEquals("Ch01CoBan.tinhTuoi(2000, 2026)", 26, Ch01CoBan.tinhTuoi(2000, 2026));
        assertEquals("Ch01CoBan.tinhTuoi(2026, 2026)", 0, Ch01CoBan.tinhTuoi(2026, 2026));
    }
    @Chay.Ten("Bai 2: trungBinhCong (phai co phan le)")
    void bai2_trungBinhCong() {
        assertEquals("Ch01CoBan.trungBinhCong(3, 4)", 3.5, Ch01CoBan.trungBinhCong(3, 4), 0.0001);
        assertEquals("Ch01CoBan.trungBinhCong(5, 5)", 5.0, Ch01CoBan.trungBinhCong(5, 5), 0.0001);
        assertEquals("Ch01CoBan.trungBinhCong(-1, 0)", -0.5, Ch01CoBan.trungBinhCong(-1, 0), 0.0001);
    }
    @Chay.Ten("Bai 3: doCSangF")
    void bai3_doCSangF() {
        assertEquals("Ch01CoBan.doCSangF(100)", 212.0, Ch01CoBan.doCSangF(100), 0.0001);
        assertEquals("Ch01CoBan.doCSangF(0)", 32.0, Ch01CoBan.doCSangF(0), 0.0001);
        assertEquals("Ch01CoBan.doCSangF(-40)", -40.0, Ch01CoBan.doCSangF(-40), 0.0001);
    }
    @Chay.Ten("Bai 4: doiGiay")
    void bai4_doiGiay() {
        assertEquals("Ch01CoBan.doiGiay(3725)", "01:02:05", Ch01CoBan.doiGiay(3725));
        assertEquals("Ch01CoBan.doiGiay(0)", "00:00:00", Ch01CoBan.doiGiay(0));
        assertEquals("Ch01CoBan.doiGiay(60)", "00:01:00", Ch01CoBan.doiGiay(60));
        assertEquals("Ch01CoBan.doiGiay(90000)", "25:00:00", Ch01CoBan.doiGiay(90000));
    }
    @Chay.Ten("Bai 5: bmi lam tron 1 chu so")
    void bai5_bmi() {
        assertEquals("Ch01CoBan.bmi(70, 1.75)", 22.9, Ch01CoBan.bmi(70, 1.75), 0.0001);
        assertEquals("Ch01CoBan.bmi(60, 1.80)", 18.5, Ch01CoBan.bmi(60, 1.80), 0.0001);
    }
    @Chay.Ten("Bai 6: soSanhChuoi (== so dia chi, equals so noi dung)")
    void bai6_soSanhChuoi() {
        assertEquals("Ch01CoBan.soSanhChuoi(\"Admin\", new String(\"Admin\"))", "false / true", Ch01CoBan.soSanhChuoi("Admin", new String("Admin")));
        assertEquals("Ch01CoBan.soSanhChuoi(\"Admin\", \"Admin\")", "true / true", Ch01CoBan.soSanhChuoi("Admin", "Admin"));
        assertEquals("Ch01CoBan.soSanhChuoi(\"Admin\", \"admin\")", "false / false", Ch01CoBan.soSanhChuoi("Admin", "admin"));
    }
    @Chay.Ten("Bai 7: isStatusActive (an toan voi null)")
    void bai7_isStatusActive() {
        assertFalse("Ch01CoBan.isStatusActive(null)", Ch01CoBan.isStatusActive(null));
        assertTrue("Ch01CoBan.isStatusActive(\" Active \")", Ch01CoBan.isStatusActive(" Active "));
        assertTrue("Ch01CoBan.isStatusActive(\"active\")", Ch01CoBan.isStatusActive("active"));
        assertFalse("Ch01CoBan.isStatusActive(\"Inactive\")", Ch01CoBan.isStatusActive("Inactive"));
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch01CoBanChay());
    }
}
