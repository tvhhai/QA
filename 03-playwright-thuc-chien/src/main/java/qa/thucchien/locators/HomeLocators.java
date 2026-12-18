package qa.thucchien.locators;

/**
 * Locator của phần chung trang chủ (đầu trang), không thuộc khối form nào.
 */
public final class HomeLocators {

    private HomeLocators() {
    }

    /** Tiêu đề lớn đầu trang. Neo theo khối chứa nó, KHÔNG theo chữ cần kiểm tra. */
    public static final String HEADER = "//div[contains(@class,'titlewrapper')]//h1";
}
