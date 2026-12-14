package coachm1.l01;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class L01KieuDuLieuTest {

    @Test
    @DisplayName("Bai 1: == so dia chi, equals so noi dung")
    void bai1_soSanhChuoi() {
        assertEquals("false / true", L01KieuDuLieu.soSanhChuoi("Admin", new String("Admin")));
        assertEquals("true / true", L01KieuDuLieu.soSanhChuoi("Admin", "Admin")); // cung literal -> cung object
        assertEquals("false / false", L01KieuDuLieu.soSanhChuoi("Admin", "admin"));
    }

    @Test
    @DisplayName("Bai 2: isStatusActive an toan voi null")
    void bai2_isStatusActive() {
        assertFalse(L01KieuDuLieu.isStatusActive(null));
        assertTrue(L01KieuDuLieu.isStatusActive(" Active "));
        assertTrue(L01KieuDuLieu.isStatusActive("active"));
        assertFalse(L01KieuDuLieu.isStatusActive("Inactive"));
        assertFalse(L01KieuDuLieu.isStatusActive(""));
    }

    @Test
    @DisplayName("Bai 3: this.env = env")
    void bai3_thisField() {
        L01KieuDuLieu.ConfigHolder h = new L01KieuDuLieu.ConfigHolder();
        assertEquals("informal", h.getEnv());
        h.setEnvironment("staging");
        assertEquals("staging", h.getEnv());
    }
}
