package qa.starter.coach.m3.lesson4;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * M3 Lesson 4, chờ + assert kiểu web-first (3 bài). KHUNG: điền thân hàm, chạy
 * test,
 * rồi dán thân hàm vào Coach. Cấm Thread.sleep và page.waitForTimeout.
 * Coach tách thành 3 class (DynamicButtonPage, AjaxContentPage,
 * ToggleStatePage),
 * ở đây gom vào 1 class cho dễ chạy, chữ ký hàm giống hệt Coach.
 */
public class Lesson4Waits {

    /**
     * Bài 1 (khởi động). Trang chủ practice site, nút Dynamic Button đổi chữ START
     * <-> STOP
     * sau mỗi lần click, và name/class của nó cũng đổi theo.
     * Locator không được dựa vào chữ, name hay class. Dùng
     * //button[@onclick='toggleButton(this)'].
     * 1. click, rồi assertThat(...).hasText("STOP")
     * 2. click lần nữa, rồi assertThat(...).hasText("START")
     */
    public void toggleTwice(Page page) {
        Locator button = page.locator("//button[@onclick='toggleButton(this)']");
        // Locator button = page.locator("button[onclick='toggleButton(this)']");

        button.click();
        assertThat(button).hasText("STOP");

        button.click();
        assertThat(button).hasText("START");
    }

    /**
     * Bài 2. Trang
     * https://testautomationpractice.blogspot.com/p/gui-elements-ajax-hidden.html
     * Click #loadContent thì #ajaxContent bị xóa, khoảng 3 giây sau mới có thẻ h2
     * trong đó
     * và #statusLabel đổi thành "AJAX content loaded".
     * 1. click #loadContent
     * 2. chờ h2 trong #ajaxContent hiện: waitFor() hoặc assertThat(...).isVisible()
     * 3. assertThat(#statusLabel).hasText("AJAX content loaded")
     * 4. return innerText() của h2
     */
    public String loadAjaxContent(Page page) {
        page.locator("#loadContent").click();
        Locator heading = page.locator("#ajaxContent").getByRole(AriaRole.HEADING);
        assertThat(page.locator("#statusLabel")).hasText("AJAX content loaded");
        assertThat(heading).isVisible();
        return heading.innerText().trim();
    }

    /**
     * Bài 3. Cùng trang AJAX. Có 2 phần tử id="input2" nên phải dùng "#container
     * #input2".
     * 1. click #toggleInput, assertThat(#container #input2).isVisible(), fill "QA",
     * hasValue("QA")
     * 2. click #toggleInput lần nữa, chờ #container #input2 ẩn (waitFor HIDDEN hoặc
     * isHidden())
     * 3. check() #checkbox1, assertThat(...).isChecked()
     * Không dùng if (locator.isVisible()) hay if (locator.isChecked()): đọc 1 lần,
     * không chờ.
     */
    public void verifyToggleAndCheckbox(Page page) {
        Locator input2 = page.locator("#container #input2");
        Locator toggle = page.locator("#toggleInput");
        Locator checkbox = page.locator("#checkbox1");

        toggle.click();
        assertThat(input2).isVisible();
        input2.fill("QA");
        assertThat(input2).hasValue("QA");

        toggle.click();
        assertThat(input2).isHidden();

        checkbox.check();
        assertThat(checkbox).isChecked();
    }
}
