package qa.starter.tests.coach.m5.lesson2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import qa.starter.coach.m5.lesson2.CommonLocators;
import qa.starter.coach.m5.lesson2.Events;
import qa.starter.coach.m5.lesson2.Locators;
import qa.starter.coach.m5.lesson2.PlaywrightActions;
import qa.starter.coach.m5.lesson2.RecruitmentSnippet;
import qa.starter.coach.m5.lesson2.Step;
import qa.starter.coach.m5.lesson2.VacancyFormVerifier;

/** Test cho Live Coding (RecruitmentSnippet) và Checkpoint Coding (VacancyFormVerifier) của M5 L2. Chỉ Java thuần. */
class Lesson2LocatorPageTest {

    private static final String DIR = "src/test/java/qa/starter/coach/m5/lesson2/";

    @BeforeEach
    void reset() {
        Events.clear();
        Locators.clearProperties();
    }

    /** Đọc file nguồn, bỏ các dòng comment cả dòng (không đụng chuỗi XPath bắt đầu bằng //). */
    private static String code(String fileName) throws Exception {
        StringBuilder sb = new StringBuilder();
        boolean inBlock = false;
        for (String line : Files.readAllLines(Path.of(DIR + fileName))) {
            String t = line.trim();
            if (inBlock) {
                if (t.contains("*/")) {
                    inBlock = false;
                }
                continue;
            }
            if (t.startsWith("/*")) {
                inBlock = !t.contains("*/");
                continue;
            }
            if (t.startsWith("//") || t.startsWith("*")) {
                continue;
            }
            sb.append(line).append('\n');
        }
        return sb.toString();
    }

