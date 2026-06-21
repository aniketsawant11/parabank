package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class core_link_checkSteps {
	 WebDriver driver = Hooks.driver;

	    @Given("user is logged into CoreLink")
	    public void user_is_logged_into_CoreLink() throws InterruptedException {
	    	
	        driver.get("https://parabank.parasoft.com/parabank/index.htm");
	        driver.findElement(By.name("username")).sendKeys("aniket_1234");
	        driver.findElement(By.name("password")).sendKeys("123");
	        driver.findElement(By.cssSelector("input[value='Log In']")).click();
	        Thread.sleep(2000);
	        Assert.assertTrue(driver.getPageSource().contains("Accounts Overview"));
	    }

	    @When("user clicks on Open New Account")
	    public void click_open_new_account() throws InterruptedException {
	        driver.findElement(By.linkText("Open New Account")).click();
	        Thread.sleep(2000);
	    }

	    @Then("the Open New Account page should load")
	    public void verify_open_new_account_page() throws InterruptedException {
	    	   Thread.sleep(2000);
	        Assert.assertTrue(driver.getPageSource().contains("Open New Account"));
	    }

	    @When("user clicks on Accounts Overview")
	    public void click_accounts_overview() throws InterruptedException {
	    	   Thread.sleep(2000);
	        driver.findElement(By.linkText("Accounts Overview")).click();
	    }

	    @Then("the Accounts Overview page should load")
	    public void verify_accounts_overview_page() throws InterruptedException {
	    	   Thread.sleep(2000);
	        Assert.assertTrue(driver.getPageSource().contains("Accounts Overview"));
	    }

	    @When("user clicks on Transfer Funds")
	    public void click_transfer_funds() throws InterruptedException {
	    	   Thread.sleep(2000);
	        driver.findElement(By.linkText("Transfer Funds")).click();
	    }

	    @Then("the Transfer Funds page should load")
	    public void verify_transfer_funds_page() throws InterruptedException {
	    	   Thread.sleep(2000);
	        Assert.assertTrue(driver.getPageSource().contains("Transfer Funds"));
	    }
}
