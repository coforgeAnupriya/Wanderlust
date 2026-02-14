package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		 features = "src/test/resources/features",
		 glue = {"stepDefinations","hooks"} ,
		 plugin = {
				 "pretty",
				 
	     "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" },			 
		 monochrome = true ,
		 tags="@search"
  )


public class TestRunner  extends AbstractTestNGCucumberTests{

}
