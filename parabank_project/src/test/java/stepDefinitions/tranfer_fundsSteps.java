package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import hooks.Hooks;

public class tranfer_fundsSteps {
	WebDriver driver = Hooks.getDriver();
	
	@Given("user logging with username {string} and password {string}")
	public void user_logging_with_username_and_password(String username, String password) {
		
		 driver.get("https://parabank.parasoft.com/parabank/index.htm");
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		driver.findElement(By.cssSelector("input[value='Log In']")).click();
	}

	@When("user navigates to Transfer Funds page")
	public void navigate_transfer_page() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.linkText("Transfer Funds")).click();
	}

	@Then("enters transfer amount {string}")
	public void enters_transfer_amount(String amount) {
		driver.findElement(By.id("amount")).sendKeys(amount);
	}

	@And("selects From account and To account")
	public void select_accounts() {
	    Select fromDropdown = new Select(driver.findElement(By.id("fromAccountId")));
	    Select toDropdown = new Select(driver.findElement(By.id("toAccountId")));

	    // Pick first option for From account
	    fromDropdown.selectByIndex(0);

	    // Pick second option for To account (ensure there are at least 2 accounts)
	    if (toDropdown.getOptions().size() > 1) {
	        toDropdown.selectByIndex(1);
	    } else {
	        toDropdown.selectByIndex(0); // fallback if only one account exists
	    }
	}

	@Then("submits the transfer")
	public void submit_transfer() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[value='Transfer']")).click();
	}

	@And("balances of both accounts should update instantly")
	public void verify_balances() {
		Assert.assertTrue(driver.getPageSource().contains("Transfer Complete"), "Transfer confirmation not displayed");

	}
}
