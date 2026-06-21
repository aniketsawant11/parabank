package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class data_responseSteps {
    WebDriver driver = Hooks.getDriver();

    @Given("user is logg into ParaBank")
    public void user_is_logg_into_parabank() throws InterruptedException {
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.findElement(By.name("username")).sendKeys("aniket_1234");
        driver.findElement(By.name("password")).sendKeys("123");
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("input[value='Log In']")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getPageSource().contains("Accounts Overview"), "Login failed");
    }

    @When("user submits a loan request")
    public void submit_loan_request() throws InterruptedException {
    	Thread.sleep(2000);
        driver.findElement(By.linkText("Request Loan")).click();
        driver.findElement(By.id("amount")).sendKeys("1000");
        Thread.sleep(2000);
        driver.findElement(By.id("downPayment")).sendKeys("100");
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("input[value='Apply Now']")).click();
    }

    @Then("backend should respond with loan confirmation")
    public void verify_loan_response() {
        Assert.assertTrue(driver.getPageSource().contains("Loan Request Processed"), "Loan confirmation not displayed");
    }
    @Given("user is log into ParaBank")
    public void user_is_log_into_parabank() throws InterruptedException {
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.findElement(By.name("username")).sendKeys("aniket_1234");
        driver.findElement(By.name("password")).sendKeys("123");
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("input[value='Log In']")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getPageSource().contains("Accounts Overview"), "Login failed");
    }

    @When("user requests account balance")
    public void request_balance() throws InterruptedException {
    	Thread.sleep(2000);
        driver.findElement(By.linkText("Accounts Overview")).click();
    }

    @Then("backend should return correct balance to frontend")
    public void verify_balance() throws InterruptedException {
    	Thread.sleep(2000);
        Assert.assertTrue(driver.getPageSource().contains("Balance"), "Balance not displayed");
    }
}
