package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class logoutSteps {
	 WebDriver driver = Hooks.getDriver();

	    @When("user clicks on Log Out")
	    public void user_clicks_logout() throws InterruptedException {
	    	Thread.sleep(2000);
	    	driver.findElement(By.linkText("Log Out")).click();
	    }

	    @Then("user should be redirected to the home page")
	    public void verify_homepage() {
	    	
	    	 Assert.assertTrue(driver.findElement(By.id("loginPanel")).isDisplayed(),
                     "Login panel not visible after logout");
	    }

	    @Then("session should be terminated")
	    public void verify_session_terminated() {
	    	 Assert.assertFalse(driver.getPageSource().contains("Accounts Overview"),
                     "Session still active after logout");
	    }
}
