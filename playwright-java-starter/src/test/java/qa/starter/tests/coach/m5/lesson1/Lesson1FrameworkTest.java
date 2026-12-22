package qa.starter.tests.coach.m5.lesson1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Properties;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import qa.starter.coach.m5.lesson1.AfterClass;
import qa.starter.coach.m5.lesson1.BeforeClass;
import qa.starter.coach.m5.lesson1.ClaimBaseTestExtension;
import qa.starter.coach.m5.lesson1.ClaimPage;
import qa.starter.coach.m5.lesson1.FrameworkBootstrapHelper;
import qa.starter.coach.m5.lesson1.PlaywrightActions;
import qa.starter.coach.m5.lesson1.TC01AdminAddNewEmployee;

/** Test cho Live Coding và Checkpoint Coding của M5 L1. Chỉ Java thuần, không cần mạng. */
class Lesson1FrameworkTest {

    @AfterEach
    void clearOverride() {
        System.clearProperty("headless");
    }

    @SuppressWarnings("unchecked")
    private static ThreadLocal<PlaywrightActions> webUiHolder() throws Exception {
        Field f = ClaimBaseTestExtension.class.getDeclaredField("threadLocalWebUI");
        f.setAccessible(true);
        return (ThreadLocal<PlaywrightActions>) f.get(null);
    }

    @SuppressWarnings("unchecked")
    private static ThreadLocal<ClaimPage> claimHolder(ClaimBaseTestExtension base) throws Exception {
        Field f = ClaimBaseTestExtension.class.getDeclaredField("threadLocalClaimPage");
        f.setAccessible(true);
        return (ThreadLocal<ClaimPage>) f.get(base);
    }

    private static ClaimPage callGetter(ClaimBaseTestExtension base) throws Exception {
        Method m = ClaimBaseTestExtension.class.getDeclaredMethod("getClaimPage");
        m.setAccessible(true);
        return (ClaimPage) m.invoke(base);
    }

    // ---------- Live Coding: ClaimBaseTestExtension ----------

    @Test
    void live_declaresThreadLocalAndProtectedField() throws Exception {
        Field tl = ClaimBaseTestExtension.class.getDeclaredField("threadLocalClaimPage");
        assertTrue(Modifier.isPrivate(tl.getModifiers()), "threadLocalClaimPage phải private");
        assertEquals(ThreadLocal.class, tl.getType());

        Field page = ClaimBaseTestExtension.class.getDeclaredField("claimPage");
        assertTrue(Modifier.isProtected(page.getModifiers()), "claimPage phải protected");
        assertEquals(ClaimPage.class, page.getType());

        Method getter = ClaimBaseTestExtension.class.getDeclaredMethod("getClaimPage");
        assertTrue(Modifier.isProtected(getter.getModifiers()), "getClaimPage phải protected");
    }

    @Test
    void live_lazyGetterInjectsWebUiAndReusesInstance() throws Exception {
        PlaywrightActions webUi = new PlaywrightActions();
        webUiHolder().set(webUi);
        try {
            ClaimBaseTestExtension base = new ClaimBaseTestExtension();
            assertNull(claimHolder(base).get(), "chưa gọi getter thì ThreadLocal còn rỗng");

            ClaimPage first = callGetter(base);
            assertNotNull(first);
            assertSame(webUi, first.getWebUi(), "ClaimPage phải nhận threadLocalWebUI.get()");
            assertSame(first, callGetter(base), "gọi lần hai phải trả đúng đối tượng cũ (lazy)");
        } finally {
            webUiHolder().remove();
        }
    }

    @Test
    void live_initInBeforeClassAndRemoveInAfterClass() throws Exception {
        webUiHolder().set(new PlaywrightActions());
        try {
            ClaimBaseTestExtension base = new ClaimBaseTestExtension();
            base.initClaimPage();

            Field page = ClaimBaseTestExtension.class.getDeclaredField("claimPage");
            page.setAccessible(true);
            assertNotNull(page.get(base), "initClaimPage phải gán claimPage");

            base.cleanupClaimPage();
            assertNull(claimHolder(base).get(), "cleanupClaimPage phải remove ThreadLocal");
        } finally {
            webUiHolder().remove();
        }
    }

    @Test
    void live_keepsLifecycleAnnotations() throws Exception {
        assertTrue(ClaimBaseTestExtension.class.getDeclaredMethod("initClaimPage")
                .isAnnotationPresent(BeforeClass.class));
        assertTrue(ClaimBaseTestExtension.class.getDeclaredMethod("cleanupClaimPage")
                .isAnnotationPresent(AfterClass.class));
    }

    // ---------- Checkpoint Coding: FrameworkBootstrapHelper ----------

    @Test
    void checkpoint_systemPropertyOverridesFile() {
        Properties file = new Properties();
        file.setProperty("headless", "false");
        System.setProperty("headless", "true");
        assertEquals("true", FrameworkBootstrapHelper.resolveGlobalSetting(file, "headless"));
    }

    @Test
    void checkpoint_fallsBackToFileWhenNoOverride() {
        Properties file = new Properties();
        file.setProperty("headless", "false");
        assertEquals("false", FrameworkBootstrapHelper.resolveGlobalSetting(file, "headless"));
    }

    @Test
    void checkpoint_emptySystemPropertyIsIgnored() {
        Properties file = new Properties();
        file.setProperty("headless", "false");
        System.setProperty("headless", "");
        assertEquals("false", FrameworkBootstrapHelper.resolveGlobalSetting(file, "headless"));
    }

    @Test
    void checkpoint_readsPrivateStaticFieldByReflection() {
        assertEquals("3.1.1",
                FrameworkBootstrapHelper.readStaticFieldOrDefault(TC01AdminAddNewEmployee.class, "REQ", "UNKNOWN"));
        assertEquals("TC01_Admin_Add_New_Employee",
                FrameworkBootstrapHelper.readStaticFieldOrDefault(TC01AdminAddNewEmployee.class, "SUITE", "UNKNOWN"));
    }

    @Test
    void checkpoint_missingFieldReturnsFallback() {
        assertEquals("UNKNOWN",
                FrameworkBootstrapHelper.readStaticFieldOrDefault(TC01AdminAddNewEmployee.class, "NOPE", "UNKNOWN"));
    }
}
