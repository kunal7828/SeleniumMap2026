package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;

public class HRMLogin27Jan24 {
	
	WebDriver driver; 
	 
	 String Username= "Admin";
	 String Password= "admin123";
	 String InvalidUsername="askjdfkksdfjk123";
	 String InvalidPassword="skfjsljf@1sdfskfskh";
	 String BlankUsername=""; 
	 String BlankPassword="";
	 String InvalidCredentialMsg="//p[text()='Invalid credentials']";
	 

 
  
  
 
  
 
  @Test(enabled = true, priority = 1 ,description = "To verify the login functionality with valid data. Data set: Username : Admin. Password : InvalidPassword" ) 
  public void verifyLoginFunWithtestcase1() throws Exception {
	  driver.findElement(By.name("username")).sendKeys(Username);
	  Reporter.log("Enter 'Admin 'user name successfully.", true);
	  Thread.sleep(2000);
	  driver.findElement(By.name("password")).sendKeys("InvalidPassword");
	  Reporter.log("Enter 'admin123' password successfully.", true);
	  Thread.sleep(2000);
	  driver.findElement(By.tagName("button")).click();
	  Reporter.log("Login button clicked successfully.", true);
	  Thread.sleep(2000);
	  
  }
  
  
  @Test(enabled = true,priority = 2, description = "To verify the login functionality with valid data. Data set: InvalidUsername : Admin. Password : Password" )
  public void verifyLoginFunWithtestcase2() throws Exception {
	  driver.findElement(By.name("username")).sendKeys(InvalidUsername);
	  Reporter.log("Enter 'Admin 'user name successfully.", true);
	  Thread.sleep(2000);
	  driver.findElement(By.name("password")).sendKeys("Password");
	  Reporter.log("Enter 'admin123' password successfully.", true);
	  Thread.sleep(2000);
	  driver.findElement(By.tagName("button")).click();
	  Reporter.log("Login button clicked successfully.", true);
	  Thread.sleep(2000);
	  driver.findElement(By.tagName("button")).click();
	
  }
  
  
  
  @Test(enabled = true,priority = 3, description = "To verify the login functionality with valid data. Data set: InvalidUsername : Admin. Password : InvalidPassword" )
  public void verifyLoginFunWithtestcase3() throws Exception {
	  driver.findElement(By.name("username")).sendKeys(InvalidUsername);
	  Thread.sleep(2000);
	  driver.findElement(By.name("password")).sendKeys(InvalidPassword);
	  Thread.sleep(2000);
	  driver.findElement(By.tagName("button")).click();
	  Thread.sleep(2000);
  }
  
  
  @Test(enabled = true, priority = 4, description = "To verify the login functionality with valid data. Data set: BlankUsername : Admin. Password : BlankPassword" ) 

  public void verifyLoginFunWithtestcase4() throws Exception {
	  driver.findElement(By.name("username")).sendKeys(BlankUsername);
	  Thread.sleep(2000);
	  driver.findElement(By.name("password")).sendKeys(BlankPassword);
	  Thread.sleep(2000);
	  driver.findElement(By.tagName("button")).click();
	  Thread.sleep(2000);
  }
  
  @Test(enabled = true, priority = 5, description = "To verify the login functionality with valid data. Data set: username : Admin. Password : admin123" )
  public void verifyLoginFunWithtestcase5() throws Exception {
	  driver.findElement(By.name("username")).sendKeys(Username);
	  Reporter.log("Enter 'Admin 'user name successfully.", true);
	  Thread.sleep(2000);
	  driver.findElement(By.name("password")).sendKeys(Password);
	  Reporter.log("Enter 'admin123' password successfully.", true);
	  Thread.sleep(2000);
	  driver.findElement(By.tagName("button")).click();
	  Reporter.log("Login button clicked successfully.", true);
	  Thread.sleep(2000);
  }
 
  
  @BeforeSuite
  public void openBrowser() throws Exception {
	  
	  driver=new ChromeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().window().maximize();
	  Thread.sleep(5000);
  }

  @AfterSuite
  public void closeBrowser() throws Exception {
	  driver.findElement(By.xpath("//img[@alt='profile picture']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		Thread.sleep(3000);

		boolean flag = driver.findElement(By.xpath("//h5[text()='Login']")).isDisplayed();
		Reporter.log("Logout clicked successfully and back to Login page---->" + flag, true);
		Thread.sleep(3000);

		driver.quit();
  }

}
