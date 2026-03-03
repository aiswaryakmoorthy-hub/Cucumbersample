package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		
		features="src\\test\\resources\\taggedfeatures\\Tasks.feature" ,// for individual feature run include file name as well eg "src\\test\\resources\\features\\item.feature",
		
		glue= {"stepDefs"},
		
		dryRun =false , //By default dry run will be false in that case even if no step implementation there for one step ,then also all files will run and in the end will show error .if its true ,initially itself will get error before execution of each step
		
		plugin= {"pretty",
				"html:test-output/report/HTMLReport.html",
				//"json:test-output/report/JsonReport.json",
				//"rerun:test-output/failedScenarios.txt",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
		
		
		//tags="@SmokeTest"
		//tags="@SmokeTest or @RegressionTest"
		//tags= "@SmokeTest and @RegressionTest"
		//tags="not @SmokeTest"
		//tags="@PhaseOne"
		//tags="@PhaseOne and @SmokeTest"
		//tags="@PhaseOne and @SmokeTest or @PhaseTwo and @SmokeTest"
		//tags="@PhaseOne and not @SmokeTest or @PhaseTwo and @SmokeTest"
				
		
		
		)


public class CRMRunner extends AbstractTestNGCucumberTests {

}
