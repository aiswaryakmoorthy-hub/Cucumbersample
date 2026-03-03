package stepDefs;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class CRMStepDef {
	
	//@Before("@SmokeTest")
	
	//@Before(order=1)//ordering hooks
	@Before(value="@SmokeTest",order=1)//ordering tagged hooks 
	//public void readPropertyFile() 
	public void readSmokeTestfile()
	
	{
		
		System.out.println("Reading from smoke test  file");
	}
	
	
	//@Before(order=2)
	
	@Before(value="@SmokeTest",order=2)
	
	public static void initBrowChrome() {
		
		System.out.println("Initialize Chromeeee..");
	}
	
	
	//@Before(order=3)//ordering hooks
	@Before (value="@SmokeTest",order=3)//ordering tagged hooks 
	
	//public void initDB() 
	public void initSmokeDB()
	
	{
		
		System.out.println("init Smoke DB...");
	}
	
	
	//@Before("@RegressionTest")
	

	@Before(value="@RegressionTest",order=1)
	
	public static void readRegTestfile()
	
	
	{
		System.out.println("Read Reg test file..");
		
	}
	
	
	
	@Before(value="@RegressionTest",order=2)
	
	public static void initiBrowEdge()
	
	
	{
		System.out.println("Initialize Edge..");
		
	}
	
@Before (value="@RegressionTest",order=3)
	
	//public void initDB() 
	public void initRegressionDB()
	
	{
		
		System.out.println("init Reg DB...");
	}
		
	


@Given("User is logged in")
public void user_is_logged_in() {
  System.out.println("user is logged in");
}

@When("User creates a new Task")
public void user_creates_a_new_task() {
	System.out.println("created task");
}


@When("User views task details")
public void user_views_task_details() {
	System.out.println("viewed task");
}



@When("User deletes task")
public void user_deletes_task() {
	System.out.println("delete task");
}


@When("User creates a new contact")
public void user_creates_a_new_contact() {
   System.out.println("create contact");
}


@When("User views contact details")
public void user_views_contact_details() {
	System.out.println("view contact");
}

	

@When("User deletes contact")
public void user_deletes_contact() {
	System.out.println("delete contact");
}

	
	

}

