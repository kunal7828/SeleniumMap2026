package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class HRMLogin {
	 WebDriver driver;
  @Test
  public void verifyLoginFunWithValidData() throws Exception {
	  driver.findElement(By.name("username")).sendKeys("Admin");
	  Thread.sleep(2000);
	  driver.findElement(By.name("password")).sendKeys("admin123");
	  Thread.sleep(2000);
	  driver.findElement(By.tagName("button")).click();
	  Thread.sleep(2000);
  }
  
  @Test
  public void verifyLoginFunInWithValidData() throws Exception {
	  driver.findElement(By.name("username")).sendKeys("asdfghjk");
	  Thread.sleep(2000);
	  driver.findElement(By.name("password")).sendKeys("zxcfvghjkl");
	  Thread.sleep(2000);
	  driver.findElement(By.tagName("button")).click();
	  Thread.sleep(2000);
  }
  @BeforeMethod
  public void openBrowser() throws Exception {
	  
	  driver=new ChromeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().window().maximize();
	  Thread.sleep(5000);
  }

  @AfterMethod
  public void closeBrowser() throws Exception {
	  Thread.sleep(5000);
	  driver.quit();
  }

}
