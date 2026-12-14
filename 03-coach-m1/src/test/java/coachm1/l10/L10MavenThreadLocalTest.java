package coachm1.l10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import coachm1.l10.L10MavenThreadLocal.RequestContextHolder;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class L10MavenThreadLocalTest {

    @AfterEach
    void don() {
        // Tra lai nhu cu de cac test khong anh huong nhau (cung la thoi quen tot: set xong thi xoa).
        System.clearProperty("app.region");
        System.clearProperty("app.tier");
        RequestContextHolder.clear();
    }

    @Test
    @DisplayName("Bai 1: coordinates (GAV)")
    void bai1_coordinates() {
        assertEquals("com.acme.billing:invoice-engine:1.2.0",
                L10MavenThreadLocal.coordinates("com.acme.billing", "invoice-engine", "1.2.0"));
    }

    @Test
    @DisplayName("Bai 2: jarPath cua mvn clean package")
    void bai2_jarPath() {
        assertEquals("target/invoice-engine-1.2.0.jar", L10MavenThreadLocal.jarPath("invoice-engine", "1.2.0"));
    }

    @Test
    @DisplayName("Bai 3: readRegionOrDefault (-Dapp.region)")
    void bai3_readRegion() {
        System.clearProperty("app.region");
        assertEquals("us-east", L10MavenThreadLocal.readRegionOrDefault("us-east"));
        System.setProperty("app.region", "apac");
        assertEquals("apac", L10MavenThreadLocal.readRegionOrDefault("us-east"));
    }

    @Test
    @DisplayName("Bai 4: trace apac:standard")
    void bai4_regionAndTier() {
        System.setProperty("app.region", "apac"); // giong chay voi -Dapp.region=apac
        System.clearProperty("app.tier");
        assertEquals("apac:standard", L10MavenThreadLocal.regionAndTier());
        System.clearProperty("app.region");
        assertEquals("us-east:standard", L10MavenThreadLocal.regionAndTier());
    }

    @Test
    @DisplayName("Bai 5-7: ThreadLocal set / get / remove, moi thread mot ban rieng")
    void bai5_threadLocal() throws Exception {
        RequestContextHolder.setTraceId("main-1");
        AtomicReference<String> thayTrongThreadKhac = new AtomicReference<>("chua-chay");
        Thread t = new Thread(() -> thayTrongThreadKhac.set(RequestContextHolder.getTraceId()));
        t.start();
        t.join();
        assertNull(thayTrongThreadKhac.get());                      // thread khac KHONG thay gia tri cua main
        assertEquals("main-1", RequestContextHolder.getTraceId());  // main van giu gia tri cua minh
        RequestContextHolder.clear();
        assertNull(RequestContextHolder.getTraceId());              // remove xong thi het
    }
}
