package utils;

import java.io.File;
import java.io.IOException;

import org.codehaus.plexus.util.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;;

public class ScreenshotUtil {
   
	public static void main(String[] args) throws InterruptedException, IOException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(3000);
		File src= driver.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,  new File("./screenshot.PNG"));
	}
}
