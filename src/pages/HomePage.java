package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import common.BaseSetup;
import common.WebActions;

public class HomePage extends WebActions {
	
	
	
	String homepage="//h6[text()='Dashboard']";
	String clickOnProfileIcon="//button[text()=' Upgrade']//following::p[1]";
	String clickOnLogoutButton="//a[text()='Logout']";
	
	public boolean validateHomePage() throws Exception {
		
		Thread.sleep(5000);
		
		boolean flag=safeIsDisplayed(homepage);
		Reporter.log("User login successfully.", true );
		return flag;
	}
	
	public void clickOnProfileIcon() throws Exception {
		safeClick(clickOnProfileIcon);
		Reporter.log("profile icon clicked successfully.",true);
	}
	
     public void clickOnLogoutButton() throws Exception {
		
		safeClick(clickOnLogoutButton);
		Reporter.log("logout ckicked successfully.",true);
	}
	
	
	
}
