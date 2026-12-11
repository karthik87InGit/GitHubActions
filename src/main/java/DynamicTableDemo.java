import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DynamicTableDemo {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium()
                    .launch(new BrowserType.LaunchOptions().setHeadless(false));

            Page page = browser.newPage();
            page.navigate("http://www.uitestingplayground.com/dynamictable");

            Locator table = page.getByRole(AriaRole.TABLE);

            // Find the CPU column's position for this page load.
            Locator headers = table.getByRole(AriaRole.COLUMNHEADER);
            headers.getByText("CPU", new Locator.GetByTextOptions().setExact(true))
                    .waitFor();

            List<String> headerNames = headers.allTextContents()
                    .stream()
                    .map(String::strip)
                    .toList();

            int cpuColumn = headerNames.indexOf("CPU");
            if (cpuColumn < 0) {
                throw new AssertionError("CPU column missing. Headers: " + headerNames);
            }

            // Find the row containing a cell whose text is exactly Chrome.
            Locator chromeRow = table.getByRole(AriaRole.ROW)
                    .filter(new Locator.FilterOptions().setHas(
                            page.getByRole(AriaRole.CELL,
                                    new Page.GetByRoleOptions()
                                            .setName("Chrome")
                                            .setExact(true))
                    ));

            String cpuValue = chromeRow.getByRole(AriaRole.CELL)
                    .nth(cpuColumn)
                    .innerText()
                    .strip();

            Locator summary = page.getByText("Chrome CPU:");
            assertThat(summary).hasText("Chrome CPU: " + cpuValue);

            System.out.printf(
                    "PASS: Chrome CPU is %s in table column %d and matches the yellow label.%n",
                    cpuValue, cpuColumn + 1
            );
        }
    }
}