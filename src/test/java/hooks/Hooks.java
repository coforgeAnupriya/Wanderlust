package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

public class Hooks {
    
	public static WebDriver driver;
	
	@Before
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.airbnb.com/");
	}
	
	@After
	public void tearDown(Scenario scenario) {
		 if (scenario.isFailed()) {
			  byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			  
			  Allure.getLifecycle().addAttachment("Failed Screenshot", "image/png","png", screenshot);
		 }
		driver.quit();
	}
}
