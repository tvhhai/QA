package coachm1.l04;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class L04MethodStringTest {

    @Test
    @DisplayName("Bai 1: extractLastName (trim + split \\s+)")
    void bai1_extractLastName() {
        assertEquals("Nguyen", L04MethodString.extractLastName(" Minh   Van   Nguyen "));
        assertEquals("An", L04MethodString.extractLastName("An"));
    }

    @Test
    @DisplayName("Bai 2: formatBadgeCode")
    void bai2_formatBadgeCode() {
        assertEquals("[QA-0042]", L04MethodString.formatBadgeCode("QA", 42));
        assertEquals("[DEV-0007]", L04MethodString.formatBadgeCode("DEV", 7));
    }

    @Test
    @DisplayName("Bai 3: invoiceCode")
    void bai3_invoiceCode() {
        assertEquals("INV-QA-0042", L04MethodString.invoiceCode("qa", 42));
    }

    @Test
    @DisplayName("Bai 4: formatPrice(double)")
    void bai4_formatPriceMotThamSo() {
        assertEquals("12.50 USD", L04MethodString.formatPrice(12.5));
    }

    @Test
    @DisplayName("Bai 5: formatPrice(double, String) - overloading")
    void bai5_formatPriceHaiThamSo() {
        assertEquals("12.50 VND", L04MethodString.formatPrice(12.5, "VND"));
        assertEquals("3.00 EUR", L04MethodString.formatPrice(3, "EUR"));
    }
}
