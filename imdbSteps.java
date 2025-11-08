package Step_Definitions;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import Comman_Methods.imdb_Comman_Meth;
import Repositories.imdb_repo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class imdbSteps {
	WebDriver driver;
	imdb_repo ir;
	imdb_Comman_Meth cm;
	 
	
	File file;
	FileInputStream fis;
	Properties fp;
	String filepath="C:\\resources\\imdb.properties";
	
	@Given("user is on the login page")
	public void user_is_on_the_login_page() throws Exception {
		//Property File Setup 
		file=new File(filepath);
		  fis=new FileInputStream(file);
		  fp=new Properties();
		  fp.load(fis);
		  
		  //Repo and Methods Setup
		  cm=new imdb_Comman_Meth();
		  driver=cm.launchChrome();
		  ir=new imdb_repo(driver);
		  
		  //Go to the Login Page
		 cm.launchApplication(driver);
		  //driver.get("https://www.imdb.com/");
		  ir.loginbutton.click();
		  Thread.sleep(3000);
		  ir.existingaccountOption.click();
		  Thread.sleep(3000);
		  ir.loginwithamazon.click();
		  Thread.sleep(3000);
		  
	    
	    
	}

	@When("user enters valid username and password")
	public void user_enters_valid_username_and_password() {
		//Login Credentials 
		System.out.println(ir.username.isDisplayed());
		ir.username.sendKeys(fp.getProperty("unam"));
		ir.continuebutton.click();
		ir.password.sendKeys(fp.getProperty("pass"));
	  
	   
	}

	@When("clicks on the login button")
	public void clicks_on_the_login_button() {
		  ir.signinbutton.click();
	    }

	@Then("user should be redirected to the Homepage")
	public void user_should_be_redirected_to_the_Homepage() {
		//WebElement Verification 
		System.out.println("Login Successfull- true or false --> "+ ir.Title.isDisplayed());
		driver.close();
		
	  
	}

}
