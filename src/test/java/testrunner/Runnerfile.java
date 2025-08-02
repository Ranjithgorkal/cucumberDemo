package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions (
		features= {"C:\\Users\\SURYA\\Downloads\\CucumberDemo\\AllFeaturesfiles\\facebooklogin.feature"},
		glue= {"stepdefinition"}
		
		)
public class Runnerfile extends AbstractTestNGCucumberTests{

}
