package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Bill_paymentsteps {
	 WebDriver driver = Hooks.getDriver();  // ✅ safe access

	    @Given("user is logged into ParaBank")
	    public void user_is_logged_into_parabank() {
	        driver.get("https://parabank.parasoft.com/parabank/index.htm");
	        driver.findElement(By.name("username")).sendKeys("aniket_1234");
	        driver.findElement(By.name("password")).sendKeys("123");
	        driver.findElement(By.cssSelector("input[value='Log In']")).click();
	    }

	    @When("user navigates to Bill Pay page")
	    public void user_navigates_to_bill_pay_page() throws InterruptedException {
	    	Thread.sleep(1000);
	        driver.findElement(By.linkText("Bill Pay")).click();
	    }

	    @When("enters payee details with name {string}, address {string}, city {string},state {string},zipcode {string},phone {string},account number {string}")
	    public void enters_payee_details(String name, String address,String city,String state,String zipcode,String phone, String accountNumber ) {
	        driver.findElement(By.name("payee.name")).sendKeys(name);
	        driver.findElement(By.name("payee.address.street")).sendKeys(address);
	        driver.findElement(By.name("payee.address.city")).sendKeys(city); 
	        driver.findElement(By.name("payee.address.state")).sendKeys(state); 
	        driver.findElement(By.name("payee.address.zipCode")).sendKeys(zipcode); 
	        driver.findElement(By.name("payee.phoneNumber")).sendKeys(phone);
	        driver.findElement(By.name("payee.accountNumber")).sendKeys(accountNumber);
	        driver.findElement(By.name("verifyAccount")).sendKeys(accountNumber);
	        
	    }

	    @When("enters amount {string}")
	    public void enters_amount(String amount) {
	        driver.findElement(By.name("amount")).sendKeys(amount);
	    }

	    @When("submits the payment")
	    public void submits_the_payment() throws InterruptedException {
	    	Thread.sleep(2000);
	        driver.findElement(By.cssSelector("input[value='Send Payment']")).click();
	        Thread.sleep(2000);
	    }

	    @Then("a confirmation message should be displayed")
	    public void confirmation_message_should_be_displayed() {
	    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    	    WebElement confirmation = wait.until(
	    	        ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Bill Payment Complete')]"))
	    	    );
	    	    Assert.assertTrue(confirmation.isDisplayed(), "Bill payment confirmation not displayed");
	    }

	    @And("the transaction should appear in account history")
	    public void transaction_should_appear_in_account_history() {
	        driver.findElement(By.linkText("Accounts Overview")).click();
	        // Add assertion logic to verify transaction entry
	    }
}
