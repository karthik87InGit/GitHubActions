package org.example.qa.utilities;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class BrowserSession implements AutoCloseable {
    private static final Logger LOG = LogManager.getLogger(BrowserSession.class);
    private Playwright playwright;
    private BrowserContext context;
    private Page page;

    public void start() {
        String headless = FrameworkConfig.getRequired("ui.headless");
        if (!"true".equalsIgnoreCase(headless) && !"false".equalsIgnoreCase(headless)) {
            throw new IllegalArgumentException("ui.headless must be true or false");
        }
        playwright = Playwright.create();
        context = playwright.chromium()
                .launch(new BrowserType.LaunchOptions().setHeadless(Boolean.parseBoolean(headless)))
                .newContext();
        page = context.newPage();
        LOG.info("Browser loaded (Chromium, headless={})", headless);
    }

    public Page page() {
        return page;
    }

    @Override
    public void close() {
        try {
            if (context != null) {
                context.close();
            }
        } finally {
            if (playwright != null) {
                playwright.close();
            }
        }
    }
}
