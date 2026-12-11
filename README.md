# Dynamic Web Table QA

The Cucumber scenario verifies that Chrome's CPU value in the dynamic table matches the page summary. It finds the row and column by name so randomized table positions and values can change between runs.

## Run in IntelliJ or PowerShell

Open the project root as a Maven project. Use JDK 17 or later and Maven on PATH. Run from the directory containing `pom.xml`.

```powershell
mvn.cmd -B exec:java "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.args=install chromium"
mvn.cmd -B test
```

The website base URL and headless mode defaults live in `src/test/resources/config/framework.properties`. To use another environment, change `ui.baseUrl` in that file or pass `-Dui.baseUrl=https://your-test-environment.example` for one run. To watch the browser, run `mvn.cmd -B "-Dui.headless=false" test`. Maven system properties take precedence over the file.

Run `mvn.cmd -B test` from this project root, or use IntelliJ's **Maven → Lifecycle → test**. Running one of the original Java `main()` methods skips the Cucumber runner and its report generation.

After a framework run, open `target/cucumber.html` in a browser. Maven also writes test XML to `target/surefire-reports/`. Log4j prints INFO messages after the Chromium page is created and after the dynamic table URL loads. It also saves those messages to `target/logs/automation.log`. Failed scenarios attach a screenshot to the Cucumber report when a page is available.

- `src/test/resources/features` defines the scenario.
- `src/test/java/org/example/qa/pages` owns page-specific locators and assertions.
- `src/test/java/org/example/qa/utilities` owns reusable browser setup and table lookup.
- `src/test/java/org/example/qa/glue` connects Cucumber steps and manages scenario setup and cleanup.
- `src/test/java/org/example/qa/runner` supplies the TestNG entry point for `mvn test`.

## Run in GitHub Actions

Commit the project to GitHub and open **Actions → Dynamic web table → Run workflow**. The workflow installs Chromium on a Linux runner, runs the Maven tests in headless mode regardless of the local setting, and uploads the generated reports and logs. The default scenario uses a public demo site, so site availability can affect the run.
