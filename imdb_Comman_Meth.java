package Comman_Methods;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class imdb_Comman_Meth {
	
WebDriver driver;
	
	//Browser launch
	public WebDriver launchChrome() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\OneDrive\\Documents\\Onedrive Data\\Desktop\\Automation\\SeleniumAutomation\\lib\\chromedriver-win64\\chromedriver.exe" );
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		options.addArguments("--disable-extensions");
		options.addArguments("--start-maximized");
		 driver = new ChromeDriver(options);

		Thread.sleep(4000);
		return driver;}
	
	//Application Launch
	public void launchApplication(WebDriver driver) throws Exception
	{
		driver.get("https://www.imdb.com/");
		Thread.sleep(2000);
	}



}
