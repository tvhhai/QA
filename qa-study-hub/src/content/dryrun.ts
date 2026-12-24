import { practical } from './practical'
// Kịch bản trả lời phỏng vấn / dry run: câu ngắn, từ dễ đọc, có câu chốt.
// say = đọc nguyên văn · vi = ý chính · code = chỉ mở khi bị hỏi sâu.
export interface Script {
  id: string
  /** Chữ trên nút: 1–3 từ để liếc là thấy */
  tag: string
  q: string
  vi: string
  say: string[]
  end?: string
  code?: string
  hot?: boolean
}
export interface ScriptGroup {
  id: string
  title: string
  items: Script[]
}

export const rescue: { title: string; items: [string, string][] }[] = [
  {
    title: 'Cứu nguy',
    items: [
      ['Could you please repeat the question?', 'Nhờ hỏi lại'],
      ['Could you please clarify what you mean?', 'Chưa hiểu ý'],
      ['Could you speak a little more slowly, please?', 'Nói chậm lại'],
      ['Let me think for a few seconds.', 'Xin vài giây'],
      ['Do you mean the action timeout or the assertion timeout?', 'Hỏi lại cho rõ'],
      ['Sorry, my English is not very good. Let me say it in a simple way.', 'Xin nói đơn giản'],
      ['That is my answer. Thank you.', 'Kết thúc'],
    ],
  },
  {
    title: 'Chưa làm, chưa biết',
    items: [
      ["I don't have experience with this yet, but I am willing to learn.", 'Tôi chưa có kinh nghiệm'],
      ['I have not used it in a real project, but I understand the idea.', 'Chưa làm thật'],
      ['I have only practiced it in training, not in a real project.', 'Mới tập'],
      ['As far as I understand, …', 'Theo tôi hiểu thì'],
      ['I think …', 'Tôi nghĩ là'],
      ['It usually includes …', 'Thường gồm'],
      ['I would …', 'Tôi sẽ làm'],
      ['My approach would be …', 'Cách của tôi'],
      ['I would first check the logs, then the locator and the waits.', 'Sẽ kiểm tra lỗi thế nào'],
      ['I am not sure, but I would check the official documentation first.', 'Chưa chắc'],
      ["Sorry, I don't know this yet. I will learn it.", 'Không biết'],
      ['As a front-end developer, I fixed bugs reported by QA, so I know what a good bug report needs.', 'Liên hệ FE (chỉ nói nếu đúng)'],
      ['I am new to QA, but I learn fast, and my front-end background helps me.', 'Câu chốt'],
    ],
  },
]

