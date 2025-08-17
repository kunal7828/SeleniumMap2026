package common;
import pages.HomePage;


import pages.LoginPage;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.lang.reflect.Method;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;

public class BaseSetup {
 public static WebDriver driver;
 public ExtentReports extentReports;
 public static ExtentTest extentTest;
 public static Logger log = LogManager.getLogger(Log4JTest.class);
  @BeforeSuite
  public void openBrowserWithLogin() throws Exception {
	  
	  ExtentSparkReporter extentSparkReporter=new ExtentSparkReporter("ExtentReportAdmin.html");
		
		extentSparkReporter.config().setTheme(Theme.DARK);
		extentSparkReporter.config().setDocumentTitle("Automation Test Report");
		extentSparkReporter.config().setReportName("OrangeHRM report");
		
		extentReports=new ExtentReports();
		extentReports.attachReporter(extentSparkReporter);
		
		extentReports.setSystemInfo("ENV", "PROD");
		extentReports.setSystemInfo("SUITE", "Sanity");
	  
	  
	  
		  driver=new ChromeDriver();
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  driver.manage().window().maximize();
		  Thread.sleep(5000);
		  LoginPage loginPage=new LoginPage();
		  LoginPage LoginPage = new LoginPage();
		  LoginPage.enterusername("Admin");
		  LoginPage.enterPassword("admin123");
		  LoginPage.clickOnLoginButton();
		  HomePage homePage = new HomePage();
		  homePage.validateHomePage();

  }
  
  @AfterMethod
	 public void takeScreenshot(Method method) throws Exception
	 {
		 Thread.sleep(5000);
		File src=  ((ChromeDriver)driver).getScreenshotAs(OutputType.FILE);
		File des=new File(".//screenshot//"+method.getName()+".png");
		FileHandler.copy(src, des);
		//driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
	 }
  
   @AfterSuite
  public void closeBrowser() throws InterruptedException {
	   Thread.sleep(5000);
	  driver.quit();
  }
   
   public static void passLog(String step)
   {
		extentTest.log(Status.PASS, step);
   }
   
   public static void failLog(String step)
   {
		extentTest.log(Status.FAIL, step);
   }
   
   public static void infoLog(String step)
   {
		extentTest.log(Status.INFO, step);
   }
   
   public static void warningLog(String step)
   {
		extentTest.log(Status.WARNING, step);
   }
   public static void skipLog(String step)
   {
		extentTest.log(Status.SKIP, step);
   }

}