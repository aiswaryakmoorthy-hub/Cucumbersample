package stepDefs;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepdefs {
	
WebDriver driver;	



@Given("User is on login page")
public void user_is_on_login_page() {
	

	
	
	 Map<String, Object> prefs = new HashMap ();
	  
	  //Disable save password pop up 
	  
	  prefs.put("credentials_enable_service", false);
	  prefs.put("profile.password_manager_enabled",false);
	  
	  //Disable change pwd pop up related to data breach
	  prefs.put("profile.password_manager_leak_detection",false);
	  
	  //Create Chromeoptions object 
	  ChromeOptions options =new ChromeOptions();
	  options.setExperimentalOption("prefs",prefs);
	  
	   driver=new ChromeDriver(options);
	  
	  driver.manage().window().maximize();
	driver.get("https://www.saucedemo.com/");
	
}

//@When("User enters credentials")
//public void user_enters_credentials() {
	
	//WebElement uName =driver.findElement(By.id("user-name"));
	//uName.sendKeys("standard_user");
	//WebElement pwd =driver.findElement(By.id("password"));
	//pwd.sendKeys("secret_sauce");
	//WebElement btnLogin =driver.findElement(By.id("login-button"));
	//btnLogin.click();

//}



//@When("User enters {string} and {string}")
//public void user_enters_and(String string1, String string2) {
   
	//WebElement uName =driver.findElement(By.id("user-name"));
	//uName.sendKeys(string1);
	//WebElement pwd =driver.findElement(By.id("password"));
	//pwd.sendKeys(string2);
	//WebElement btnLogin =driver.findElement(By.id("login-button"));
	//btnLogin.click();

	
//}


//@Given("User enters credentials")
//public void user_enters_credentials(DataTable dataTable) {
	
	
	//List<List<String>> users =dataTable.asLists();
	
	//String struser= users.get(0).get(0);
	//String strpwd=users.get(0).get(1);
	
	
	//WebElement uName =driver.findElement(By.id("user-name"));
	//uName.sendKeys(struser);
	
	
	//WebElement pwd =driver.findElement(By.id("password"));
	//pwd.sendKeys(strpwd);
	
	//WebElement btnLogin =driver.findElement(By.id("login-button"));
	//btnLogin.click();
	
	
	
//}

	@Given("User enters credentials")
	public void user_enters_credentials(DataTable dataTable) {
		
		
		List<Map<String,String>> users =dataTable.asMaps();
		
		String struser= users.get(0).get("Username");
		String strpwd=users.get(0).get("Password");
		
		
		WebElement uName =driver.findElement(By.id("user-name"));
		uName.sendKeys(struser);
		
		
		WebElement pwd =driver.findElement(By.id("password"));
		pwd.sendKeys(strpwd);
		
		WebElement btnLogin =driver.findElement(By.id("login-button"));
		btnLogin.click();
		
		
		
	}



@Given ("User adds item")
public void user_adds_item(DataTable dataTable) {
	List<Map<String,String>> items =dataTable.asMaps();
	String itemName=items.get(0).get("itemname");
	String itemxpath="//div[contains(text(), '"+itemName+"')]";
	WebElement itemElem=driver.findElement(By.xpath(itemxpath));
	itemElem.click();
	driver.findElement(By.id("add-to-cart")).click();
	
}

//@When("User adds item")
//public void user_adds_item(DataTable dataTable) {
	
	 
	
//	List<List<String>>items =dataTable.asLists();
//	String itemName=items.get(0).get(0);
//	String itemxpath="//div[contains(text(), '"+itemName+"')]";
//	WebElement itemElem=driver.findElement(By.xpath(itemxpath));
//	itemElem.click();
//	driver.findElement(By.id("add-to-cart")).click();
//}




@Then("Should display list page")
public void should_display_list_page() {
	
	WebElement header=driver.findElement(By.cssSelector("span.title"));
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));//self
	wait.until(ExpectedConditions.visibilityOf(header));//self
	
	Assert.assertTrue(header.isDisplayed());
	//Assert.assertFalse(header.isDisplayed());
   
}



@When("User enters invalid credentials")
public void user_enters_invalid_credentials() {
	WebElement uName =driver.findElement(By.id("user-name"));
	uName.sendKeys("standard");
	WebElement pwd =driver.findElement(By.id("password"));
	pwd.sendKeys("secret");
	WebElement btnLogin =driver.findElement(By.id("login-button"));
	btnLogin.click();

	
    }


@When("User enters invalid values {string} and {string}")
public void user_enters_invalid_values_and(String string1, String string2) 
{
	WebElement uName =driver.findElement(By.id("user-name"));
	uName.sendKeys(string1);
	WebElement pwd =driver.findElement(By.id("password"));
	pwd.sendKeys(string2);
	WebElement btnLogin =driver.findElement(By.id("login-button"));
	btnLogin.click();
}


@Then("Should display error message")
public void should_display_error_message() {
   
	WebElement errormessage=driver.findElement(By.cssSelector("div.error-message-container.error"));
	Assert.assertTrue(errormessage.isDisplayed());
}



//@Then("User adds item")
//public void user_adds_item() {
	
	//WebElement item1=driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
	//item1.click();
	
    
//}



@Then("item should be added to cart")
public void item_should_be_added_to_cart() {
	driver.findElement(By.cssSelector("a.shopping_cart_link")).click();
	
WebElement items= driver.findElement(By.cssSelector("div.cart_item_label"));
	Assert.assertTrue(items.isDisplayed());
//Assert.assertFalse(items.isDisplayed());
	
   
}



@After

public void attachScreen(Scenario scenario) {
	if(scenario.isFailed()) {
		
		TakesScreenshot screen=(TakesScreenshot) driver ;
		byte[] img =screen.getScreenshotAs(OutputType.BYTES);
		scenario.attach(img, "image/png", "FailedScenarioimg");
		
		
		
	}
	
	
	
}


}
