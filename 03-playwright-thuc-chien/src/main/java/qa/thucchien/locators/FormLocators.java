package qa.thucchien.locators;

/**
 * Locator của khối "Data Entry Form" ở trang chủ. Chỉ chứa CHUỖI, không chứa logic.
 * Locator có tham số dùng %s, page sẽ điền bằng String.format.
 */
public final class FormLocators {

    private FormLocators() {
    }

    public static final String NAME = "#name";
    public static final String EMAIL = "#email";
    public static final String PHONE = "#phone";
    public static final String ADDRESS = "#textarea";

    /** Radio giới tính theo chữ label, ví dụ "Male", "Female". */
    public static final String GENDER_BY_LABEL = "//label[normalize-space()='%s']/preceding-sibling::input[@type='radio'][1]";

    /** Checkbox ngày theo chữ label, ví dụ "Sunday". */
    public static final String DAY_BY_LABEL = "//label[normalize-space()='%s']/preceding-sibling::input[@type='checkbox'][1]";
}
