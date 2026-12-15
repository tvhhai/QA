package qa.starter.coach.m3.lesson2;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.Map;

/**
 * M3 Lesson 2, bài 5 (Capstone): một hàm điền form dùng cho mọi form.
 * Lặp qua Map selector -> giá trị, xem ô là loại nào rồi gọi đúng hàm:
 * select -> selectOption, radio/checkbox -> check, còn lại -> fill. Thêm loại ô mới chỉ thêm một nhánh else if.
 */
public class Lesson2FormFiller {

    public void fillForm(Page page, Map<String, String> formData) {
        for (Map.Entry<String, String> entry : formData.entrySet()) {
            Locator field = page.locator(entry.getKey());
            String tag = field.evaluate("el => el.tagName.toLowerCase()").toString();
            String type = String.valueOf(field.getAttribute("type"));
            if (tag.equals("select")) {
                field.selectOption(entry.getValue());
            } else if (type.equals("radio") || type.equals("checkbox")) {
                field.check();
            } else {
                field.fill(entry.getValue());
            }
        }
    }
}
