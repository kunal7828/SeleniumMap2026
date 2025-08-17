package tests;

import org.testng.annotations.Test;

import common.WebActions;
import pages.HomePage;
import pages.LoginPage;

import org.testng.annotations.BeforeSuite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;

public class LoginTest {
	
	private static final String WebActions = null;
	WebDriver driver;
  @Test(enabled=true, priority=1)
  public void verifyingFunWithValidData() throws Exception {
	  
	  Thread.sleep(5000);
	  
	  LoginPage loginPage=new LoginPage();
	  loginPage.enterusername("Admin");
	  loginPage.enterPassword("admin123");
	  loginPage.clickOnLoginButton();
	  HomePage homePage=new HomePage();
	  boolean flag=homePage.validateHomePage();
	  Assert.assertEquals(flag, true);
	  Thread.sleep(3000);
	  homePage.clickOnProfileIcon();
	  homePage.clickOnLogoutButton();
	  Thread.sleep(5000);
  }
  
  @Test(enabled=true, priority=2)
  public void verifyingFunWithInValidData() throws Exception {
	  
	  
	  LoginPage loginPage=new LoginPage();
	  loginPage.enterusername("Adminsglytrfnb");
	  loginPage.enterPassword("admin123adfghjkluytr");
	  
	  loginPage.clickOnLoginButton();
	  
	  Thread.sleep(5000);
	 // loginPage.invalidCredential();
  }
  
  @Test(enabled=true, priority=3)
  public void verifyingFunWithInValidData3() throws Exception {
	  
	  
	  LoginPage loginPage=new LoginPage();
	  loginPage.enterusername("Admin");
	  loginPage.enterPassword("admin123adfghjkluytr");
	  
	  loginPage.clickOnLoginButton();
	  
	  Thread.sleep(5000);
	 // loginPage.invalidCredential();
  }
  @Test(enabled=true, priority=4)
  public void verifyingFunWithInValidData4() throws Exception {
	  
	  
	  LoginPage loginPage=new LoginPage();
	  loginPage.enterusername("Adminsglytrfnb");
	  loginPage.enterPassword("admin123");
	  
	  loginPage.clickOnLoginButton();
	  
	  Thread.sleep(5000);
	 // loginPage.invalidCredential();
  }
 
 
  @BeforeSuite
  public void openBrowser() throws Exception {
	  driver=new ChromeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().window().maximize();
	  Thread.sleep(5000);
  
  
  }

  @AfterSuite
  public void closeBrowser() {
	  driver.quit();
  }

}