    /** Gọi verifyDeleteConfirmationDialogTitleIsVisible bằng reflection để file khung (chưa đổi tên hàm) vẫn biên dịch được. */
    private static void verifyTitle(RecruitmentSnippet page, String title, int timeout) throws Throwable {
        try {
            RecruitmentSnippet.class.getDeclaredMethod("verifyDeleteConfirmationDialogTitleIsVisible", String.class, int.class)
                    .invoke(page, title, timeout);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    // ---------- Live Coding, test case 1: hai locator ----------

    @Test
    void live1_bothLocatorsGoThroughLocatorsCreate() {
        RecruitmentSnippet.specificDialogActionButton("Save");
        assertEquals("RecruitmentSnippet/specificDialogActionButton", Locators.getLocatorName());
        RecruitmentSnippet.sectionHeading("Projects");
        assertEquals("RecruitmentSnippet/sectionHeading", Locators.getLocatorName());
    }

    @Test
    void live1_buttonIsScopedToDialogAndUsesNormalizeSpaceText() {
        String save = RecruitmentSnippet.specificDialogActionButton("Save");
        assertTrue(save.contains("contains(@class, 'oxd-dialog-sheet')"), save);
        assertTrue(save.contains("normalize-space(text()) = 'Save'"), save);
        assertFalse(save.contains("normalize-space(.)"), save);
        assertTrue(RecruitmentSnippet.specificDialogActionButton("Yes, Delete").contains("'Yes, Delete'"));
    }

    @Test
    void live1_headingUsesWildcardNotH5() {
        String heading = RecruitmentSnippet.sectionHeading("Projects");
        assertFalse(heading.contains("h5"), heading);
        assertTrue(heading.contains("*"), heading);
        assertTrue(heading.contains("normalize-space(text()) = 'Projects'"), heading);
        assertNotEquals(heading, RecruitmentSnippet.sectionHeading("Jobs"));
    }

    // ---------- Live Coding, test case 2: tên hàm và @Step ----------

    @Test
    void live2_methodHasThreePartNameAndStepStartsWithVerify() throws Exception {
        Method m = RecruitmentSnippet.class.getDeclaredMethod("verifyDeleteConfirmationDialogTitleIsVisible",
                String.class, int.class);
        String step = m.getAnnotation(Step.class).value();
        assertTrue(step.startsWith("Verify"), step);
        assertTrue(step.contains("{expectedTitle}"), step);
        for (Method other : RecruitmentSnippet.class.getDeclaredMethods()) {
            assertNotEquals("verifyDialog", other.getName(), "tên cũ verifyDialog phải được đổi");
        }
    }

    // ---------- Live Coding, test case 3: logger, return, spinner ----------

    @Test
    void live3_visibleTitleLogsPassedNotObjectPassed() throws Throwable {
        RecruitmentSnippet page = new RecruitmentSnippet(new PlaywrightActions());
        verifyTitle(page, "Are you Sure?", 5);
        assertTrue(Events.LOG.contains("passed"), Events.LOG.toString());
        assertFalse(Events.LOG.contains("objectPassed"), Events.LOG.toString());
    }

    @Test
    void live3_invisibleTitleFailsAndNeverLogsPassed() {
        PlaywrightActions webUi = new PlaywrightActions();
        webUi.visible = false;
        RecruitmentSnippet page = new RecruitmentSnippet(webUi);
        assertThrows(AssertionError.class, () -> verifyTitle(page, "Are you Sure?", 5));
        assertTrue(Events.LOG.contains("failed"), Events.LOG.toString());
        assertFalse(Events.LOG.contains("passed"), Events.LOG.toString());
    }

    @Test
    void live3_noDeadReturnInSource() throws Exception {
        assertFalse(Pattern.compile("return\\s*;").matcher(code("RecruitmentSnippet.java")).find(),
                "không để return; sau logger.failed");
        assertFalse(code("RecruitmentSnippet.java").contains("objectPassed"));
    }

    @Test
    void live3_confirmDeleteEndsWithSpinnerWait() {
        RecruitmentSnippet page = new RecruitmentSnippet(new PlaywrightActions());
        page.confirmDeleteAndWaitForCompletion();
        assertEquals(2, Events.LOG.size(), Events.LOG.toString());
        assertTrue(Events.LOG.get(0).startsWith("click:"), Events.LOG.toString());
        assertEquals("spinner", Events.LOG.get(1));
    }

    // ---------- Checkpoint Coding: VacancyFormVerifier ----------

    private static Map<String, Object> vacancy() {
        Map<String, Object> v = new LinkedHashMap<>();
        v.put("Vacancy Name", "QA Engineer 2026");
        v.put("Job Title", "Automation Tester");
        v.put("Description", "Own the web test suite");
        return v;
    }

    private static PlaywrightActions screenMatching(Map<String, Object> v) {
        PlaywrightActions webUi = new PlaywrightActions();
        webUi.inputValues.put(CommonLocators.specificInputField("Vacancy Name"), String.valueOf(v.get("Vacancy Name")));
        webUi.innerTexts.put(CommonLocators.specificDropdownSelectedValue("Job Title"), String.valueOf(v.get("Job Title")));
        webUi.inputValues.put(CommonLocators.specificInputTextArea("Description"), String.valueOf(v.get("Description")));
        Events.clear();
        return webUi;
    }

    @Test
    void cp1_stepStartsWithVerifyAndLoopsOverKeySet() throws Exception {
        Method m = VacancyFormVerifier.class.getDeclaredMethod(
                "verifyAllValuesInAddVacancyFormAreDisplayedCorrectly", Map.class);
        assertEquals("Verify all values in Add Vacancy form are displayed correctly",
                m.getAnnotation(Step.class).value());
        String src = code("VacancyFormVerifier.java");
        assertTrue(src.contains("vacancy.keySet()"), "phải lặp qua vacancy.keySet()");
        assertFalse(Pattern.compile("\\b(String|Object)\\s+(expected|actual)\\w*").matcher(src).find(),
                "không tạo biến tạm expectedX/actualX");
    }

    @Test
    void cp2_dispatchesDropdownTextAreaAndInputLocators() {
        Map<String, Object> v = vacancy();
        VacancyFormVerifier page = new VacancyFormVerifier(screenMatching(v));
        page.verifyAllValuesInAddVacancyFormAreDisplayedCorrectly(v);
        assertTrue(Events.LOG.contains("innerText:" + CommonLocators.specificDropdownSelectedValue("Job Title")),
                Events.LOG.toString());
        assertTrue(Events.LOG.contains("inputValue:" + CommonLocators.specificInputTextArea("Description")),
                Events.LOG.toString());
        assertTrue(Events.LOG.contains("inputValue:" + CommonLocators.specificInputField("Vacancy Name")),
                Events.LOG.toString());
    }

    @Test
    void cp3_allMatchLogsExactlyOneSummaryPassed() {
        Map<String, Object> v = vacancy();
        VacancyFormVerifier page = new VacancyFormVerifier(screenMatching(v));
        page.verifyAllValuesInAddVacancyFormAreDisplayedCorrectly(v);
        assertEquals(1, Events.LOG.stream().filter("passed"::equals).count(), Events.LOG.toString());
        assertFalse(Events.LOG.contains("objectPassed"));
        assertFalse(Events.LOG.contains("failed"));
    }

    @Test
    void cp3_mismatchFailsViaLoggerAndNeverPasses() {
        Map<String, Object> v = vacancy();
        PlaywrightActions webUi = screenMatching(v);
        webUi.inputValues.put(CommonLocators.specificInputField("Vacancy Name"), "Another name");
        VacancyFormVerifier page = new VacancyFormVerifier(webUi);
        assertThrows(AssertionError.class, () -> page.verifyAllValuesInAddVacancyFormAreDisplayedCorrectly(v));
        assertTrue(Events.LOG.contains("failed"), Events.LOG.toString());
        assertFalse(Events.LOG.contains("passed"), Events.LOG.toString());
    }
}
