package lamquen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * BÀI 7 - Đây là bộ test mà một AI sinh ra khi được yêu cầu "viết test cho TinhTienDonHang".
 * Chạy lên TẤT CẢ ĐỀU XANH. Nhìn rất ổn. Nhiệm vụ của bạn: tìm xem nó YẾU ở đâu.
 * (Hãy đọc yêu cầu R1-R4 ở file TinhTienDonHang.java rồi đọc từng test dưới đây.)
 */
class Bai7AiSinhRaTest {

    @Test
    void donHangThuong_khongMaGiam_tinhPhiGiaoHang() {
        assertEquals(130_000, TinhTienDonHang.tinh(100_000, null));
    }

    @Test
    void donHangLon_duocMienPhiGiaoHang() {
        assertEquals(600_000, TinhTienDonHang.tinh(600_000, null));
    }

    @Test
    void coMaGiam_giamDuoc10PhanTram() {
        assertEquals(900_000, TinhTienDonHang.tinh(1_000_000, "GIAM10"));
    }

    @Test
    void coMaGiam_ketQuaNhoHonTongTienCongPhi() {
        int ketQua = TinhTienDonHang.tinh(250_000, "GIAM10");
        assertTrue(ketQua < 300_000);
    }

    @Test
    void tongTienBangKhong_baoLoi() {
        assertThrows(IllegalArgumentException.class, () -> TinhTienDonHang.tinh(0, null));
    }
}
