package stepDefinations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.SearchPage;

public class SearchSteps {
	WebDriver driver = Hooks.driver;
	SearchPage search;
    
	@Given("User is on Airbnb homepage")
	public void user_is_on_airbnb_homepage() throws InterruptedException {
	   driver.get("https://www.airbnb.com/");
	   Thread.sleep(7000);
	   search = new SearchPage(driver);
	}
	
	@When("User enters destination {string}")
	public void user_enters_destination(String place) throws InterruptedException {
		driver.findElement(By.xpath("//*[text()='Where']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='query']")).
		sendKeys("pune");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[text()='When']")).click();
		Thread.sleep(3000);
		driver.findElement
		(By.xpath("//*[@data-state--date-string='2026-03-08']")).click();
		Thread.sleep(3000);
		driver.findElement
		(By.xpath("//*[@data-state--date-string='2026-03-14']")).click();
		Thread.sleep(3000);
		
		//search.enterDestination(place);
	}
	
	@When("User selects checkin and checkout dates")
	public void user_selects_checkin_and_checkout_dates() {
	  
	}
	
	@When("User clicks on search button")
	public void user_clicks_on_search_button() {
	    search.clickSearch();
	   }
	
	
	@Then("User prints top {int} listing prices")
	public void user_prints_top_listing_prices(Integer int1) 
	
	 throws InterruptedException{
	    search.printTopFivePrices();
	}
}
