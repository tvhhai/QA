package qa.thucchien.locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import qa.thucchien.actions.WebUI;

/**
 * BẢN THAM KHẢO: cùng các phần tử như FormLocators/HomeLocators nhưng lấy theo VAI TRÒ
 * (role, label, placeholder) thay vì XPath. Học song song để so sánh hai cách.
 *
 * Khác FormLocators: getByRole trả về Locator (không phải chuỗi), nên ở đây là HÀM
 * gọi WebUI.byRole/byPlaceholder, không phải hằng String.
 *
 * Kết quả dò trên trang thật (18/12/2026):
 * - Ô Name, Email có label "Name:", "Email:" nhưng label for="textbox" KHÔNG trỏ đúng id,
 *   nên getByLabel("Name:") KHÔNG tìm thấy. Phải dùng placeholder "Enter Name", "Enter EMail".
 * - Radio Male/Female, checkbox các ngày có label for đúng id, nên getByRole(RADIO, "Male") dùng được.
 *   setExact(true) để "Male" không khớp nhầm "Female".
 * - Trang chỉ có 1 tiêu đề cấp 1 (h1): getByRole(HEADING, level 1).
 */
public final class RoleLocators {

    private RoleLocators() {
    }

    /** Tiêu đề lớn đầu trang: tìm theo vai trò + cấp, KHÔNG theo chữ cần kiểm tra. */
    public static Locator header() {
        return WebUI.byRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(1));
    }

    public static Locator nameInput() {
        return WebUI.byPlaceholder("Enter Name");
    }

    public static Locator emailInput() {
        return WebUI.byPlaceholder("Enter EMail");
    }

    /** Radio giới tính theo tên hiển thị, ví dụ "Male". */
    public static Locator gender(String label) {
        return WebUI.byRole(AriaRole.RADIO, label);
    }

    /** Checkbox ngày theo tên hiển thị, ví dụ "Sunday". */
    public static Locator day(String label) {
        return WebUI.byRole(AriaRole.CHECKBOX, label);
    }
}
