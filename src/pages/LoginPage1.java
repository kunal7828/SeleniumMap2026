package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage1 {
	public WebDriver driver;
	
	public LoginPage1(WebDriver driver) {
		this.driver=driver;
	}
	
	String usernameLoc="//input[@name='username']";
	String passwordLoc="//input[@type='password']";
	String loginButtonLoc="//button[@type='submit']";
	
	
	
	
	public void enterUsername(String usernameValue)
	{
		driver.findElement(By.xpath(usernameLoc)).sendKeys(usernameValue);
	}
	public void enterPassword(String passwordValue)
	{
		driver.findElement(By.xpath(passwordLoc)).sendKeys(passwordValue);
	}
	
	public void clickOnLoginButton() throws Exception
	{
		driver.findElement(By.xpath(loginButtonLoc)).click();
		Thread.sleep(5000);
	}

}
