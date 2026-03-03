package runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		
		features="src\\test\\resources\\features\\item.feature" ,// for individual feature run include file name as well eg "src\\test\\resources\\features\\item.feature",
		
		glue= {"stepDefs"},
		
		dryRun =false , //By default dry run will be false in that case even if no step implementation there for one step ,then also all files will run and in the end will show error .if its true ,initially itself will get error before execution of each step
		
		plugin= {"pretty",
				"html:test-output/report/HTMLReport.html",
				//"json:test-output/report/JsonReport.json",
				//"rerun:test-output/failedScenarios.txt",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
				
		}
		
		)



public class SauceRunner  extends AbstractTestNGCucumberTests{
	
	@DataProvider(parallel=true)
	
	public Object[][] scenarios(){
		return super.scenarios();
		
	}
	
	
	}


