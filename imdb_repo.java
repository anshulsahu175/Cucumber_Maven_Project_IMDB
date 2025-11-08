package Repositories;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class imdb_repo {
WebDriver driver;
	
// Constructor
public imdb_repo(WebDriver driver) {
    this.driver = driver;
    PageFactory.initElements(driver, this); // Initialize all @FindBy elements
}

//Define web elements using @FindBy

@FindBy(xpath = "(//span[@class=\"ipc-btn__text\"])[6]")
public WebElement loginbutton;

@FindBy(xpath = "//span[text()=\"Sign in to an existing account\"]")
public WebElement existingaccountOption;

@FindBy(xpath = "(//div[@class=\"mt-xxs\"])[2]/a")
public WebElement loginwithamazon;

@FindBy(xpath = "//input[@id=\"ap_email\"]")
public WebElement username;

@FindBy(xpath = "//input[@aria-describedby=\"legalTextRow\"]")
public WebElement continuebutton;

@FindBy(xpath = "//input[@id=\"ap_password\"]")
public WebElement password;

@FindBy(xpath = "//input[@id=\"signInSubmit\"]")
public WebElement signinbutton;

@FindBy(xpath = "(//a[@id=\"home_img_holder\"])[1]")
public WebElement Title;

	

}
