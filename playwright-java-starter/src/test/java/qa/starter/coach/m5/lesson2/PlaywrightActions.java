package qa.starter.coach.m5.lesson2;

import java.util.HashMap;
import java.util.Map;

/** Đồ giả thay cho core/utils/PlaywrightActions (biến WebUI): không có trình duyệt, test tự nạp dữ liệu trả về. */
public class PlaywrightActions {
    public boolean visible = true;
    public final Map<String, String> innerTexts = new HashMap<>();
    public final Map<String, String> inputValues = new HashMap<>();

    public boolean checkLocatorIsVisible(String locator, int timeout) {
        Events.add("visible:" + locator);
        return visible;
    }

    public void click(String locator) {
        Events.add("click:" + locator);
    }

    public String getInnerText(String locator) {
        Events.add("innerText:" + locator);
        return innerTexts.get(locator);
    }

    public String getInputValue(String locator) {
        Events.add("inputValue:" + locator);
        return inputValues.get(locator);
    }
}
