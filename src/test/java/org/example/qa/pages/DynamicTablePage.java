package org.example.qa.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitUntilState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.qa.utilities.AccessibleTable;
import org.example.qa.utilities.FrameworkConfig;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class DynamicTablePage {
    private static final Logger LOG = LogManager.getLogger(DynamicTablePage.class);
    private final Page page;
    private final AccessibleTable table;

    public DynamicTablePage(Page page) {
        this.page = page;
        this.table = new AccessibleTable(page, page.getByRole(AriaRole.TABLE));
    }

    public void open() {
        String baseUrl = FrameworkConfig.getRequired("ui.baseUrl");
        Response response = page.navigate(baseUrl.replaceFirst("/$", "") + "/dynamictable",
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
        if (response != null && !response.ok()) {
            throw new AssertionError("Dynamic table returned HTTP " + response.status());
        }
        LOG.info("URL loaded: {}", page.url());
    }

    public void verifyChromeCpuSummary() {
        String cpu = table.cellText("Chrome", "CPU");
        if (!cpu.matches("\\d+(?:\\.\\d+)?%")) {
            throw new AssertionError("Expected Chrome CPU to be a percentage, got: " + cpu);
        }
        LOG.info("Chrome CPU value from the table: {}", cpu);
        assertThat(page.getByText("Chrome CPU:")).hasText("Chrome CPU: " + cpu);
    }
}
