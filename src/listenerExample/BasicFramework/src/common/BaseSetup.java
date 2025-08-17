package common;

import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pages.HRMLoginPage;

import java.lang.reflect.Method;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

public class BaseSetup extends ProjectConstant {
	
	public static WebDriver driver;

	public static Logger log = LogManager.getLogger(Log4JTest.class);
	ExtentReports extentReport;
	static ExtentTest extentTest;

	@BeforeSuite
	public void openBrowser() throws Exception {
		WebDriverUtility(ConfigReader.getKeyValue("BROWSER"));
		driver.get(ConfigReader.getKeyValue("LOGIN_URL"));
		driver.manage().window().maximize();
		Thread.sleep(NORMALWAIT);

		HRMLoginPage hrmLoginPage = new HRMLoginPage();
		hrmLoginPage.enterUsername(ConfigReader.getKeyValue("USERNAME"));
		hrmLoginPage.enterPassword(ConfigReader.getKeyValue("PASSWORD"));
		hrmLoginPage.clickOnLoginButton();

		ExtentSparkReporter sparkReporter = new ExtentSparkReporter("OrangeHRMExtentReport.html");
		sparkReporter.config().setTheme(Theme.DARK);
		sparkReporter.config().setDocumentTitle("Automation Test Report");
		sparkReporter.config().setReportName("OrangeHRM report");

		// Initialize ExtentReports and attach the HtmlReporter
		extentReport = new ExtentReports();
		extentReport.attachReporter(sparkReporter);

		// hrmLoginPage.enterUsername(ExcelUtility.getCell(0, 0));
		// hrmLoginPage.enterPassword(ExcelUtility.getCell(0, 1));
		// hrmLoginPage.clickOnLoginButton();
	}

	@BeforeMethod
	public void beforeTestCases(Method method) throws Exception {

		new Sync().safeNeedToWait(4);
		extentTest = extentReport.createTest(method.getName(), "Please Add Description ");

	}

	@AfterSuite
	public void closeBrowser() {
		extentReport.flush();
		 driver.quit();
	}

	public static void logInfo(String message) {
		extentTest.log(Status.INFO, message);
		log.info(message);
	}

	public static void logFail(String message) {
		extentTest.log(Status.FAIL, message);
		log.error(message);
	}

	public static void logWarning(String message) {
		extentTest.log(Status.WARNING, message);
		log.warn(message);
	}

	public static void logPass(String message) {
		extentTest.log(Status.PASS, message);
	}

	public static void logSkip(String message) {
		extentTest.log(Status.SKIP, message);
	}

	public static void setDes(String des) {
		extentTest.getModel().setDescription(des);
	}

	public static String WebDriverUtility(String browser) {

		switch (browser) {
		case "ChromeDriver": {
			driver=new ChromeDriver();
			break;
		}
		case "FirefoxDriver": {
			driver = new FirefoxDriver();
			break;
		}

		default: {
			System.out.println("Add correct browser argument ");
			break;
		}
		}
		return browser;

	}
	
	
}
