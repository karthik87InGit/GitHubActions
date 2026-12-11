package org.example.qa.glue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.example.qa.pages.DynamicTablePage;
import org.example.qa.utilities.BrowserSession;

public final class DynamicTableSteps {
    private final BrowserSession browser;
    private DynamicTablePage tablePage;

    public DynamicTableSteps(BrowserSession browser) {
        this.browser = browser;
    }

    @Given("I open the dynamic metrics table")
    public void openMetricsTable() {
        tablePage = new DynamicTablePage(browser.page());
        tablePage.open();
    }

    @Then("the Chrome CPU summary matches the Chrome row's CPU value")
    public void verifyChromeCpu() {
        tablePage.verifyChromeCpuSummary();
    }
}
