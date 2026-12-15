package qa.starter.coach.m3.lesson1;

import com.microsoft.playwright.Page;

import java.util.List;

/**
 * M3 Lesson 1, Live Coding bài 3: chọn radio/checkbox theo chữ của label.
 * Trên trang này input đứng TRƯỚC label cùng cha, nên đi bằng preceding-sibling::input (xem trang XPath M2).
 * Luôn dùng check(), không dùng click(): check() tự biết trạng thái nên không bỏ chọn khi gọi lại.
 */
public class Lesson1GuiChoices {

    private static final String INPUT_BY_LABEL = "//label[normalize-space(.) = '%s']/preceding-sibling::input";

    public void selectGenderAndDays(Page page, String genderLabel, List<String> dayLabels) {
        page.locator(String.format(INPUT_BY_LABEL, genderLabel)).check();
        for (String day : dayLabels) {
            page.locator(String.format(INPUT_BY_LABEL, day)).check();
        }
    }
}
