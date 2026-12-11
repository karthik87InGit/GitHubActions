package org.example.qa.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "classpath:features",
        glue = "org.example.qa.glue",
        plugin = {"summary", "html:target/cucumber.html"},
        publish = false
)
public final class DynamicTableTest extends AbstractTestNGCucumberTests {
}
