package tests;

import org.testng.annotations.Test;


import pages.HomePage;
import pages.HomePage1;
import pages.LoginPage;
import pages.LoginPage1;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;

public class LoginTest1 {
	public WebDriver driver;
	
	String usernameValue="Admin";
    String invalidUsernameValue= "Admindsfdsfsfsdfdssdf";
    String passwordValue="admin123";
    String invalidPasswordValue="1234";
    
    String blankUsername="";
    String blankPassword="";
    

    @Test(enabled = true, priority = 1 ,description = "To verify the login functionality with valid usernameValue and invalid password data." ) 
	public void verifyLoginFunWithValidData1() throws Exception {
		LoginPage1 loginPage=new LoginPage1(driver);
		loginPage.enterUsername(usernameValue);
		loginPage.enterPassword(invalidUsernameValue);
		loginPage.clickOnLoginButton();
		HomePage1 homePage1=new HomePage1(driver);
		homePage1.validateDashboardAvailability();
	}
    
    @Test(enabled = true, priority = 2 ,description = "To verify the login functionality with valid usernameValue and invalid password data." ) 
   	public void verifyLoginFunWithValidData2() throws Exception {
   		LoginPage1 loginPage=new LoginPage1(driver);
		loginPage.enterUsername(invalidUsernameValue);
		loginPage.enterPassword(usernameValue);
		loginPage.clickOnLoginButton();
		HomePage1 homePage1=new HomePage1(driver);
		homePage1.validateDashboardAvailability();
   	}
   //  @Test(enabled = true,priority = 2, description = "To verify the login functionality with valid data. Data set: InvalidUsername : Admin. Password : Password" )
  //  @Test invalidUsernameValue  invalidPasswordValue
   	public void verifyLoginFunWithValidData3() throws Exception {
   		LoginPage1 loginPage=new LoginPage1(driver);
		loginPage.enterUsername(blankUsername);
		loginPage.enterPassword(invalidUsernameValue);
		loginPage.clickOnLoginButton();
		HomePage1 homePage1=new HomePage1(driver);
		homePage1.validateDashboardAvailability();
   	}
 //   @Test(enabled = true,priority = 2, description = "To verify the login functionality with valid data. Data set: InvalidUsername : Admin. Password : Password" )
 //   @Test blankUsername
   	public void verifyLoginFunWithValidData4() throws Exception {
   		LoginPage1 loginPage=new LoginPage1(driver);
		loginPage.enterUsername(usernameValue);
		loginPage.enterPassword(invalidUsernameValue);
		loginPage.clickOnLoginButton();
		HomePage1 homePage1=new HomePage1(driver);
		homePage1.validateDashboardAvailability();
   	}
 //   @Test(enabled = true,priority = 2, description = "To verify the login functionality with valid data. Data set: InvalidUsername : Admin. Password : Password" )
 //   @Test
   	public void verifyLoginFunWithValidData5() throws Exception {
   		LoginPage1 loginPage=new LoginPage1(driver);
		loginPage.enterUsername(usernameValue);
		loginPage.enterPassword(invalidUsernameValue);
		loginPage.clickOnLoginButton();
		HomePage1 homePage1=new HomePage1(driver);
		homePage1.validateDashboardAvailability();
   	}
//    @Test(enabled = true,priority = 2, description = "To verify the login functionality with valid data. Data set: InvalidUsername : Admin. Password : Password" )
//    @Test
   	
   	
   	public void verifyLoginFunWithValidData6() throws Exception {
   		LoginPage1 loginPage=new LoginPage1(driver);
		loginPage.enterUsername(usernameValue);
		loginPage.enterPassword(invalidUsernameValue);
		loginPage.clickOnLoginButton();
		HomePage1 homePage1=new HomePage1(driver);
		homePage1.validateDashboardAvailability();
   	}
    
    
   
    
    
    
    
    

	@BeforeClass
	public void openBrowser() throws Exception {
    	driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}

	@AfterClass
	public void closeBrowser() throws Exception {
		Thread.sleep(5000);
		driver.quit();
	}

}
