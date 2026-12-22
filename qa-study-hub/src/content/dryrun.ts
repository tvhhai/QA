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

export const rescue: [string, string][] = [
  ['Could you please repeat the question?', 'Nhờ hỏi lại'],
  ['Could you please clarify what you mean?', 'Chưa hiểu ý'],
  ['Could you speak a little more slowly, please?', 'Nói chậm lại'],
  ['Let me think for a few seconds.', 'Xin vài giây'],
  ['Do you mean the action timeout or the assertion timeout?', 'Hỏi lại cho rõ'],
  ['I have not used it in a real project, but I understand the idea.', 'Chưa làm thật'],
  ['I am not sure, but I would check the official documentation first.', 'Không biết'],
  ['Sorry, my English is not very good. Let me say it in a simple way.', 'Xin nói đơn giản'],
  ['That is my answer. Thank you.', 'Kết thúc'],
]

export const groups: ScriptGroup[] = [
  {
    id: 'intro',
    title: 'Mở đầu',
    items: [
      {
        id: 'self',
        tag: 'Giới thiệu',
        hot: true,
        q: 'Can you introduce yourself?',
        vi: 'Giới thiệu bản thân (chỗ [..] tự điền trước)',
        say: [
          'My name is Hai. I am a QA engineer with [..] years of experience.',
          'I do manual testing: test cases, bug reports, regression testing.',
          'I am learning automation with Java and Playwright.',
          'I have practiced with TestNG, Page Object Model, API testing and Allure report.',
          'I work with Jira in an Agile team.',
        ],
        end: 'I want to join the project and grow in automation testing.',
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
        tag: 'Text + màu',
        hot: true,
        q: 'How do you get the text of the "Click me" button and verify its color is blue?',
        vi: 'Lấy chữ và kiểm màu nền. demoqa hiện là rgb(13, 110, 253)',
        say: [
          'I get the text with textContent or innerText.',
          'Color is a CSS property, so I verify it with assertThat hasCSS.',
          'The browser returns the color in RGB format. I check the real value in DevTools first.',
        ],
        end: 'On demoqa, the blue background is rgb(13, 110, 253).',
        code: `Locator button = page.locator("#alertButton");
String text = button.innerText();          // "Click me"
assertThat(button).hasCSS("background-color", "rgb(13, 110, 253)");
// text color would be: hasCSS("color", "rgb(255, 255, 255)")`,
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
          'Before an action, Playwright checks that the element is visible, stable, enabled and can receive events.',
          'For fill, it also checks that the element is editable.',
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
        tag: 'TestNG',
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
        ],
        end: 'I think about the value and the maintenance cost.',
      },
      {
        id: 'ai',
        tag: 'AI',
        hot: true,
        q: 'How have you used AI to support manual and automation testing?',
        vi: 'AI hỗ trợ, mình vẫn review',
        say: [
          'In manual testing, I use AI to suggest test cases and edge cases from the requirements, and to write clear bug reports.',
          'In automation, I use AI to explain errors, review my code and suggest locators.',
          'I always review and run the result myself.',
          'I do not share private project data with AI tools.',
        ],
        end: 'AI saves time, but I am responsible for the quality.',
      },
    ],
  },
  {
    id: 'api',
    title: 'API',
    items: [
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
          'For example, a wrong company logo is low severity but high priority.',
        ],
        end: 'QA usually sets severity. The PO often decides priority.',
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
]
