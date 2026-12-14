package coachm1.l07;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class L07KieuObjectTest {

    @Test
    @DisplayName("Bai 1: formatEntry (Boolean.TRUE.equals + String.valueOf)")
    void bai1_formatEntry() {
        assertEquals("debug=ENABLED", L07KieuObject.formatEntry("debug", true));
        assertEquals("debug=false", L07KieuObject.formatEntry("debug", false));
        assertEquals("port=8080", L07KieuObject.formatEntry("port", 8080));
        assertEquals("x=null", L07KieuObject.formatEntry("x", null));
        assertEquals("flag=true", L07KieuObject.formatEntry("flag", "true")); // String "true" KHONG phai Boolean.TRUE
    }

    @Test
    @DisplayName("Bai 2: resolveTags (instanceof truoc khi ep)")
    void bai2_resolveTags() {
        assertEquals(List.of("URGENT"), L07KieuObject.resolveTags("URGENT"));
        assertEquals(List.of("a", "b"), L07KieuObject.resolveTags(List.of("a", "b")));
    }

    @Test
    @DisplayName("Bai 3: validateAll gom het loi roi moi nem")
    void bai3_validateAll() {
        assertDoesNotThrow(() -> L07KieuObject.validateAll(List.of("a", "b")));
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> L07KieuObject.validateAll(Arrays.asList("a", "", null)));
        assertEquals("1: empty\n2: empty", ex.getMessage());
    }
}
