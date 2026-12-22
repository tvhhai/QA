package qa.starter.coach.m5.lesson2;

/** Đồ giả thay cho webui/base/BasePage: giữ biến WebUI và có waitForSpinnerHiddenIfExists(). */
public class BasePage {
    protected final PlaywrightActions WebUI;

    public BasePage(PlaywrightActions WebUI) {
        this.WebUI = WebUI;
    }

    public void waitForSpinnerHiddenIfExists() {
        Events.add("spinner");
    }
}
