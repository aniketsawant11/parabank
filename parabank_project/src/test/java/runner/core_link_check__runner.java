package runner;



import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(
	    features = "src/test/resources/features/core_link_check.feature",
	    glue = {"stepDefinitions", "hooks"},
	    plugin = {"pretty", "html:target/cucumber-reports.html",
	            "json:target/cucumber.json","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
	    monochrome = true
	)
public class core_link_check__runner extends AbstractTestNGCucumberTests  {
	@Override
	@DataProvider(parallel = false)
	public Object[][] scenarios() {
		return super.scenarios();
}}
