package lamquen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * BÀI 1 - Làm quen Java + JUnit, CHƯA cần trình duyệt.
 *
 * Mục tiêu: hiểu 1 test gồm 3 bước  Chuẩn bị -> Thực hiện -> Kiểm tra,
 * và học cách NGHĨ RA các trường hợp cần test (đây là kỹ năng cốt lõi của QA).
 *
 * Mỗi hàm có chú thích @Test là một test case độc lập. Test nào lỗi sẽ báo đỏ riêng.
 */
class Bai1MatKhauTest {

    // ---------- Nhóm 1: trường hợp bình thường (happy path) ----------

    @Test
    void matKhauDungDayDu_thiHopLe() {
        // 1. Chuẩn bị dữ liệu
        String matKhau = "Abcdef12";
        // 2. Thực hiện: gọi hàm cần test
        boolean ketQua = KiemTraMatKhau.hopLe(matKhau);
        // 3. Kiểm tra: kết quả PHẢI là true. Nếu không, test thất bại.
        assertTrue(ketQua);
    }

    // ---------- Nhóm 2: mỗi quy tắc bị vi phạm 1 lần (mỗi test chỉ phá MỘT quy tắc) ----------

    @Test
    void thieuChuHoa_thiKhongHopLe() {
        assertFalse(KiemTraMatKhau.hopLe("abcdef12"));
    }

    @Test
    void thieuChuSo_thiKhongHopLe() {
        assertFalse(KiemTraMatKhau.hopLe("Abcdefgh"));
    }

    @Test
    void coKhoangTrang_thiKhongHopLe() {
        assertFalse(KiemTraMatKhau.hopLe("Abcd 123"));
    }

    // ---------- Nhóm 3: giá trị BIÊN (sát ranh giới 8 ký tự) - nơi bug hay nằm nhất ----------

    @Test
    void dai7KyTu_thiKhongHopLe() {   // ngay dưới ranh giới
        assertFalse(KiemTraMatKhau.hopLe("Abcde12"));
    }

    @Test
    void dai8KyTu_thiHopLe() {        // đúng ranh giới
        assertTrue(KiemTraMatKhau.hopLe("Abcdef12"));
    }

    // ---------- Nhóm 4: dữ liệu "bẩn", bất thường ----------

    @Test
    void null_thiKhongHopLe_vaKhongBiLoi() {
        assertFalse(KiemTraMatKhau.hopLe(null));
    }

    @Test
    void chuoiRong_thiKhongHopLe() {
        assertFalse(KiemTraMatKhau.hopLe(""));
    }

    @Test
    void matKhauRatDai_van_hopLe() {
        assertTrue(KiemTraMatKhau.hopLe("A1" + "x".repeat(1000)));
    }

    @Test
    void kyTuTiengViet_vaKyTuDacBiet_hopLe() {
        assertTrue(KiemTraMatKhau.hopLe("Mật#Khẩu9!"));
    }
}
