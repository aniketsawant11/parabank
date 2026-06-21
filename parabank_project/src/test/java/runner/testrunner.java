package runner;

import org.testng.annotations.DataProvider;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features", // path to your .feature files
		glue = { "stepDefinitions", "hooks" }, // include both step defs + hooks
		tags = "@Smoke", plugin = { "pretty", "html:target/cucumber-reports.html" }, monochrome = true)
public class testrunner extends AbstractTestNGCucumberTests {
	@Override
	@DataProvider(parallel = false)
	public Object[][] scenarios() {
		return super.scenarios();
	}
}
