package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions( features="src/main/java/cucumber" , glue="Barath.StepDefinition", monochrome=true,plugin= {"html:target/cucumber.html"})
	public class TestNGTestRunner extends AbstractTestNGCucumberTests{
		
	}

