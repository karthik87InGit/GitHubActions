import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DynamicTable_More_Cols_Rows {


    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium()
                    .launch(new BrowserType.LaunchOptions().setHeadless(false));

            Page page = browser.newPage();
            page.navigate("http://www.uitestingplayground.com/dynamictable");
            Locator table = page.getByRole(AriaRole.TABLE);
            Locator headers = table.getByRole(AriaRole.COLUMNHEADER);
            List<String> headerNames = headers.allTextContents()
                    .stream()
                    .map(String::strip)
                    .toList();

            List<String> metrics = List.of("Memory", "Network", "CPU");
            List<Integer> metricColumns = metrics.stream()
                    .map(metric -> {
                        int column = headerNames.indexOf(metric);
                        if (column < 0) {
                            throw new AssertionError("Column missing: " + metric);
                        }
                        return column;
                    })
                    .toList();

            for (String browserName : List.of("Chrome", "Firefox")) {
                Locator browserRow = table.getByRole(AriaRole.ROW)
                        .filter(new Locator.FilterOptions().setHas(
                                page.getByRole(AriaRole.CELL,
                                        new Page.GetByRoleOptions()
                                                .setName(browserName)
                                                .setExact(true))));

                Locator cells = browserRow.getByRole(AriaRole.CELL);
                for (int i = 0; i < metrics.size(); i++) {
                    String metric = metrics.get(i);
                    int column = metricColumns.get(i);
                    String value = cells.nth(column).innerText().strip();
                    System.out.printf("%s %s: %s%n", browserName, metric, value);

                    if (browserName.equals("Chrome") && metric.equals("CPU")) {
                        assertThat(page.getByText("Chrome CPU:"))
                                .hasText("Chrome CPU: " + value);
                    }
                }
            }
        }
    }}