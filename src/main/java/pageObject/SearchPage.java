package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;
import org.openqa.selenium.WebElement;

public class SearchPage {
    WebDriver driver;
    
    public SearchPage(WebDriver driver) {
    	this.driver = driver;
    }
    
    By destinationBox = By.xpath("//input[@placeholder='Search destinations']");
    By firstSuggetion = By.xpath("(//div[@role='option'])[1]");
    By searchButton = By.xpath("//button[contains(@data-testid, 'structured-search-input-search-button')]");
    By prices = By.xpath("//span[contains(text().'₹')]");
    By filterBtn = By.xpath("//button[contains(text(),'Filters')]");
    By minPrice = By.xpath("//input[@placeholder='Min price']");
    By maxPrice = By.xpath("//input[@placeholder='Max price']");
    By showResultsBtn =By.xpath("//button[contains(text(),'Show')]");
    
    
    public void enterDestination(String place) 
    {
    	driver.findElement(destinationBox).sendKeys(place);
    	driver.findElement(firstSuggetion).click();
    }
    
    public void clickSearch() {
    	driver.findElement(searchButton).click();
    }
    
    
    public void printTopFivePrices() throws InterruptedException {
    	  Thread.sleep(8000);
    	  
    	  List<WebElement> priceList = driver.findElements(prices);
    	  System.out.println("===== Top 5 Priices =====");
    	  for(int i=0; i<5 && i<priceList.size(); i++)
    	  {
    		  System.out.println(priceList.get(i).getText());
    	  }
    }
    		
    public void applyPriceFilter(String min, String max) {
    	driver.findElement(filterBtn).click();
    	driver.findElement(minPrice).click();
    	driver.findElement(minPrice).sendKeys(min);
    	driver.findElement(maxPrice).click();
    	driver.findElement(maxPrice).sendKeys(max);
    	driver.findElement(showResultsBtn).click();
    }
    
    public void verifyPriceRange(int min, int max) {
    	List<WebElement> priceList = driver.findElements(prices);
    	for(WebElement price : priceList) {
    		String priceText = price.getText().replace("₹", "").replace(",", "");
    		int priceValue = Integer.parseInt(priceText);
    		
    		if(priceValue >= min && priceValue <=max) {
    			System.out.println("Price within range: " + priceValue);
    		} else {
    			System.out.println("Price out of  range: " + priceValue);
    		}
    		
    	}
    }
    
}

