package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import hooks.Hooks;




import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class HomepageSteps {
	 WebDriver driver = Hooks.getDriver();

	    @Given("user navigates to ParaBank home page")
	    public void homepage_loads() {
	    
	        driver.get("https://parabank.parasoft.com/parabank/index.htm");
	    }

	    @Then("the Login portal should be displayed")
	    public void verify_login_portal() {
	        Assert.assertTrue(driver.getPageSource().contains("Customer Login"));
	    }

	    @Then("the top navigation bar should be visible")
	    public void verify_navbar() {
	        Assert.assertTrue(driver.findElement(By.id("topPanel")).isDisplayed());
	    }
}
