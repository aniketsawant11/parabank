package hooks;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;




public class Hooks {
	


	
	
	    public static WebDriver driver;

	    @Before
	    public void setup() {
	        // If using WebDriverManager (recommended):
	        // WebDriverManager.chromedriver().setup();

	        driver = new ChromeDriver();
	        System.out.println("Launching browser...");
	        driver.manage().window().maximize();
	        System.out.println("Browser maximized...");
	    }

	    @After
	    public void teardown() {
	        System.out.println("Closing browser...");
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	    // Getter method for step definitions
	    public static WebDriver getDriver() {
	        return driver;
	    }
		}

