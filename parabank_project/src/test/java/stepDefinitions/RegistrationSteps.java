package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;

import org.testng.Assert;

import hooks.Hooks;

public class RegistrationSteps {
	WebDriver driver = Hooks.getDriver();

	@Given("user is on the ParaBank sign-up page")
	public void user_is_on_signup_page() {

		driver.get("https://parabank.parasoft.com/parabank/register.htm");
	}

	@When("user enters valid personal details including First Name, Last Name, Address, and SSN")
	public void user_enters_personal_details() {
		driver.findElement(By.id("customer.firstName")).sendKeys("abc");
		driver.findElement(By.id("customer.lastName")).sendKeys("def");
		driver.findElement(By.id("customer.address.street")).sendKeys("123 Main St");
		driver.findElement(By.id("customer.address.city")).sendKeys("thane");
		driver.findElement(By.id("customer.address.state")).sendKeys("maharashtra");
		driver.findElement(By.id("customer.address.zipCode")).sendKeys("400604");
		driver.findElement(By.id("customer.ssn")).sendKeys("123-45-6789");
		driver.findElement(By.id("customer.phoneNumber")).sendKeys("123456789");
	}

	@Then("creates a unique Username and Password")
	public void user_creates_credentials() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.id("customer.username")).sendKeys("abcdef");
		driver.findElement(By.id("customer.password")).sendKeys("123");
		driver.findElement(By.id("repeatedPassword")).sendKeys("123");
	}

	@Then("clicks on Register")
	public void user_clicks_register() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input[value='Register']")).click();
		
	}

	
	@And("success message should display")
	public void verify_account_creation() throws InterruptedException {
		Thread.sleep(3000);
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement accountTable = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"rightPanel\"]/p"))
	        );
	        Assert.assertTrue(accountTable.isDisplayed(), "Your account was created successfully. You are now logged in.");
	}
}
