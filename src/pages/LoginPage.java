package pages;


import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import common.WebActions;

public class LoginPage extends WebActions {
	
	
	String usernameLocator="//input[@name='username']";
	String PasswordLocator="//input[@name='password']";
	String loginbuttonLocator="//button[@type='submit']";
	String invaliddataLocator=" //p[text()='Invalid credentials']";
	
	
	
	

	public void enterusername(String usernameValue) {
	
		safeType(usernameLocator, usernameValue);
		Reporter.log("User name entered successfully;"+ usernameValue,true);
	
	}
			
			
	public void enterPassword(String passwordValue) {
		
		safeType(PasswordLocator,passwordValue);
		Reporter.log("Password entered successfully;"+ passwordValue,true);
	}
			
	
	public void clickOnLoginButton() throws Exception {
		 safeClick(loginbuttonLocator);
		 Reporter.log("Login button clicked successfully.",true);
		
	}
	
			
	/*public boolean invalidCredential() {
		String errorMsg=driver.findElement(By.xpath(invaliddataLocator)).getText();

	Reporter.log("Validation message:"+ errorMsg,true);
		return
		driver.findElement(By.xpath(invaliddataLocator)).isDisplayed();
		
		
	}*/
			
			
	
			
}
