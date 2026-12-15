package qa.starter.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

/**
 * Page Object cho https://demo.playwright.dev/todomvc
 *
 * Nguyên tắc:
 *  - Test KHÔNG chứa selector. Chỉ Page Object biết selector; giao diện đổi thì sửa 1 chỗ.
 *  - Ưu tiên locator theo vai trò/nhãn/placeholder/testid thay vì CSS dài (ổn định hơn).
 *  - Page Object chỉ làm hành động và trả về Locator; assertion nằm trong test.
 */
public class TodoPage {

    private final Page page;
    private final String url;

    public TodoPage(Page page, String url) {
        this.page = page;
        this.url = url;
    }

    /**
     * Mở trang rồi chờ ô nhập hiện ra (M3 Lesson 1).
     * Dùng waitFor() hoặc assertThat(...) vì chúng TỰ CHỜ/THỬ LẠI. Đừng đọc ngay page.url() hay
     * locator.isVisible() rồi so sánh: đó chỉ là ảnh chụp tại một thời điểm, trang chuyển chậm
     * thì kết quả sai và test chạy lúc đúng lúc sai (flaky).
     * Muốn kiểm tra URL sau khi chuyển trang: assertThat(page).hasURL(Pattern.compile(".*dashboard.*")).
     */
    public TodoPage open() {
        page.navigate(url);
        newTodoInput().waitFor();
        return this;
    }

    // ---- Locator -----------------------------------------------------------------
    public Locator newTodoInput() {
        return page.getByPlaceholder("What needs to be done?");
    }

    public Locator items() {
        return page.getByTestId("todo-item");
    }

    public Locator itemTitles() {
        return page.getByTestId("todo-title");
    }

    public Locator itemByText(String text) {
        return items().filter(new Locator.FilterOptions().setHasText(text));
    }

    public Locator counter() {
        return page.getByTestId("todo-count");
    }

    // ---- Hành động -----------------------------------------------------------------
    public TodoPage add(String text) {
        newTodoInput().fill(text);
        newTodoInput().press("Enter");
        return this;
    }

    public TodoPage complete(String text) {
        itemByText(text).getByRole(AriaRole.CHECKBOX).check();
        return this;
    }

    public TodoPage delete(String text) {
        Locator item = itemByText(text);
        item.hover();
        item.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Delete")).click();
        return this;
    }

    public TodoPage filter(String linkName) {
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(linkName)).click();
        return this;
    }

    public TodoPage reload() {
        page.reload();
        newTodoInput().waitFor();
        return this;
    }
}
