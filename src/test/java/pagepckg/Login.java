package pagepckg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"username\"]")WebElement username;
	@FindBy(xpath = "//*[@id=\"password\"]")WebElement password;
	@FindBy(xpath = "//*[@id=\"submit\"]")WebElement submitbutton;
	
	public Login(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public void loginmethod(String un, String pwd)
	{
		username.sendKeys(un);
		password.sendKeys(pwd);
		submitbutton.click();
	}

}