export const groups: ScriptGroup[] = [
  { id: 'practical', title: 'Thực hành phỏng vấn', items: practical },
  {
    id: 'intro',
    title: 'Mở đầu',
    items: [
      {
        id: 'self',
        tag: 'Giới thiệu',
        hot: true,
        q: 'Can you introduce yourself?',
        vi: 'Kinh nghiệm front-end với Vue, rồi nối sang QA',
        say: [
          'Hello, my name is Hai. My background is front-end development, with 5 years of experience, mainly with Vue.',
          'My main work is designing the UI and turning those designs into features for users.',
          'To make those features work, I collaborate with the back-end team to design the APIs.',
          'After building features for years, I now have a chance to learn QA automation with Playwright and Java, and expand my role.',
          'This helps me see a feature not only as a developer, but also as a tester.',
        ],
        end: 'So when I build features in the future, I can prevent more bugs and think in a new way.',
      },
      {
        id: 'ask',
        tag: 'Hỏi ngược lại',
        q: 'Do you have any questions for us?',
        vi: 'Hỏi lại 1–2 câu cho chủ động',
        say: [
          'What does the team use for automation and CI?',
          'What will be my main tasks in the first month?',
        ],
        end: 'Thank you for your time.',
      },
    ],
  },
  {
    id: 'pw',
    title: 'Playwright',
    items: [
      {
        id: 'adv',
        tag: 'Ưu điểm',
        hot: true,
        q: 'What is the advantage of Playwright in web application testing?',
        vi: 'Ưu điểm của Playwright',
        say: [
          'First, Playwright has auto-waiting, so tests are less flaky.',
          'Second, it supports Chromium, Firefox and WebKit with one API.',
          'Third, each test can use a new browser context, so tests are isolated and can run in parallel.',
          'It also supports API testing, network mocking and Trace Viewer for debugging.',
        ],
        end: 'So Playwright is fast, stable and easy to debug.',
      },
      {
        id: 'visible',
        tag: 'Check visible',
        hot: true,
        q: 'How do you check a locator is visible on the web page?',
        vi: 'Kiểm tra element có hiển thị',
        say: [
          'To verify it, I use assertThat(locator).isVisible(). It waits and retries automatically.',
          'locator.isVisible() returns true or false immediately. It does not wait.',
          'If I need to wait first, I use locator.waitFor().',
        ],
        end: 'So for assertions, I prefer assertThat.',
        code: `assertThat(page.locator("#submit")).isVisible();
boolean visible = page.locator("#submit").isVisible(); // no wait
page.locator("#submit").waitFor(); // wait until visible`,
      },
      {
        id: 'timeout',
        tag: 'Timeout',
        hot: true,
        q: 'What is the default timeout for navigation and actions? How do you change it?',
        vi: 'Timeout mặc định: 30s thao tác/điều hướng, 5s assertion',
        say: [
          'The default timeout for actions and navigation is 30 seconds.',
          'The default timeout for assertions is 5 seconds.',
          'I can change it for the whole page or context with setDefaultTimeout and setDefaultNavigationTimeout.',
          'I can also change it for one step with setTimeout in the options.',
        ],
        end: 'So there are two levels: global and per action.',
        code: `page.setDefaultTimeout(60000);            // actions
page.setDefaultNavigationTimeout(60000);  // goto, reload
locator.click(new Locator.ClickOptions().setTimeout(5000));
page.navigate(url, new Page.NavigateOptions().setTimeout(60000));
PlaywrightAssertions.setDefaultAssertionTimeout(10000);`,
      },
      {
        id: 'alert',
        tag: 'Alert / Dialog',
        hot: true,
        q: 'How do you handle alerts and dialogs? (demoqa.com/alerts)',
        vi: 'Đăng ký handler TRƯỚC khi click. Nút cuối trên demoqa là prompt',
        say: [
          'I register a dialog handler before I click the button.',
          'Inside the handler, I call accept or dismiss. For a prompt, I pass the text to accept.',
          'If there is no handler, Playwright dismisses the dialog automatically.',
          'On demoqa, the last button opens a prompt, so I type a name and verify the result text.',
        ],
        end: 'The key point is: set the handler first, then click.',
        code: `page.onceDialog(dialog -> dialog.accept("Hai"));
page.locator("#promtButton").click();   // demoqa spells it "promt"
assertThat(page.locator("#promptResult")).containsText("Hai");

// other ids: #alertButton, #timerAlertButton (5s), #confirmButton`,
      },
      {
        id: 'auth',
        tag: 'Auth popup',
        hot: true,
        q: 'How do you handle the authentication popup?',
        vi: 'Popup đăng nhập của trình duyệt (basic auth)',
        say: [
          'This is HTTP basic authentication. It is not an HTML element, so I cannot locate it.',
          'I set the username and password when I create the browser context, with setHttpCredentials.',
          'I keep the password in a config file or an environment variable, not in the code.',
        ],
        end: 'So the popup does not appear during the test.',
        code: `BrowserContext context = browser.newContext(
    new Browser.NewContextOptions()
        .setHttpCredentials(user, password));`,
      },
      {
        id: 'download',
        tag: 'Download',
        hot: true,
        q: 'How do you handle file download?',
        vi: 'Chờ sự kiện download, click bên trong, rồi saveAs',
        say: [
          'I use page.waitForDownload and click the button inside it.',
          'Then I save the file with download.saveAs.',
          'Finally, I check that the file exists and check the file name.',
          'setAcceptDownloads is true by default in the context.',
        ],
        end: 'So I wait for the event, save the file, and verify it.',
        code: `Download download = page.waitForDownload(() -> {
    downloadButton.click();
});
Path file = Paths.get("downloads", download.suggestedFilename());
download.saveAs(file);
assertTrue(Files.exists(file));

// upload
page.locator("input[type='file']").setInputFiles(Paths.get("data/a.png"));`,
      },
      {
        id: 'popup',
        tag: 'Tab mới',
        hot: true,
        q: 'A Policy link opens a new tab. How do you handle it and verify the title?',
        vi: 'Link mở tab mới (trello.com)',
        say: [
          'I use page.waitForPopup and click the link inside it.',
          'It returns a new Page object.',
          'Then I wait for the page to load and verify the title with assertThat hasTitle.',
        ],
        end: 'After that, I can close the popup and continue on the first page.',
        code: `Page popup = page.waitForPopup(() ->
    page.getByRole(AriaRole.LINK,
        new Page.GetByRoleOptions().setName("Privacy Policy")).first().click());
popup.waitForLoadState();
assertThat(popup).hasTitle(Pattern.compile("Privacy Policy"));
popup.close();`,
      },
      {
        id: 'color',
        tag: 'Nút màu gì?',
        hot: true,
        q: 'How do you verify that a button is green?',
        vi: 'hasCSS · RGB, không phải hex hay tên màu',
        say: [
          'Color is a CSS property, so I use assertThat hasCSS with background-color.',
          'The browser returns RGB, so I compare with RGB, not the word green or a hex code.',
          'I check the real value in DevTools, in the Computed tab, or ask for the design color.',
          'If the color comes from a class like btn-success, checking the class is more stable.',
          'For a hover color, I hover first and then check.',
        ],
        end: 'CSS checks the real color. The class only checks the style name.',
        code: `Locator btn = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save"));

// 1) màu thật (hex #28a745 = rgb(40, 167, 69))
assertThat(btn).hasCSS("background-color", "rgb(40, 167, 69)");

// 2) theo class (ít gãy khi đổi mã màu)
assertThat(btn).hasClass(Pattern.compile("\\\\bbtn-success\\\\b"));

// 3) màu khi hover
btn.hover();
assertThat(btn).hasCSS("background-color", "rgb(33, 136, 56)");

// chữ: "color" · viền: "border-color" · có opacity: "rgba(40, 167, 69, 0.5)"
// đọc giá trị để debug:
String c = (String) btn.evaluate("e => getComputedStyle(e).backgroundColor");`,
      },
      {
        id: 'toast',
        tag: 'Toast · tooltip',
        hot: true,
        q: 'How do you verify a toast message or a tooltip?',
        vi: 'Chờ hiện · kiểm chữ · chờ biến mất',
        say: [
          'A toast appears for a few seconds, so I assert it right after the action.',
          'assertThat waits for it to appear, so I do not use sleep.',
          'If it should close by itself, I also check that it is hidden.',
          'For a tooltip, I hover on the element first.',
        ],
        end: 'Assert the text, not only that something popped up.',
        code: `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
Locator toast = page.getByRole(AriaRole.ALERT);      // hoặc getByText("Saved")
assertThat(toast).hasText("Saved successfully");
assertThat(toast).isHidden();                        // tự đóng

page.getByTestId("info").hover();
assertThat(page.getByRole(AriaRole.TOOLTIP)).containsText("Required");`,
      },
      {
        id: 'datepicker',
        tag: 'Chọn ngày',
        hot: true,
        q: 'How do you select a date in a date picker?',
        vi: 'input date: fill · lịch tự vẽ: click',
        say: [
          'If it is a native date input, I use fill with the format year, month, day.',
          'If it is a custom calendar, I open it and click the month and the day.',
          'I use a date relative to today, so the test does not expire.',
          'I also test past dates, the last day of a month and February 29.',
        ],
        end: 'After selecting, I assert the value in the field.',
        code: `String day = LocalDate.now().plusDays(7).toString();   // 2026-12-31
page.getByLabel("Start date").fill(day);
assertThat(page.getByLabel("Start date")).hasValue(day);

// lịch tự vẽ
page.locator("#datepicker").click();
page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
page.getByRole(AriaRole.GRIDCELL, new Page.GetByRoleOptions().setName("15").setExact(true)).click();`,
      },
      {
        id: 'sorttable',
        tag: 'Kiểm tra sắp xếp',
        hot: true,
        q: 'How do you verify that a table column is sorted?',
        vi: 'Đọc cột · so với bản tự sắp',
        say: [
          'I click the column header and wait for the table to update.',
          'I read all values of that column into a list.',
          'I sort a copy in code and compare the two lists.',
          'For prices, I convert text to numbers first.',
        ],
        end: 'Text sorting puts 100 before 9, so the data type matters.',
        code: `page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Price")).click();
Locator cells = page.locator("#products tbody td:nth-child(3)");
assertThat(cells.first()).hasText("$5.99");   // chờ bảng sắp xong

List<Double> actual = cells.allInnerTexts().stream()
    .map(t -> Double.parseDouble(t.replaceAll("[^0-9.]", "")))
    .toList();
assertEquals(actual.stream().sorted().toList(), actual);`,
      },
      {
        id: 'visual',
        tag: 'So sánh giao diện',
        hot: true,
        q: 'How do you do visual testing with Playwright Java?',
        vi: 'Java không có toHaveScreenshot',
        say: [
          'Visual testing compares a screenshot with an approved baseline image.',
          'The built-in screenshot assertion is in the JavaScript test runner, not in Java.',
          'In Java, I take a screenshot and compare it with an image library or a visual testing tool.',
          'I hide dynamic parts like time and use the same screen size.',
        ],
        end: 'I use it for layout. For one color or text, a normal assertion is better.',
        code: `page.setViewportSize(1280, 720);
byte[] actual = page.locator("#header").screenshot(
    new Locator.ScreenshotOptions().setMask(List.of(page.locator(".clock"))));
// so bytes chỉ đúng khi cùng máy, cùng trình duyệt; thực tế dùng thư viện so pixel có ngưỡng
BufferedImage now = ImageIO.read(new ByteArrayInputStream(actual));`,
      },
      {
        id: 'mockapi',
        tag: 'Mock API',
        hot: true,
        q: 'How do you test the UI when the API returns an error?',
        vi: 'page.route · fulfill',
        say: [
          'I mock the response with page.route, so I do not need a broken server.',
          'I return status 500 or an empty list and check what the user sees.',
          'I register the route before the action that calls the API.',
          'Mocks do not replace a real end to end test.',
        ],
        end: 'This lets me test errors that are hard to create for real.',
        code: `page.route("**/api/orders", route -> route.fulfill(new Route.FulfillOptions()
    .setStatus(500).setBody("{}")));
page.navigate("https://shop.test/orders");
assertThat(page.getByText("Something went wrong")).isVisible();

// danh sách rỗng
page.route("**/api/orders", route -> route.fulfill(new Route.FulfillOptions()
    .setContentType("application/json").setBody("[]")));`,
      },
      {
        id: 'brokenimg',
        tag: 'Ảnh bị hỏng',
        hot: true,
        q: 'How do you verify that an image is loaded and not broken?',
        vi: 'naturalWidth > 0 · isVisible chưa đủ',
        say: [
          'A broken image can still be visible, so isVisible is not enough.',
          'I check that the natural width of the image is greater than zero.',
          'I also check the alt text for accessibility.',
          'For many images, I loop over all of them.',
        ],
        end: 'Visible does not mean loaded.',
        code: `Locator logo = page.getByAltText("Logo");
assertThat(logo).isVisible();
page.waitForCondition(() -> (boolean) logo.evaluate("i => i.complete && i.naturalWidth > 0"));

for (Locator img : page.locator("img").all()) {
    boolean ok = (boolean) img.evaluate("i => i.complete && i.naturalWidth > 0");
    assertTrue(ok, img.getAttribute("src"));
}`,
      },
      {
        id: 'shadow',
        tag: 'Shadow DOM',
        hot: true,
        q: 'Can Playwright find elements inside a Shadow DOM?',
        vi: 'CSS xuyên được · XPath không',
        say: [
          'Yes. CSS and role locators go into an open shadow root automatically.',
          'XPath does not go into a shadow root.',
          'A closed shadow root cannot be reached this way.',
        ],
        end: 'So I avoid XPath for web components.',
        code: `page.locator("search-widget #query").fill("shoes");     // được
page.getByPlaceholder("Search").fill("shoes");           // được
// page.locator("//search-widget//input")                // 0 kết quả`,
      },
      {
        id: 'bold',
        tag: 'Chữ in đậm',
        q: 'How do you verify that a text is bold?',
        vi: 'hasCSS font-weight = 700',
        say: [
          'Bold is a CSS property, so I use assertThat hasCSS with font-weight.',
          'The browser returns a number, so I compare with 700, not the word bold.',
          'For the First Name header, I find it by the column header role.',
        ],
        end: 'Normal text is usually 400 and bold text is 700.',
        code: `Locator header = page.getByRole(AriaRole.COLUMNHEADER,
    new Page.GetByRoleOptions().setName("First Name"));
assertThat(header).hasCSS("font-weight", "700");

// Debug: xem giá trị thật
header.evaluate("e => getComputedStyle(e).fontWeight");`,
      },
      {
        id: 'placeholder',
        tag: 'Placeholder',
        q: 'How do you get the placeholder value of the Email textbox?',
        vi: 'Lấy thuộc tính placeholder',
        say: [
          'Placeholder is an HTML attribute, so I use getAttribute("placeholder").',
          'To verify it, I use assertThat hasAttribute.',
        ],
        end: 'So I use getAttribute to get it, and hasAttribute to verify it.',
        code: `Locator email = page.locator("input[type='email']").first();
String ph = email.getAttribute("placeholder");   // "Email"
assertThat(email).hasAttribute("placeholder", "Email");`,
      },
      {
        id: 'disabled',
        tag: 'Input disabled',
        q: 'An input is disabled and has a value. How do you get the value?',
        vi: 'inputValue() vẫn đọc được khi disabled',
        say: [
          'I use locator.inputValue. It works even when the input is disabled, because it only reads.',
          'I can verify it with assertThat hasValue and isDisabled.',
          'I do not use textContent, because the value of an input is not its text.',
        ],
        end: 'So inputValue is the correct method.',
        code: `String value = input.inputValue();
assertThat(input).isDisabled();
assertThat(input).hasValue("abc");`,
      },
      {
        id: 'signup',
        tag: 'Click Sign up',
        q: 'How do you click the "Sign up" button? What are the solutions?',
        vi: 'Nhiều cách, ưu tiên locator theo vai trò',
        say: [
          'My first choice is getByRole with the button name, because it is what the user sees.',
          'Other options are getByText, CSS or XPath.',
          'If there are many matches, I narrow the parent area.',
          'If something covers the button, for example a cookie banner, I close it first.',
          'Force click or JavaScript click is my last choice, because it can hide a real bug.',
        ],
        end: 'So I prefer getByRole.',
        code: `page.getByRole(AriaRole.BUTTON,
    new Page.GetByRoleOptions().setName("Sign up for Trello")).click();
// header: AriaRole.LINK, name "Get Trello for free"
locator.click(new Locator.ClickOptions().setForce(true));  // last choice
locator.dispatchEvent("click");                             // last choice`,
      },
      {
        id: 'shot',
        tag: 'Screenshot',
        q: 'How can you capture screenshots in Playwright?',
        vi: 'Chụp cả trang, chụp 1 element, đính vào Allure',
        say: [
          'I use page.screenshot for the page, and setFullPage for the full page.',
          'I use locator.screenshot for one element.',
          'When a test fails, I attach the screenshot to the Allure report.',
        ],
        end: 'Screenshots help me debug failed tests.',
        code: `page.screenshot(new Page.ScreenshotOptions()
    .setPath(Paths.get("page.png")).setFullPage(true));
locator.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("el.png")));
Allure.addAttachment("failed", new ByteArrayInputStream(page.screenshot()));`,
      },
      {
        id: 'methods',
        tag: 'Built-in methods',
        q: 'What other built-in methods do you know?',
        vi: 'Kể theo 4 nhóm cho dễ nhớ',
        say: [
          'For locators: getByRole, getByLabel, getByPlaceholder, getByTestId.',
          'For actions: click, fill, check, selectOption, hover, dragTo, setInputFiles.',
          'For waiting: waitForResponse, waitForURL, waitFor.',
          'For advanced cases: route to mock the network, storageState to reuse login, and tracing.',
        ],
        end: 'I check the documentation when I need a new one.',
        code: `page.locator("select#country").selectOption("VN");
page.frameLocator("#frame1").locator("h1");
page.route("**/api/users", r -> r.fulfill(new Route.FulfillOptions().setBody("[]")));
context.storageState(new BrowserContext.StorageStateOptions().setPath(Paths.get("auth.json")));`,
      },
      {
        id: 'headless',
        tag: 'Headless',
        q: 'Have you used headless mode?',
        vi: 'Headless = chạy không hiện cửa sổ',
        say: [
          'Yes. Headless mode runs the browser without a window.',
          'It is faster and it is good for CI like Jenkins.',
          'When I debug, I use headed mode to see the steps.',
          'I control it with a config value, for example -Dheadless=true.',
        ],
        end: 'So headless for CI, headed for debugging.',
        code: `browser = playwright.chromium().launch(
    new BrowserType.LaunchOptions().setHeadless(true));`,
      },
      {
        id: 'auto',
        tag: 'Auto-wait',
        q: 'What is auto-waiting?',
        vi: 'Playwright tự chờ element sẵn sàng rồi mới thao tác',
        say: [
          'Before a click, Playwright checks that the element is visible, stable, enabled and can receive events.',
          'For fill, it checks that the field is visible, enabled and editable.',
          'So I do not need Thread.sleep.',
        ],
        end: 'Auto-waiting makes tests more stable.',
      },
    ],
  },
  {
    id: 'fw',
    title: 'Framework · Allure',
    items: [
      {
        id: 'pom',
        tag: 'POM',
        hot: true,
        q: 'What is the Page Object Model? What are the benefits?',
        vi: 'Mỗi trang một class: locator + hành động',
        say: [
          'Page Object Model is a design pattern.',
          'Each page is one class. It keeps the locators and the actions of that page.',
          'The test class only calls these methods and checks the result.',
          'The benefits are: easy to maintain, reusable code and readable tests.',
        ],
        end: 'If the UI changes, I only update one page class.',
        code: `// LoginPage.java: locator + hành động của 1 trang
public class LoginPage {
    private final Page page;
    private final Locator username;
    private final Locator password;
    private final Locator loginButton;

    public LoginPage(Page page) {
        this.page = page;
        username = page.getByPlaceholder("Username");
        password = page.getByPlaceholder("Password");
        loginButton = page.getByRole(AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Login"));
    }

    public void login(String user, String pass) {
        username.fill(user);
        password.fill(pass);
        loginButton.click();
    }
}

// LoginTest.java: chỉ gọi method rồi kiểm tra
@Test
public void loginSuccess() {
    LoginPage loginPage = new LoginPage(page);
    loginPage.login("Admin", "admin123"); // tài khoản demo OrangeHRM
    assertThat(page).hasURL(Pattern.compile(".*/dashboard.*"));
}`,
      },
      {
        id: 'allure',
        tag: 'Allure report',
        hot: true,
        q: 'What report do you use? How do you integrate Playwright and Allure?',
        vi: '4 bước: dependency → aspectj → annotation → allure serve',
        say: [
          'I use Allure report with TestNG.',
          'First, I add the allure-testng dependency in pom.xml.',
          'Second, I add the AspectJ agent in the surefire plugin, so @Step works.',
          'Then I add @Step and @Description, and attach a screenshot when a test fails.',
          'Finally, I run mvn test and then allure serve to open the report.',
        ],
        end: 'The report shows pass, fail, steps, screenshots and history.',
        code: `<dependency>
  <groupId>io.qameta.allure</groupId>
  <artifactId>allure-testng</artifactId>
</dependency>
<!-- surefire argLine -->
-javaagent:"\${settings.localRepository}/org/aspectj/aspectjweaver/\${aspectj.version}/aspectjweaver-\${aspectj.version}.jar"

mvn clean test
allure serve target/allure-results`,
      },
      {
        id: 'data',
        tag: 'Data JSON',
        hot: true,
        q: 'Where do you save test data? How do you read JSON files?',
        vi: 'src/test/resources + Jackson ObjectMapper',
        say: [
          'I save test data in JSON files in src/test/resources.',
          'I read them with the Jackson library, using ObjectMapper.',
          'I can map the data to a Map, a JsonNode or a Java object.',
          'This separates test data from test code.',
        ],
        end: 'So I can change data without changing the code.',
        code: `ObjectMapper mapper = new ObjectMapper();
JsonNode data = mapper.readTree(Paths.get("src/test/resources/data/user.json").toFile());
String name = data.get("username").asText();`,
      },
      {
        id: 'exception',
        tag: 'Exception file',
        hot: true,
        q: 'How do you handle exceptions when working with files?',
        vi: 'try-catch IOException, báo rõ đường dẫn, không nuốt lỗi',
        say: [
          'I use try-catch and catch IOException.',
          'I use try-with-resources, so the file is closed automatically.',
          'I log a clear message with the file path, and throw the error again.',
          'I do not ignore the exception, because the test should fail fast.',
        ],
        end: 'So the team can find the problem quickly.',
        code: `try (InputStream in = Files.newInputStream(path)) {
    return mapper.readTree(in);
} catch (IOException e) {
    throw new RuntimeException("Cannot read file: " + path, e);
}`,
      },
      {
        id: 'testng',
        tag: 'TestNG là gì',
        hot: true,
        q: 'What do you know about TestNG?',
        vi: 'Annotation, thứ tự chạy, data provider, song song',
        say: [
          'TestNG is a test framework for Java.',
          'Common annotations are @BeforeSuite, @BeforeClass, @BeforeMethod, @Test, @AfterMethod and @AfterClass.',
          'It supports @DataProvider for many data sets, groups, priority and parallel execution in testng.xml.',
        ],
        end: 'I use it to organize and run test cases.',
      },
      {
        id: 'verify',
        tag: 'Verify vs Assert',
        hot: true,
        q: 'What is the difference between verify and assert? Give an example.',
        vi: 'Assert: fail là dừng. Verify (soft): ghi lỗi, chạy tiếp',
        say: [
          'Assert is a hard check. If it fails, the test stops.',
          'Verify is a soft check. If it fails, the test continues, and all errors are reported at the end.',
          'For example, I assert that login is successful, because the next steps need it.',
          'I verify many labels on a page, so I can see all wrong labels in one run.',
        ],
        end: 'In TestNG, verify is SoftAssert with assertAll at the end.',
        code: `Assert.assertEquals(page.title(), "Dashboard");   // stops here if fail

SoftAssert soft = new SoftAssert();
soft.assertEquals(nameLabel.innerText(), "Name");
soft.assertEquals(mailLabel.innerText(), "Email");
soft.assertAll();                                  // report all errors`,
      },
      {
        id: 'env',
        tag: 'Nhiều môi trường',
        q: 'How do you manage automation across multiple environments?',
        vi: 'Mỗi môi trường 1 file config, chọn bằng -Denv',
        say: [
          'I keep one config file for each environment, for example dev, staging and UAT.',
          'Each file has the URL and account information.',
          'I choose the environment with a Maven parameter, like -Denv=staging.',
          'The test code is the same. Only the config changes.',
          'Passwords are stored as secrets in CI.',
        ],
        end: 'So one test suite can run on many environments.',
        code: `mvn clean test -Denv=staging -Dheadless=true
// String env = System.getProperty("env", "dev");`,
      },
      {
        id: 'jenkins',
        tag: 'Jenkins',
        hot: true,
        q: 'Do you know Jenkins? What is it used for in testing?',
        vi: 'CI: tự chạy test khi có code mới / theo lịch',
        say: [
          'Jenkins is a CI tool. It runs jobs automatically.',
          'In testing, it pulls the code from Git, runs the automation tests with Maven, and publishes the Allure report.',
          'A job can run on a schedule, for example every night, or after a new commit or deployment.',
        ],
        end: 'I have basic knowledge and I want to practice more.',
        code: `pipeline {
  agent any
  stages {
    stage('Test') { steps { sh 'mvn clean test -Denv=staging -Dheadless=true' } }
  }
  post { always { allure results: [[path: 'target/allure-results']] } }
}`,
      },
    ],
  },
  {
    id: 'flaky',
    title: 'Flaky · Automation',
    items: [
      {
        id: 'flk',
        tag: 'Flaky test',
        hot: true,
        q: 'How do you handle flaky tests in Playwright?',
        vi: 'Tìm nguyên nhân → env, network, wait, locator, data',
        say: [
          'A flaky test sometimes passes and sometimes fails without a code change.',
          'First, I find the root cause with logs, screenshots and Trace Viewer.',
          'Then I check the environment and the network.',
          'I wait for the right condition and use auto-wait. I do not use Thread.sleep.',
          'I use stable locators, and I make each test independent.',
          'I prepare test data before the test and clean it after the test.',
        ],
        end: 'Retry can help for a short time, but it does not fix the root cause.',
      },
      {
        id: 'choose',
        tag: 'Auto hay manual',
        hot: true,
        q: 'How do you choose test cases for automation or manual testing?',
        vi: 'Lặp nhiều, ổn định, quan trọng → auto',
        say: [
          'I automate test cases that run often, like smoke and regression tests.',
          'I also choose important business flows, stable features, and tests with many data sets.',
          'I keep manual testing for new features that change a lot, UI and usability checks, exploratory testing and one-time tests.',
          'For example, scanning a QR code with a real phone camera.',
          'UI and UX: layout, colors, spacing and whether the screen is easy to use.',
          'Voice or video calls: sound quality, delay and a weak network.',
          'Also OTP by SMS, printing, CAPTCHA and gestures on a real device.',
        ],
        end: 'I think about the value and the maintenance cost.',
        code: "Ví dụ nên test tay:\n  QR        → quét bằng camera thật: xa/gần, mờ, thiếu sáng, QR hết hạn\n  UI/UX     → lệch layout, chữ bị cắt, thao tác có dễ hiểu không\n  Thoại     → nghe rõ không, trễ, mạng yếu, chuyển Wi-Fi sang 4G\n  OTP SMS   → tin nhắn tới điện thoại thật, tới trễ, OTP hết hạn\n  In ấn     → hóa đơn in ra có đúng khổ giấy\n  Cử chỉ    → vuốt, xoay màn hình, vân tay trên máy thật\nTự động được một phần:\n  QR        → API tạo QR, nội dung sau khi giải mã\n  UI        → chụp màn hình rồi so ảnh bằng công cụ so sánh",
      },
      {
        id: 'ai',
        code: 'After five failed sign-ins, the account is locked for 15 minutes.\nSuggest boundary tests for attempts 4, 5 and 6.\nList test data, steps and expected results.\nFlag unclear rules instead of guessing.',
        tag: 'AI',
        hot: true,
        q: 'Do you use AI? How do you use it in your work?',
        vi: 'Dùng AI khi làm dev và khi làm QA',
        say: [
          'Yes, I do. I mainly use Codex and Claude.',
          'As a developer, I use them to shorten functions, optimize code and design shared components.',
          'I connect them to Jira with MCP to read tickets, and to GitLab to create merge requests.',
          'I also use AI to check my commits and write clearer commit messages.',
          'In QA, I would use AI to read a ticket and suggest test cases, especially edge cases.',
          'With Playwright MCP, AI can open the page and help me find locators and write draft tests.',
          'When a test fails, I would give it the error log to find possible causes.',
        ],
        end: 'But I always check the result, run the tests myself, and never share sensitive data.',
      },
    ],
  },
  {
    id: 'api',
    title: 'API',
    items: [
      {
        id: 'apipost',
        tag: 'Test POST',
        hot: true,
        q: 'You have a POST API that creates a record. What positive cases would you cover, and how do you verify it?',
        vi: 'Đủ trường → chỉ trường bắt buộc → giá trị biên; kiểm 201 rồi GET lại',
        say: [
          'First, I send all valid fields.',
          'Second, I send only the required fields.',
          'Third, I send boundary values, like the maximum length.',
          'I check status 201, the response body and the new ID.',
          'Then I send a GET with that ID and compare the data.',
        ],
        end: 'So the record is created and can be read back.',
        code: `APIResponse res = request.post("/users", RequestOptions.create()
    .setData(Map.of("email", "a@test.com", "name", "Hai")));
assertEquals(201, res.status());
String id = JsonParser.parseString(res.text())
    .getAsJsonObject().get("id").getAsString();

APIResponse get = request.get("/users/" + id);
assertEquals(200, get.status());
assertTrue(get.text().contains("a@test.com"));`,
      },
      {
        id: 'validate',
        tag: 'Validate gì',
        hot: true,
        q: 'What do you validate in API testing?',
        vi: 'Status, body, schema, header, thời gian, lỗi, quyền',
        say: [
          'First, the status code, for example 200, 201, 400, 401 or 404.',
          'Second, the response body: data values, data types and required fields.',
          'Third, the schema, headers and response time.',
          'I also test negative cases, like wrong input or no permission.',
        ],
        end: 'If needed, I also check that the data is saved correctly.',
      },
      {
        id: 'getapi',
        tag: 'GET study',
        hot: true,
        q: 'You have an API to get a study. How do you handle it in Playwright?',
        vi: 'APIRequestContext: get → check status → parse JSON',
        say: [
          'I use APIRequestContext in Playwright.',
          'I set the base URL and the token in the header.',
          'I send a GET request with the study ID.',
          'Then I check the status code is 200, parse the JSON body, and verify the fields.',
        ],
        end: 'I also test a wrong ID, and I expect 404.',
        code: `APIRequestContext api = playwright.request().newContext(
    new APIRequest.NewContextOptions()
        .setBaseURL(baseUrl)
        .setExtraHTTPHeaders(Map.of("Authorization", "Bearer " + token)));

APIResponse res = api.get("/api/studies/1");
assertEquals(res.status(), 200);
JsonNode body = new ObjectMapper().readTree(res.text());
assertEquals(body.get("id").asInt(), 1);
api.dispose();`,
      },
    ],
  },
  {
    id: 'qa',
    title: 'Quy trình QA · Jira · Agile',
    items: [
      {
        id: 'ticket',
        tag: 'Nhận ticket',
        hot: true,
        q: 'What steps do you take when you are assigned a new ticket?',
        vi: 'Đọc → hỏi → viết TC → test → log bug → cập nhật',
        say: [
          'First, I read the ticket, the acceptance criteria and the design.',
          'Second, I ask questions if something is not clear.',
          'Third, I write test cases and prepare test data.',
          'When the build is ready, I test it and log bugs in Jira.',
          'After the fix, I retest and do regression testing on related areas.',
        ],
        end: 'Finally, I update the ticket status and add the test result.',
      },
      {
        id: 'jira',
        tag: 'Jira',
        hot: true,
        q: 'How do you work with Jira?',
        vi: 'Loại ticket, trạng thái, comment, link bug',
        say: [
          'I use Jira to manage stories, tasks and bugs.',
          'A common workflow is: To Do, In Progress, Code Review, Ready for Test, Testing, Done.',
          'When I find a bug, I create a bug ticket and link it to the story.',
          'If the fix fails, I reopen the ticket with a clear comment.',
          'I use filters and boards to track my work.',
        ],
        end: 'Jira keeps the whole team on the same page.',
      },
      {
        id: 'agile',
        tag: 'Agile / Scrum',
        hot: true,
        q: 'Do you know the Agile model? How does QA work in Scrum?',
        vi: 'Sprint 2 tuần + 4 buổi họp',
        say: [
          'In Scrum, we work in sprints, usually two weeks.',
          'We have Sprint Planning, Daily Meeting, Sprint Review and Retrospective.',
          'In planning, I estimate testing effort and check the acceptance criteria.',
          'In the daily meeting, I say what I did yesterday, what I will do today, and any blockers.',
          'During the sprint, I test each story as soon as it is ready.',
        ],
        end: 'QA joins from the beginning, not only at the end.',
      },
      {
        id: 'bug',
        tag: 'Bug report',
        hot: true,
        q: 'What information do you include in a bug report?',
        vi: 'Title, env, steps, actual, expected, severity, bằng chứng',
        say: [
          'A clear title.',
          'Environment: build version, browser and device.',
          'Preconditions and steps to reproduce.',
          'Actual result and expected result.',
          'Severity and priority.',
          'Evidence: screenshots, video or logs.',
        ],
        end: 'A good bug report helps the developer reproduce the bug quickly.',
      },
      {
        id: 'regbug',
        tag: 'Bug khi regression',
        hot: true,
        q: 'You find a bug during informal regression testing. How do you handle it?',
        vi: 'Tái hiện → kiểm trùng → log → báo → retest',
        say: [
          'First, I reproduce the bug and collect evidence.',
          'Then I check if it is already reported.',
          'I check if it happens on the old version, to know if it is a new regression.',
          'I log it in Jira with severity and priority.',
          'If it is serious, I inform the team lead and developer at once.',
          'After the fix, I retest it and add a test case to the regression suite.',
        ],
        end: 'I report it even if it is not part of my test case.',
      },
      {
        id: 'regression',
        tag: 'Regression',
        hot: true,
        q: 'What is regression testing? How is it different from retesting and smoke testing?',
        vi: 'Regression: chỗ cũ còn chạy không. Retest: bug đã sửa chưa. Smoke: build dùng được không',
        say: [
          'Regression testing checks that old features still work after a change.',
          'Retesting checks that a fixed bug is really fixed.',
          'Smoke testing is a quick check of the main functions of a new build.',
          'Informal or ad-hoc testing has no written test cases. I use my experience.',
        ],
        end: 'Regression tests are good candidates for automation.',
      },
      {
        id: 'figma',
        tag: 'Figma lệch ticket',
        hot: true,
        q: 'Do you know Figma? What if the design conflicts with the ticket?',
        vi: 'Không tự đoán, hỏi BA/PO, ghi lại quyết định',
        say: [
          'Yes. Figma is a design tool. I use it to check layout, text, colors and flow.',
          'If the design is different from the ticket, I do not guess.',
          'I take screenshots and ask the BA or PO which one is correct.',
          'Then I ask them to update the ticket or the design, and I update my test cases.',
        ],
        end: 'The team should agree on one source of truth.',
      },
      {
        id: 'design',
        tag: 'Kỹ thuật test',
        q: 'What test design techniques do you use?',
        vi: 'Phân vùng tương đương, giá trị biên, bảng quyết định',
        say: [
          'Equivalence partitioning: I group the input and test one value in each group.',
          'Boundary value analysis: for 1 to 100, I test 0, 1, 2, 99, 100 and 101.',
          'Decision table: for combinations of conditions.',
          'State transition: for status changes.',
        ],
        end: 'They give good coverage with fewer test cases.',
      },
      {
        id: 'severity',
        tag: 'Severity vs Priority',
        q: 'What is the difference between severity and priority?',
        vi: 'Severity: hỏng nặng tới đâu. Priority: sửa gấp tới đâu',
        say: [
          'Severity is how badly the bug affects the system.',
          'Priority is how soon we need to fix it.',
          'A wrong logo before a public launch can have low severity but high priority.',
        ],
        end: 'I would explain the impact and agree on priority with the team.',
      },
    ],
  },
  {
    id: 'xpath',
    title: 'Bài tay · XPath',
    items: [
      {
        id: 'trello',
        tag: 'Trello header',
        hot: true,
        q: 'On trello.com, write a dynamic XPath for the header items: Features, Solutions, Plans...',
        vi: 'Đã thử trên trang thật: mỗi chữ ra 2 kết quả (menu desktop + mobile)',
        say: [
          'I write one XPath with a parameter for the menu name.',
          'Pricing is a link and the others are buttons, so I accept both tags.',
          'I use normalize-space to ignore extra spaces.',
          'It finds two elements, for desktop and mobile menus, so I take the visible one.',
        ],
        end: 'With one method, I can locate all header items.',
        code: `// one item (dynamic)
String xpath = "//header//*[self::a or self::button][normalize-space()='%s']";
page.locator(String.format(xpath, "Features")).first().click();

// the four dropdown tabs at once (Pricing is not included)
//header//*[@data-testid='bignav-tab']

// loop
for (String name : List.of("Features", "Solutions", "Plans", "Pricing", "Resources")) {
    assertThat(page.locator(String.format(xpath, name)).first()).isVisible();
}`,
      },
      {
        id: 'xp',
        tag: 'XPath cơ bản',
        q: 'How do you write a dynamic XPath?',
        vi: 'contains, starts-with, axes',
        say: [
          'I avoid absolute XPath and long index paths.',
          'I use stable attributes like id, name or data-testid.',
          'I use functions like contains, starts-with and normalize-space.',
          'I use axes like following-sibling and ancestor to find related elements.',
        ],
        end: 'In Playwright, I prefer getByRole first, then CSS or XPath.',
        code: `//button[normalize-space()='Save']
//input[starts-with(@id,'user')]
//label[normalize-space()='Email']/following::input[1]
//tr[td[normalize-space()='Hai']]//button[normalize-space()='Edit']`,
      },
    ],
  },
  {
    id: "classic",
    title: "Kinh điển · QA",
    items: [
      {
        id: "stlc",
        tag: "STLC",
        hot: true,
        q: "What is the Software Testing Life Cycle?",
        vi: "6 bước: yêu cầu → kế hoạch → thiết kế → môi trường → chạy → đóng",
        say: [
          "First, requirement analysis.",
          "Then test planning and test case design.",
          "Next, set up the environment and execute the tests.",
          "Finally, test closure with a summary report.",
        ],
        end: "Testing starts early, from the requirements.",
      },
      {
        id: "lifecycle",
        tag: "Bug life cycle",
        hot: true,
        q: "Can you describe the bug life cycle?",
        vi: "New → Assigned → Fixed → Retest → Closed / Reopen",
        say: [
          "A new bug is created with the status New.",
          "It is assigned to a developer, who fixes it.",
          "QA retests the fix.",
          "If it passes, we close it. If it fails, we reopen it.",
          "It can also be Rejected, Duplicate or Deferred.",
        ],
        end: "QA owns the bug until it is closed.",
      },
      {
        id: "testcase",
        tag: "Viết test case",
        hot: true,
        q: "What does a good test case include?",
        vi: "ID, title, precondition, steps, data, expected",
        say: [
          "An ID and a clear title.",
          "Preconditions and test data.",
          "Simple steps.",
          "The expected result.",
          "I also cover positive and negative cases.",
        ],
        end: "Another person should be able to run it without asking me.",
      },
      {
        id: "levels",
        tag: "Test levels & types",
        hot: true,
        q: "What are the test levels and test types?",
        vi: "Component → Component integration → System → System integration → Acceptance",
        say: [
          "The levels are component (unit), component integration, system, system integration and acceptance testing.",
          "Functional testing checks what the system does.",
          "Non-functional testing checks how well it works, like performance, security and usability.",
          "Black box tests without looking at the code. White box uses the code.",
        ],
        end: "Smoke, sanity, retesting and regression describe the scope or purpose of a check, not its level.",
      },
      {
        id: "plan",
        tag: "Test plan",
        q: "What is in a test plan?",
        vi: "Phạm vi, cách làm, môi trường, lịch, rủi ro, tiêu chí vào/ra",
        say: [
          "Scope: what we test and what we do not test.",
          "Approach, environment and schedule.",
          "Roles and risks.",
          "Entry and exit criteria.",
        ],
        end: "It helps the team agree before testing.",
      },
    ],
  },
  {
    id: "case",
    title: "Tình huống hay hỏi",
    items: [
      {
        id: "notime",
        tag: "Không đủ thời gian",
        hot: true,
        q: "You do not have enough time to test everything. What do you do?",
        vi: "Ưu tiên theo rủi ro, báo sớm",
        say: [
          "I prioritize by risk.",
          "First, the main business flows and the changed areas.",
          "I tell the lead early what is not tested.",
          "I write the remaining risk in the report.",
        ],
        end: "I do not hide untested areas.",
      },
      {
        id: "reject",
        tag: "Dev không nhận bug",
        hot: true,
        q: "The developer says it is not a bug. What do you do?",
        vi: "Đưa bằng chứng + yêu cầu, hỏi BA/PO",
        say: [
          "I stay calm and check again.",
          "I show the steps, the evidence and the requirement.",
          "If we still disagree, I ask the BA or PO to decide.",
          "Then I update the ticket with the decision.",
        ],
        end: "We discuss the requirement, not the person.",
      },
      {
        id: "norepro",
        tag: "Không tái hiện được",
        q: "What do you do if you cannot reproduce a bug?",
        vi: "Ghi log, môi trường, thử nhiều lần, vẫn ghi ticket",
        say: [
          "I check the environment, the data and the user role again.",
          "I try several times and check the logs.",
          "I still report it with all the evidence and how often it happens.",
        ],
        end: "I mark it as intermittent.",
      },
      {
        id: "noreq",
        tag: "Không có yêu cầu",
        q: "How do you test without clear requirements?",
        vi: "Hỏi BA/PO, dựa vào app cũ, test khám phá",
        say: [
          "I ask the BA, PO or developer.",
          "I check the design, old tickets and similar features.",
          "I use exploratory testing and write down my assumptions.",
        ],
        end: "Then the team confirms the assumptions.",
      },
      {
        id: "prod",
        tag: "Lọt bug production",
        hot: true,
        q: "A bug is found in production. What do you do?",
        vi: "Đánh giá ảnh hưởng, sửa gấp, tìm nguyên nhân, thêm test",
        say: [
          "First, I check the impact and report it at once.",
          "I help the developer reproduce it.",
          "I retest the hotfix and do a quick regression.",
          "Later I find why we missed it and add a test case.",
        ],
        end: "The goal is to learn, not to blame.",
      },
    ],
  },
  {
    id: "soft",
    title: "Bản thân",
    items: [
      {
        id: "strength",
        tag: "Điểm mạnh / yếu",
        hot: true,
        q: "What are your strengths and weaknesses?",
        vi: "1 mạnh, 1 yếu và cách khắc phục",
        say: [
          "My strength is that I am careful and I like to find the root cause.",
          "My weakness is speaking English.",
          "I practice every day and I write clear messages.",
        ],
        end: "I am improving step by step.",
      },
      {
        id: "challenge",
        tag: "Khó khăn đã gặp",
        hot: true,
        q: "Tell me about a challenge you faced.",
        vi: "Kể chuyện flaky test: vấn đề → làm gì → kết quả",
        say: [
          "In my practice project, some tests were flaky.",
          "I checked the logs and screenshots.",
          "The cause was that the test acted before the page was ready.",
          "I added a proper wait for the loading spinner.",
        ],
        end: "After that, the tests were stable.",
      },
      {
        id: "why",
        tag: "Vì sao chọn dự án",
        q: "Why do you want to join this project?",
        vi: "Muốn làm automation thật, đúng thứ đang học",
        say: [
          "The project uses Playwright and Java, which I am learning.",
          "I want to use these skills in real work.",
          "I can also help with manual testing from the start.",
        ],
        end: "I am ready to learn quickly.",
      },
    ],
  },
  {
    id: "tech",
    title: "Java · API · SQL · Git",
    items: [
      {
        id: "oop",
        tag: "4 tính chất OOP",
        hot: true,
        q: "What are the four principles of OOP? Give examples in your framework.",
        vi: "Đóng gói, kế thừa, đa hình, trừu tượng",
        say: [
          "Encapsulation: locators are private in the page class.",
          "Inheritance: page classes extend BasePage.",
          "Polymorphism: the same method name works in different ways, by overload or override.",
          "Abstraction: the test calls login, without knowing the details.",
        ],
        end: "OOP makes the framework easy to maintain.",
      },
      {
        id: "collection",
        tag: "List · Set · Map",
        hot: true,
        q: "What is the difference between List, Set and Map?",
        vi: "List có thứ tự, Set không trùng, Map cặp key-value",
        say: [
          "A List keeps order and allows duplicates.",
          "A Set does not allow duplicates.",
          "A Map stores key and value pairs, and the keys are unique.",
        ],
        end: "For example, I use a Map for test data.",
      },
      {
        id: "iface",
        tag: "Interface vs abstract",
        q: "What is the difference between an interface and an abstract class?",
        vi: "Interface: hợp đồng, implements nhiều. Abstract: có field, extends một",
        say: [
          "An interface is a contract of what a class can do.",
          "A class can implement many interfaces.",
          "An abstract class can have fields and shared code.",
          "A class can extend only one.",
        ],
        end: "I use an abstract class for BaseTest.",
      },
      {
        id: "putpatch",
        tag: "PUT vs PATCH",
        hot: true,
        q: "What is the difference between PUT and PATCH?",
        vi: "PUT thay toàn bộ · PATCH sửa một phần",
        say: [
          "Both are used to update data.",
          "PUT replaces the whole resource, so I send all fields.",
          "PATCH updates only a part, so I send only the fields I want to change.",
          "After that, I call GET to check the changed fields and the other fields.",
        ],
        end: "PUT is idempotent. PATCH is not always.",
        code: "Đang có: {\"name\":\"Hai\", \"email\":\"hai@test.com\", \"role\":\"QA\"}\nPATCH {\"role\":\"Lead\"} → chỉ role đổi\nPUT   {\"role\":\"Lead\"} → mất name, email hoặc trả 400 (tùy API)",
      },
      {
        id: "auth401",
        tag: "401 vs 403",
        hot: true,
        q: "What is the difference between 401 and 403?",
        vi: "401: chưa biết bạn là ai · 403: biết nhưng không cho",
        say: [
          "401 Unauthorized means the user is not authenticated.",
          "For example, there is no token, or the token is wrong or expired.",
          "403 Forbidden means the user is logged in but has no permission.",
          "I test both with no token, an expired token and a user with a lower role.",
        ],
        end: "401 is who you are. 403 is what you can do.",
        code: "GET /admin/users, không token        → 401\nGET /admin/users, token hết hạn       → 401\nGET /admin/users, token của user thường → 403\nGET /admin/users, token của admin      → 200",
      },
      {
        id: "apitoken",
        tag: "Gửi token",
        hot: true,
        q: "How do you send a token in API testing with Playwright?",
        vi: "Login lấy token → gắn header Authorization",
        say: [
          "First, I call the login API and get the token from the response.",
          "Then I create a request context with the Authorization header.",
          "The value is Bearer and the token.",
          "All requests in that context send the token.",
        ],
        end: "I keep the password and token out of the source code.",
        code: "Map<String, String> headers = new HashMap<>();\nheaders.put(\"Authorization\", \"Bearer \" + token);\n\nAPIRequestContext api = playwright.request().newContext(\n    new APIRequest.NewContextOptions()\n        .setBaseURL(baseUrl)\n        .setExtraHTTPHeaders(headers));\n\nAPIResponse res = api.get(\"/api/users\");\nassertEquals(res.status(), 200);   // TestNG: (actual, expected)",
      },
      {
        id: "http",
        tag: "HTTP methods & status",
        hot: true,
        q: "What are the HTTP methods and common status codes?",
        vi: "GET/POST/PUT/PATCH/DELETE; 2xx, 4xx, 5xx",
        say: [
          "GET reads, POST creates, PUT replaces, PATCH updates a part, DELETE removes.",
          "200 is OK, 201 is created, 204 is no content.",
          "400 is bad request, 401 is not logged in, 403 is no permission, 404 is not found.",
          "500 is a server error.",
        ],
        end: "4xx is a client error and 5xx is a server error.",
      },
      {
        id: "sql",
        tag: "SQL cơ bản",
        hot: true,
        q: "Do you know SQL? What is the difference between INNER JOIN and LEFT JOIN?",
        vi: "INNER: chỉ dòng khớp. LEFT: giữ hết bảng trái",
        say: [
          "I use SELECT with WHERE, ORDER BY and GROUP BY to check data.",
          "INNER JOIN returns only the matching rows.",
          "LEFT JOIN returns all rows from the left table, and null if there is no match.",
        ],
        end: "I use SQL to verify that data is saved correctly.",
        code: "SELECT u.name, o.id\nFROM users u\nLEFT JOIN orders o ON o.user_id = u.id\nWHERE o.id IS NULL;  -- users without orders",
      },
      {
        id: "git",
        tag: "Git",
        hot: true,
        q: "Which Git commands do you use?",
        vi: "clone, branch, add, commit, push, pull, merge",
        say: [
          "I clone the repository and create a branch for my task.",
          "I add, commit and push my changes.",
          "Then I open a merge request for review.",
          "I pull the latest code often to avoid conflicts.",
        ],
        end: "I never push directly to the main branch of a team project.",
        code: "git checkout -b feature/TC01\ngit add .\ngit commit -m \"Add TC01\"\ngit pull origin develop\ngit push -u origin feature/TC01",
      },
    ],
  },
  {
    id: "pw2",
    title: "Playwright · hay hỏi thêm",
    items: [
      {
        id: "selenium",
        tag: "So với Selenium",
        hot: true,
        q: "What is the difference between Playwright and Selenium?",
        vi: "Playwright tự chờ, có context, trace; Selenium lâu đời, nhiều ngôn ngữ/trình duyệt",
        say: [
          "Playwright has auto-waiting. In Selenium, we usually write explicit waits.",
          "Playwright has browser contexts, Trace Viewer and network mocking built in.",
          "Selenium is older, has a big community and supports more browsers.",
        ],
        end: "For a modern web app, I prefer Playwright.",
      },
      {
        id: "context",
        tag: "Browser · Context · Page",
        hot: true,
        q: "What are Browser, BrowserContext and Page?",
        vi: "Browser > Context (phiên riêng) > Page (tab)",
        say: [
          "Browser is the browser instance.",
          "BrowserContext is like a new private profile with its own cookies.",
          "Page is one tab inside a context.",
        ],
        end: "So each test can have its own context.",
      },
      {
        id: "locator",
        tag: "Ưu tiên locator",
        hot: true,
        q: "Which locator strategy do you use first?",
        vi: "getByRole → label/placeholder/text → testid → CSS → XPath",
        say: [
          "First, getByRole, because it is close to the user.",
          "Then getByLabel, getByPlaceholder and getByText.",
          "getByTestId is very stable if developers add it.",
          "CSS or XPath is the last choice.",
        ],
        end: "If the project has its own rules, I follow them.",
      },
      {
        id: "frame",
        tag: "iframe · dropdown",
        q: "How do you work with iframes and dropdowns?",
        vi: "frameLocator; select dùng selectOption",
        say: [
          "For an iframe, I use frameLocator.",
          "For a select element, I use selectOption.",
          "For a custom dropdown, I click it and then click the option.",
        ],
        end: "So I check the HTML first.",
        code: "page.frameLocator(\"#frame1\").locator(\"h1\");\npage.locator(\"select#country\").selectOption(\"VN\");",
      },
      {
        id: "parallel",
        tag: "Chạy song song",
        q: "How do you run tests in parallel?",
        vi: "testng.xml parallel + thread-count, ThreadLocal",
        say: [
          "In TestNG, I set parallel and thread-count in testng.xml.",
          "Playwright Java is not thread safe, so each thread has its own Playwright and browser.",
          "I keep them in ThreadLocal.",
          "Tests must not share data.",
        ],
        end: "Parallel runs save a lot of time.",
      },
    ],
  },
  {
    id: "element",
    title: "Element · hàm hay hỏi",
    items: [
      {
        id: "input",
        tag: "Nhập vào ô input",
        hot: true,
        q: "Which method do you use to type into an input? What is the difference between fill and pressSequentially?",
        vi: "fill: điền một lần. pressSequentially: gõ từng phím",
        say: [
          "I usually use fill. It clears the old value and sets the new value at once.",
          "pressSequentially types one character at a time, like a real user.",
          "I use it for autocomplete or fields that react to each key.",
          "In old versions, it was called type.",
        ],
        end: "So fill is fast, and pressSequentially is for special cases.",
        code: "input.fill(\"hai\");\ninput.clear();\ninput.pressSequentially(\"Vie\", new Locator.PressSequentiallyOptions().setDelay(100)); // 1.38+\ninput.press(\"Enter\");",
      },
      {
        id: "gettext",
        tag: "Lấy chữ",
        hot: true,
        q: "What is the difference between textContent, innerText and inputValue?",
        vi: "textContent: cả chữ ẩn. innerText: chữ nhìn thấy. inputValue: giá trị ô nhập",
        say: [
          "textContent returns all text in the element, including hidden text.",
          "innerText returns only the text that the user can see.",
          "inputValue returns the value of an input, textarea or select.",
          "For many elements, I use allInnerTexts.",
        ],
        end: "For verification, I prefer assertThat hasText or hasValue, because they wait.",
        code: "String a = locator.textContent();\nString b = locator.innerText();\nString v = input.inputValue();\nList<String> all = page.locator(\"li\").allInnerTexts();",
      },
      {
        id: "click",
        tag: "Các kiểu click",
        hot: true,
        q: "What kinds of click do you know?",
        vi: "click, dblclick, chuột phải, hover",
        say: [
          "click for a normal click, and dblclick for a double click.",
          "For a right click, I set the button option to right.",
          "hover moves the mouse over an element, for example to open a menu.",
          "Playwright waits until the element is ready before clicking.",
        ],
        end: "I use force only when I understand why it is needed.",
        code: "locator.click();\nlocator.dblclick();\nlocator.click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));\nlocator.hover();",
      },
      {
        id: "checkbox",
        tag: "check vs click",
        hot: true,
        q: "What is the difference between check and click for a checkbox?",
        vi: "check: đảm bảo đã tick. click: đảo trạng thái",
        say: [
          "check makes sure the box is checked. If it is already checked, nothing happens.",
          "click only toggles it, so it may uncheck the box.",
          "I use uncheck to remove the tick, and isChecked to read the state.",
          "Radio buttons also use check.",
        ],
        end: "So check is safer than click.",
        code: "box.check();\nbox.uncheck();\nassertThat(box).isChecked();\npage.getByLabel(\"Male\").check();",
      },
      {
        id: "dropdown",
        tag: "Dropdown",
        hot: true,
        q: "How do you select a value in a dropdown?",
        vi: "Thẻ select: selectOption. Dropdown tự làm: click 2 lần",
        say: [
          "If it is an HTML select tag, I use selectOption.",
          "I can select by value or by label.",
          "If it is a custom dropdown, I click to open it and then click the option.",
        ],
        end: "selectOption does not work on custom dropdowns.",
        code: "select.selectOption(\"vn\");\nselect.selectOption(new SelectOption().setLabel(\"Vietnam\"));\npage.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(\"Vietnam\")).click();",
      },
      {
        id: "state",
        tag: "Kiểm trạng thái",
        hot: true,
        q: "Which methods check the state of an element?",
        vi: "isVisible, isEnabled, isChecked... không chờ; assertThat thì chờ",
        say: [
          "There are isVisible, isHidden, isEnabled, isDisabled, isEditable and isChecked.",
          "They return true or false.",
          "isVisible does not wait, so it can be wrong while the page is loading.",
          "assertThat waits and retries until the condition is true or it times out.",
        ],
        end: "I use is methods for if conditions, and assertThat for test results.",
      },
      {
        id: "many",
        tag: "Nhiều phần tử",
        hot: true,
        q: "What happens if a locator matches many elements? How do you handle it?",
        vi: "Lỗi strict mode. Dùng filter, nth, first, count",
        say: [
          "Actions like click fail because of strict mode.",
          "I make the locator more specific, for example with filter or a parent locator.",
          "If I really need one item, I use nth, first or last.",
          "count returns the number of elements.",
        ],
        end: "A specific locator is better than using first.",
        code: "Locator row = page.getByRole(AriaRole.ROW)\n    .filter(new Locator.FilterOptions().setHasText(\"Hai\"));\nrow.getByRole(AriaRole.BUTTON).click();\nint n = page.locator(\"li\").count();\npage.locator(\"li\").nth(2).click();",
      },
      {
        id: "handle",
        tag: "Locator vs ElementHandle",
        q: "What is the difference between a Locator and an ElementHandle?",
        vi: "Locator tìm lại mỗi lần; ElementHandle giữ một node cũ",
        say: [
          "A Locator finds the element again every time I use it.",
          "So it works well when the page re-renders.",
          "An ElementHandle points to one old node, which can become detached.",
        ],
        end: "Playwright recommends using Locator.",
      },
      {
        id: "keyboard",
        tag: "Phím · kéo thả",
        q: "How do you press keys and do drag and drop?",
        vi: "press, dragTo",
        say: [
          "I use press for keys like Enter, Tab or Control+A.",
          "I use dragTo to drag one element to another.",
        ],
        end: "Both are built-in methods.",
        code: "input.press(\"Control+A\");\npage.keyboard().press(\"Escape\");\nsource.dragTo(target);",
      },
      {
        id: "wait",
        tag: "Các kiểu chờ",
        hot: true,
        q: "What kinds of waits do you use?",
        vi: "Auto-wait → assertThat → waitFor / waitForResponse; tránh waitForTimeout",
        say: [
          "First, auto-waiting in actions.",
          "Then assertThat for expected results.",
          "For special cases, waitFor, waitForURL or waitForResponse.",
          "I avoid waitForTimeout and Thread.sleep.",
        ],
        end: "I wait for a condition, not for a fixed time.",
        code: "locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));\npage.waitForURL(\"**/dashboard\");\npage.waitForResponse(\"**/api/users\", () -> saveButton.click());",
      },
    ],
  },
  {
    id: "tools",
    title: "Allure · TestNG · method",
    items: [
      {
        id: "allurewhat",
        tag: "Allure là gì",
        hot: true,
        q: "What is Allure Report?",
        vi: "Báo cáo HTML đẹp, có bước, ảnh, lịch sử",
        say: [
          "Allure is an open source test report tool.",
          "It shows passed, failed, broken and skipped tests.",
          "It also shows steps, screenshots, logs and history.",
          "Failed means an assertion is wrong. Broken means an unexpected error.",
        ],
        end: "The report is easy to read for the whole team.",
      },
      {
        id: "allureanno",
        tag: "Annotation Allure",
        hot: true,
        q: "Which Allure annotations do you use?",
        vi: "@Step, @Description, @Severity, @Epic/@Feature/@Story",
        say: [
          "@Step shows a method as a step in the report.",
          "@Description explains the test case.",
          "@Severity shows how important the test is.",
          "@Epic, @Feature and @Story group the tests.",
        ],
        end: "@Step is the one I use the most.",
        code: "@Test\n@Description(\"Admin can add employee\")\n@Severity(SeverityLevel.CRITICAL)\npublic void addEmployee() { ... }\n\n@Step(\"Login with {user}\")\npublic void signIn(String user) { ... }",
      },
      {
        id: "allureattach",
        tag: "Ảnh khi fail",
        hot: true,
        q: "How do you attach a screenshot to Allure when a test fails?",
        vi: "Listener onTestFailure hoặc @AfterMethod",
        say: [
          "I check the test result in @AfterMethod or in a TestNG listener.",
          "If it failed, I take a screenshot.",
          "Then I add it with Allure.addAttachment or @Attachment.",
          "I can also attach the Playwright trace.",
        ],
        end: "So every failed test has evidence.",
        code: "@AfterMethod\npublic void tearDown(ITestResult result) {\n    if (result.getStatus() == ITestResult.FAILURE) {\n        Allure.addAttachment(\"screen\", new ByteArrayInputStream(page.screenshot()));\n    }\n}",
      },
      {
        id: "allurerun",
        tag: "Chạy report",
        q: "What is the difference between allure-results, allure serve and allure generate?",
        vi: "results: dữ liệu thô. serve: mở tạm. generate: xuất thư mục",
        say: [
          "allure-results is the raw data created by the test run.",
          "allure serve builds a temporary report and opens it.",
          "allure generate creates a report folder that we can keep or publish.",
          "In Jenkins, I use the Allure plugin.",
        ],
        end: "serve is for local, generate is for CI.",
      },
      {
        id: "order",
        tag: "Thứ tự annotation",
        hot: true,
        q: "What is the execution order of TestNG annotations?",
        vi: "Suite → Test → Class → Method → @Test rồi đóng ngược lại",
        say: [
          "BeforeSuite, BeforeTest, BeforeClass, BeforeMethod, then the Test.",
          "Then AfterMethod, AfterClass, AfterTest and AfterSuite.",
          "BeforeMethod and AfterMethod run for every test method.",
          "BeforeClass runs once for the class.",
        ],
        end: "For example, I open the browser in BeforeClass and log in in BeforeMethod.",
      },
      {
        id: "tgassert",
        tag: "Hàm Assert",
        hot: true,
        q: "Which assertion methods do you use?",
        vi: "assertEquals, assertTrue, SoftAssert.assertAll",
        say: [
          "assertEquals compares the actual and the expected value.",
          "assertTrue and assertFalse check a condition.",
          "assertNotNull checks that a value exists.",
          "SoftAssert collects errors, and assertAll reports them.",
        ],
        end: "For UI checks, I prefer Playwright assertThat because it waits.",
        code: "Assert.assertEquals(actual, expected, \"wrong title\");\nAssert.assertTrue(isDisplayed);\nSoftAssert soft = new SoftAssert();\nsoft.assertAll();",
      },
      {
        id: "provider",
        tag: "DataProvider",
        hot: true,
        q: "What is DataProvider in TestNG?",
        vi: "Chạy một test với nhiều bộ dữ liệu",
        say: [
          "DataProvider runs one test many times with different data.",
          "The data method returns a two-dimensional array.",
          "The test uses the dataProvider attribute to get it.",
        ],
        end: "So I do not copy the same test.",
        code: "@DataProvider(name = \"users\")\npublic Object[][] users() {\n    return new Object[][] {{\"admin\", true}, {\"wrong\", false}};\n}\n\n@Test(dataProvider = \"users\")\npublic void login(String user, boolean ok) { ... }",
      },
      {
        id: "tgattr",
        tag: "priority · groups",
        hot: true,
        q: "What are priority, groups, dependsOnMethods and enabled?",
        vi: "Số nhỏ chạy trước; phụ thuộc fail thì bị skip",
        say: [
          "priority sets the order. A smaller number runs first.",
          "groups lets me run a set of tests, like smoke.",
          "dependsOnMethods skips the test if the other test fails.",
          "enabled equals false turns a test off.",
        ],
        end: "I avoid dependencies, because tests should be independent.",
        code: "@Test(priority = 1, groups = {\"smoke\"})\n@Test(dependsOnMethods = \"login\")\n@Test(enabled = false)",
      },
      {
        id: "suite",
        tag: "testng.xml · retry",
        q: "What is testng.xml? How do you rerun failed tests?",
        vi: "File cấu hình bộ test; IRetryAnalyzer",
        say: [
          "testng.xml defines which classes and groups to run.",
          "It can also set parallel execution and parameters.",
          "To retry a failed test, I implement IRetryAnalyzer.",
          "TestNG also creates testng-failed.xml to rerun failed tests.",
        ],
        end: "Retry should not hide real bugs.",
      },
      {
        id: "common",
        tag: "Method hay dùng",
        hot: true,
        q: "Which Playwright methods do you use every day?",
        vi: "navigate → getBy... → fill/click → assertThat",
        say: [
          "To open a page, I use navigate.",
          "To find elements, getByRole, getByLabel and locator.",
          "To act, fill, click, check and selectOption.",
          "To read, innerText, inputValue and getAttribute.",
          "To verify, assertThat with isVisible, hasText and hasURL.",
        ],
        end: "I remember them as open, find, act, read and verify.",
        code: "page.navigate(url);\npage.getByLabel(\"Email\").fill(\"a@b.com\");\npage.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Save\")).click();\nassertThat(page).hasURL(Pattern.compile(\"dashboard\"));",
      },
    ],
  },
  {
    id: "fe",
    title: "Front-end",
    items: [
      {
        id: "fehelp",
        tag: "FE giúp gì",
        hot: true,
        q: "How does your front-end experience help you in testing?",
        vi: "Locator, DevTools, hiểu lỗi đến từ đâu",
        say: [
          "I understand HTML and CSS, so I can write stable locators.",
          "I can use DevTools to see if a bug is in the UI or in the API.",
          "I know where bugs often happen: validation, loading and empty states.",
          "I can also talk with developers easily.",
        ],
        end: "So I can write clearer bug reports.",
      },
      {
        id: "vue",
        tag: "Vue là gì",
        hot: true,
        q: "What is Vue? What are components?",
        vi: "Framework JS; giao diện ghép từ component; dữ liệu đổi thì màn hình đổi",
        say: [
          "Vue is a JavaScript framework to build user interfaces.",
          "A component is a reusable part of the page, like a button or a form.",
          "Vue is reactive: when the data changes, the screen updates.",
          "A parent sends data with props, and a child sends events with emit.",
        ],
        end: "For testing, I wait for the screen to update before I check it.",
      },
      {
        id: "vif",
        tag: "v-if và v-show",
        q: "What is the difference between v-if and v-show? Does it affect testing?",
        vi: "v-if xóa khỏi DOM, v-show chỉ ẩn bằng CSS",
        say: [
          "v-if removes the element from the DOM.",
          "v-show keeps the element and hides it with display none.",
          "In both cases, the element is not visible.",
          "But with v-show, count is still 1. With v-if, count is 0.",
        ],
        end: "So to check it is hidden, I use isHidden, not the count.",
        code: "assertThat(locator).isHidden();   // đúng cho cả v-if và v-show\nassertThat(locator).hasCount(0);  // chỉ đúng với v-if",
      },
      {
        id: "devtools",
        tag: "DevTools",
        hot: true,
        q: "How do you use browser DevTools?",
        vi: "Elements · Console · Network · Application",
        say: [
          "In Elements, I check HTML and CSS and find locators.",
          "In Console, I look for JavaScript errors.",
          "In Network, I check the request, the status code and the response.",
          "In Application, I check cookies and local storage.",
          "If a button does nothing, I check if it is enabled, then the console and the request.",
        ],
        end: "This helps me know if a bug is front-end or back-end.",
      },
      {
        id: "spa",
        tag: "SPA và flaky",
        q: "Why can a single page application make tests flaky?",
        vi: "Trang không tải lại, dữ liệu về trễ",
        say: [
          "A single page application does not reload the whole page.",
          "The data comes later from the API, so elements appear late or change.",
          "I wait for a real condition, like an element or a response.",
          "I do not use a fixed sleep.",
          "A re-render can replace an element, so I use locators, not old element handles.",
        ],
        end: "Playwright auto-waiting and assertions help a lot.",
      },
      {
        id: "testid",
        tag: "data-testid",
        q: "What can developers do to make the page easier to test?",
        vi: "data-testid, label rõ ràng",
        say: [
          "They can add a data-testid to important elements.",
          "They can use clear labels and correct HTML tags.",
          "Then locators do not break when the style changes.",
        ],
        end: "I used to be a developer, so I can suggest this to the team.",
        code: "page.getByTestId(\"submit-button\").click();",
      },
      {
        id: "storage",
        tag: "Cookie · Storage",
        q: "What is the difference between cookies, localStorage and sessionStorage?",
        vi: "Gửi kèm request? Còn lại bao lâu?",
        say: [
          "Cookies are small, and the browser sends them to the server with requests.",
          "localStorage stays after you close the browser.",
          "sessionStorage is removed when you close the tab.",
          "In Playwright, storageState saves cookies and localStorage to reuse login.",
        ],
        end: "It does not save sessionStorage.",
      },
    ],
  },
  {
    id: "qawork",
    title: "Nghiệp vụ QA",
    items: [
      {
        id: "listcases",
        tag: "Test danh sách",
        hot: true,
        q: "How would you test a list page with search, filter and paging?",
        vi: "Tìm · Lọc · Sắp xếp · Phân trang · Rỗng",
        say: [
          "I check search with a full word, a part of a word and no result.",
          "I check each filter alone, then filters together.",
          "I check sorting by name, number and date.",
          "For paging, I check the first page, the last page and the total count.",
          "I also check the empty state and compare the data with the API.",
        ],
        end: "Filters and paging together often have bugs.",
        code: "25 đơn hàng, mỗi trang 10:\n  mở trang            → 10 dòng, tổng 25, có 3 trang\n  trang 3             → 5 dòng, nút Next bị khóa\n  đang ở trang 3, lọc → quay về trang 1\n  lọc không ra gì     → \"No data\"\n  sắp xếp theo giá    → 9, 10, 100 (không phải 10, 100, 9)",
      },
      {
        id: "cartcases",
        tag: "Test giỏ hàng",
        hot: true,
        q: "How would you test a shopping cart or checkout?",
        vi: "Thêm · Sửa · Xóa · Tính tiền · Thanh toán lỗi",
        say: [
          "I check adding, changing the quantity and removing items.",
          "I check that the total, discount and tax are calculated correctly.",
          "I check boundaries: zero, maximum stock and out of stock.",
          "I check the cart after refresh, logout and login.",
          "For checkout, I check payment success, failure and clicking Pay twice.",
        ],
        end: "Money and duplicate orders are the highest risk.",
        code: "Áo 100k, còn 5 cái:\n  thêm 2                 → total 200k\n  số lượng 0             → xóa khỏi giỏ hoặc báo lỗi (hỏi BA)\n  số lượng 6             → báo vượt tồn kho\n  mã giảm 10%            → 180k\n  mã hết hạn             → báo lỗi, total giữ nguyên\n  bấm Pay 2 lần          → chỉ 1 đơn, trừ tiền 1 lần",
      },
      {
        id: "uploadcases",
        tag: "Test upload file",
        q: "How would you test a file upload feature?",
        vi: "Loại file · Dung lượng · Tên file · Lỗi mạng",
        say: [
          "I upload a valid file and check that it can be opened or downloaded.",
          "I try wrong file types and a renamed file.",
          "I check size limits: empty, exactly the limit and over the limit.",
          "I try long names, special characters and the same file twice.",
          "I also check cancel and a lost network during upload.",
        ],
        end: "Checking the file type on the server is important for security.",
        code: "Cho phép: jpg, png, tối đa 5 MB\n  anh.png 1 MB       → thành công, xem được\n  tailieu.pdf        → báo sai loại file\n  virus.exe → .png   → server vẫn từ chối\n  0 KB               → báo lỗi\n  đúng 5 MB          → được\n  5.1 MB             → báo quá dung lượng",
      },
      {
        id: "retest",
        tag: "Retest vs Regression",
        hot: true,
        q: "What is the difference between retesting and regression testing?",
        vi: "Retest: bug đã sửa chưa · Regression: chỗ khác có hỏng không",
        say: [
          "Retesting checks that a fixed bug is really fixed.",
          "I run the same steps that failed before.",
          "Regression testing checks that the change did not break other features.",
          "I run test cases on related and important areas, and they are good to automate.",
        ],
        end: "Retest is for the bug. Regression is for the rest.",
        code: "Bug: nút Login không bấm được → dev sửa\nRetest:     bấm Login lại theo đúng bước cũ\nRegression: đăng ký, quên mật khẩu, logout còn chạy không",
      },
      {
        id: "types6",
        tag: "6 loại test",
        hot: true,
        q: "Explain functional, non-functional, retesting, regression, smoke and sanity testing.",
        vi: "Mỗi loại 1 câu + 1 ví dụ login",
        say: [
          "Functional testing checks what the system does.",
          "Non-functional testing checks how well it works, like speed and security.",
          "Retesting checks a fixed bug again.",
          "Regression testing checks that old features still work.",
          "Smoke testing is a quick check of the main functions of a new build.",
          "Sanity testing is a narrow check of one area after a small change.",
        ],
        end: "Smoke is broad and shallow. Sanity is narrow and deeper.",
        code: "Ví dụ với Login:\nFunctional      đúng mật khẩu → vào Dashboard\nNon-functional  đăng nhập dưới 2 giây, mật khẩu được mã hóa\nRetest          bug nút Login đã sửa → bấm lại\nRegression      đăng ký, logout vẫn chạy\nSmoke           build mới: mở app, login, vào trang chính\nSanity          vừa sửa quên mật khẩu → chỉ kiểm vùng đó",
      },
      {
        id: "prio",
        tag: "P1–P4 · S1–S4",
        hot: true,
        q: "What are priority P1 to P4 and severity S1 to S4?",
        vi: "S: hỏng nặng cỡ nào · P: sửa gấp cỡ nào",
        say: [
          "Severity is how badly the bug affects the system.",
          "S1 is critical, like a crash or data loss. S2 is major, a main function fails.",
          "S3 is minor, there is a workaround. S4 is cosmetic, like a typo.",
          "Priority is how soon we fix it. P1 is now, P2 is soon, P3 is normal, P4 is later.",
          "QA usually sets severity. The lead or product owner decides priority.",
        ],
        end: "The exact levels depend on the team.",
        code: "S1 P1  không ai đăng nhập được trên production\nS1 P3  app crash, nhưng chỉ ở trình duyệt rất cũ\nS4 P1  sai tên công ty ở trang chủ\nS4 P4  lệch 2px ở trang ít dùng",
      },
      {
        id: "sdlc",
        tag: "SDLC",
        hot: true,
        q: "What is SDLC?",
        vi: "Yêu cầu → Thiết kế → Code → Test → Triển khai → Bảo trì",
        say: [
          "SDLC means Software Development Life Cycle.",
          "The steps are requirement analysis, design, development, testing, deployment and maintenance.",
          "Common models are Waterfall, V-model and Agile.",
          "QA should join from the requirement step, not only at the testing step.",
        ],
        end: "STLC is the testing part inside SDLC.",
        code: "Requirement → Design → Development → Testing → Deployment → Maintenance\nAgile: lặp lại vòng này theo từng sprint 2 tuần",
      },
      {
        id: "form",
        tag: "Form bắt buộc / tùy chọn",
        hot: true,
        q: "A form has mandatory and optional fields, Submit and Cancel. What would you test?",
        vi: "Đủ → Chỉ bắt buộc → Thiếu từng ô → Sai dữ liệu → Gửi",
        say: [
          "First, I fill all fields with valid data and submit.",
          "Then only the mandatory fields. It should still succeed.",
          "Next, I leave each mandatory field empty, one at a time, and then all of them.",
          "I enter invalid data: wrong format, only spaces, too long and special characters, also in optional fields.",
          "I check error messages, double clicking Submit, and that the data is saved correctly.",
          "I’d cancel before and after editing, verify nothing is submitted and try both options if a discard prompt appears.",
        ],
        end: "Optional means it can be empty, but it still needs validation.",
        code: "Form: Name*, Email*, Phone (tùy chọn)\n1 đủ 3 ô đúng              → thành công\n2 chỉ Name + Email          → thành công\n3 thiếu Name                → lỗi ở Name\n4 thiếu Email               → lỗi ở Email\n5 trống hết                 → lỗi ở cả 2 ô bắt buộc\n6 Name = \"   \"              → coi như trống\n7 Email = an@test           → sai định dạng\n8 Phone = abc               → lỗi dù là ô tùy chọn\n9 Name dài hơn giới hạn 1 ký tự → bị chặn\n10 bấm Submit 2 lần         → chỉ tạo 1 bản ghi",
      },
      {
        id: "flow",
        tag: "Quy trình 1 feature",
        hot: true,
        q: "How would you test a new feature from start to end?",
        vi: "Đọc → Hỏi → Viết case → Chạy → Báo bug → Test lại → Hồi quy",
        say: [
          "First, I would read the user story, the acceptance criteria and the design.",
          "Then I would ask questions about anything unclear.",
          "Next, I would write test cases and prepare test data.",
          "When the build is ready, I would run a smoke test, then all test cases.",
          "I would log bugs, retest the fixes and run regression tests.",
        ],
        end: "Finally, I would report the result and the remaining risks.",
        code: "Đọc ticket  → Hỏi BA  → Viết test case  → Chuẩn bị data\n→ Smoke     → Chạy case (Pass / Fail / Blocked)\n→ Báo bug   → Retest  → Regression  → Báo cáo",
      },
      {
        id: "readreq",
        tag: "Đọc yêu cầu",
        hot: true,
        q: "You get a user story about login. What would you ask?",
        vi: "Hỏi những gì yêu cầu CHƯA nói",
        say: [
          "I would ask about the rules for email and password.",
          "What message appears when the login fails?",
          "Is the account locked after many wrong tries?",
          "Which browsers and devices do we support?",
        ],
        end: "I ask early, so we do not fix it late.",
        code: "User story (ví dụ):\n  Là người dùng, tôi đăng nhập bằng email + mật khẩu để vào Dashboard.\nAcceptance criteria:\n  1. Đúng email + mật khẩu → vào Dashboard\n  2. Sai → báo \"Invalid email or password\"\n  3. Sai 5 lần → khóa 15 phút\nChưa rõ, phải hỏi: mật khẩu tối thiểu mấy ký tự? email hoa/thường?",
      },
      {
        id: "logincases",
        tag: "Test trang Login",
        hot: true,
        q: "How would you test a login page?",
        vi: "Đúng → Sai → Để trống → Biên → Bảo mật → Giao diện",
        say: [
          "First, the positive case: a correct email and password.",
          "Then negative cases: wrong password, unknown email and empty fields.",
          "If the account locks after five failures, I would check attempts four, five and six.",
          "For security, the password is hidden and the error does not say which field is wrong.",
          "I would also check the UI, the Enter key and different browsers.",
        ],
        end: "So I cover positive, negative, boundary, security and UI.",
        code: "#  Dữ liệu                          Kết quả mong đợi\n1  an@test.com / Pass@123 (đúng)    vào Dashboard\n2  an@test.com / Pass@999           Invalid email or password\n3  xx@test.com / Pass@123           Invalid email or password (y hệt #2)\n4  để trống cả hai                  báo bắt buộc nhập, không gửi request\n5  an@test (thiếu .com)             báo email sai định dạng\n6  sai 4 lần rồi nhập đúng          vẫn vào được\n7  sai 5 lần rồi nhập đúng          bị khóa 15 phút",
      },
      {
        id: "casesample",
        tag: "Viết 1 test case",
        hot: true,
        q: "Can you give me an example of a test case?",
        vi: "ID · tiêu đề · điều kiện · bước · mong đợi",
        say: [
          "For example, the title is: Filter orders by status Paid.",
          "The precondition is that there are paid and unpaid orders.",
          "The steps are: open the order list, choose Paid in the status filter.",
          "The expected result is that only paid orders are shown, and the total is correct.",
        ],
        end: "Another person can run it and get the same result.",
        code: "ID:            TC_ORDER_005\nTitle:         Filter orders by status Paid\nPriority:      Medium\nPrecondition:  Có 3 đơn Paid và 2 đơn Unpaid\nSteps:         1. Mở trang Orders\n               2. Chọn Status = Paid\nExpected:      Hiện đúng 3 đơn Paid, tổng số = 3\nActual:        (điền khi chạy)\nStatus:        Pass / Fail / Blocked",
      },
      {
        id: "bugsample",
        tag: "Viết 1 bug",
        hot: true,
        q: "Can you give me an example of a bug report?",
        vi: "Tiêu đề = cái gì + ở đâu + khi nào",
        say: [
          "For example, the title is: Cart total is wrong after removing an item.",
          "I write the environment and the steps to reproduce.",
          "Expected: the total is updated. Actual: the total does not change.",
          "I set the severity to high and attach a video.",
        ],
        end: "A good report helps the developer fix it fast.",
        code: "Title:       [Cart] Total is not updated after removing an item\nEnvironment: staging, build 1.4.2, Chrome, Windows 11\nSteps:       1. Thêm áo (100k) và quần (200k) vào giỏ\n             2. Mở giỏ, xóa quần\nExpected:    Total = 100k\nActual:      Total vẫn 300k\nSeverity:    High      Priority: High\nEvidence:    video, log",
      },
      {
        id: "anyfeature",
        tag: "Mẹo: test cái gì cũng được",
        hot: true,
        q: "How would you test a search box (or any feature)?",
        vi: "Đúng · Sai · Trống · Biên · Quyền · Giao diện",
        say: [
          "I would start with a normal input that should work.",
          "Then wrong input, empty input and very long input.",
          "I would try special characters and spaces.",
          "I would check who can use it, and how it looks and responds.",
        ],
        end: "I use the same checklist for any feature.",
        code: "Ô tìm sản phẩm:\n  \"laptop\"        → ra danh sách laptop\n  \"  laptop  \"    → vẫn ra (cắt khoảng trắng)\n  \"LAPTOP\"        → ra như chữ thường\n  \"\"              → hiện tất cả hoặc nhắc nhập (hỏi BA)\n  \"zzzz\"          → \"No results\"\n  \"' OR 1=1 --\"   → không lỗi server, không lộ dữ liệu\n  500 ký tự       → không vỡ giao diện",
      },
      {
        id: "qaqc",
        tag: "QA vs QC",
        hot: true,
        q: "What is the difference between QA, QC and testing?",
        vi: "QA: phòng lỗi (quy trình) · QC: tìm lỗi (sản phẩm)",
        say: [
          "QA focuses on the process, to prevent bugs.",
          "QC checks the product, to find bugs.",
          "Testing is the main activity of QC.",
        ],
        end: "In short, QA prevents and QC detects.",
      },
      {
        id: "scenario",
        tag: "Scenario vs case",
        q: "What is the difference between a test scenario and a test case?",
        vi: "Scenario: test cái gì · Case: test thế nào",
        say: [
          "A test scenario says what to test, in one line.",
          "A test case says how to test it, with steps, data and expected result.",
          "One scenario can have many test cases.",
        ],
        end: "For example: verify login is a scenario; wrong password is a case.",
      },
      {
        id: "sanity",
        tag: "Smoke · Sanity · UAT",
        q: "What are smoke testing, sanity testing and UAT?",
        vi: "Smoke: rộng, nông · Sanity: hẹp, chỗ vừa sửa · UAT: khách nghiệm thu",
        say: [
          "Smoke testing checks the main functions of a new build, broad but not deep.",
          "Sanity testing checks one changed area after a fix.",
          "UAT is done by the customer or users, to accept the product.",
        ],
        end: "If smoke testing fails, I reject the build.",
      },
      {
        id: "stop",
        tag: "Khi nào dừng test",
        q: "When do you stop testing?",
        vi: "Đạt exit criteria, rủi ro còn lại chấp nhận được",
        say: [
          "I cannot test everything, so I use exit criteria.",
          "For example, all high priority cases are run.",
          "There are no open critical bugs.",
          "The team accepts the remaining risks.",
        ],
        end: "The decision is shared with the lead and the product owner.",
      },
    ],
  },
]
