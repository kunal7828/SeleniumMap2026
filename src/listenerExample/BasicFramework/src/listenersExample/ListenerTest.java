package listenersExample;

import org.testng.annotations.Test;

import common.BaseSetup;
import common.SafeAction;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;

@Listeners(CustomListener.class)
public class ListenerTest {

	public static WebDriver driver;

	@Test(priority = 1)
	public void passTest() throws Exception {

	}

	@BeforeSuite
	public void beforeSuite() throws Exception {
		driver = new ChromeDriver();
		driver.get("https://google.com/");
		Thread.sleep(3000);

	}

	@AfterSuite
	public void afterSuite() {

	}

}
