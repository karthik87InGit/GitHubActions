package org.example.qa.glue;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.example.qa.utilities.BrowserSession;

public final class BrowserHooks {
    private final BrowserSession browser;

    public BrowserHooks(BrowserSession browser) {
        this.browser = browser;
    }

    @Before
    public void startBrowser() {
        browser.start();
    }

    @After
    public void finishBrowser(Scenario scenario) {
        try (browser) {
            if (scenario.isFailed() && browser.page() != null && !browser.page().isClosed()) {
                try {
                    scenario.attach(browser.page().screenshot(), "image/png", "Browser on failure");
                } catch (RuntimeException exception) {
                    scenario.log("Screenshot unavailable: " + exception.getMessage());
                }
            }
        }
    }
}
