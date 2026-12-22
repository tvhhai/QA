package qa.starter.coach.m5.lesson1;

/** Đồ giả thay cho webui/pages/ClaimPage (extends BasePage) của framework M5. */
public class ClaimPage {
    private final PlaywrightActions webUi;

    public ClaimPage(PlaywrightActions webUi) {
        this.webUi = webUi;
    }

    public PlaywrightActions getWebUi() {
        return webUi;
    }
}
