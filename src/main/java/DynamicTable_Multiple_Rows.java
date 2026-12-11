import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DynamicTable_Multiple_Rows {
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


            for (String browserName : List.of("Chrome", "Firefox")) {
                Locator browserRow = table.getByRole(AriaRole.ROW)
                        .filter(new Locator.FilterOptions().setHas(
                                page.getByRole(AriaRole.CELL,
                                        new Page.GetByRoleOptions()
                                                .setName(browserName)
                                                .setExact(true))));

                String cpuValue = browserRow.getByRole(AriaRole.CELL)
                        .nth(cpuColumn)
                        .innerText()
                        .strip();

                System.out.println(browserName + " CPU: " + cpuValue);

                if (browserName.equals("Chrome")) {
                    assertThat(page.getByText("Chrome CPU:"))
                            .hasText("Chrome CPU: " + cpuValue);
                }
            }
        }
    }}