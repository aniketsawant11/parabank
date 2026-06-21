package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginSteps {
	 WebDriver driver = Hooks.getDriver();

	    @Given("user is on the ParaBank login page")
	    public void login_page() {
	        
	        driver.get("https://parabank.parasoft.com/parabank/index.htm");
	    }

	    @When("user enters valid username and password")
	    public void enter_credentials() {
	        driver.findElement(By.name("username")).sendKeys("aniket_1234");
	        driver.findElement(By.name("password")).sendKeys("123");
	    }

	    @When("clicks Login")
	    public void click_login() throws InterruptedException {
	    	Thread.sleep(3000);
	        driver.findElement(By.cssSelector("input[value='Log In']")).click();
	    }

	    @Then("user should be redirected to Accounts Overview page")
	    public void verify_accounts_overview() throws InterruptedException {
	    	Thread.sleep(3000);
	        Assert.assertTrue(driver.getPageSource().contains("Accounts Overview"));
	    }
}
