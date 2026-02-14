package stepDefinations;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.LoginPage;

public class LoginSteps {
   
	WebDriver driver;
    LoginPage login;
    
    @Given("User is on login page")
    public void user_is_on_login_page() {
        // Write code here that turns the phrase above into concrete actions
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.airbnb.com");
        login = new LoginPage(driver);
    }
    
    @When("User enters username and password")
    public void user_enters_username_and_password() {
        login.enterEmail("admin");
        login.enterPassword("admin123");
    }
    
    @When("User clicks on login button")
    public void user_clicks_on_login_button() {
        login.clickLogin();
    }
    
    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
       System.out.println("Login successful");
       driver.quit();
    }
    
}
