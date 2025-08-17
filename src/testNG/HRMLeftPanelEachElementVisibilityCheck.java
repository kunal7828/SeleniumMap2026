package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;

public class HRMLeftPanelEachElementVisibilityCheck {
	WebDriver driver;

	@Test(enabled = true, priority = 1, description = "To Verify Dashboard Page Visibility")
	public void verifyDashboardPageVisibility() throws Exception {

		driver.findElement(By.xpath("//span[text()='Dashboard']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed();
		Reporter.log("Dashboard page displayed successfully---->" + flag, true);

	}

	@Test(enabled = true, priority = 2, description = "To Verify Admin Page Visibility", dependsOnMethods = "verifyDashboardPageVisibility")
	public void verifyAdminPageVisibility() throws Exception {

		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='Admin']")).isDisplayed();
		Reporter.log("Admin page displayed successfully---->" + flag, true);
	}

	@Test(enabled = true, priority = 3, description = "To Verify PIM Page Visibility", dependsOnMethods = "verifyAdminPageVisibility")
	public void verifyPIMPageVisibility() throws Exception {
		driver.findElement(By.xpath("//span[text()='PIM']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='PIM']")).isDisplayed();
		Reporter.log("PIM page displayed successfully---->" + flag, true);

	}

	@Test(enabled = true, priority = 4, description = "To Verify Leave Page Visibility", dependsOnMethods = "verifyPIMPageVisibility")
	public void verifyLeavePageVisibility() throws Exception {
		driver.findElement(By.xpath("//span[text()='Leave']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='Leave']")).isDisplayed();
		Reporter.log("Leave page displayed successfully---->" + flag, true);

	}

	@Test(enabled = true, priority = 5, description = "To Verify Time Page Visibility", dependsOnMethods = "verifyLeavePageVisibility")
	public void verifyTimePageVisibility() throws Exception {
		driver.findElement(By.xpath("//span[text()='Time']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='Time']")).isDisplayed();
		Reporter.log("Time page displayed successfully---->" + flag, true);

	}

	@Test(enabled = true, priority = 6, description = "To Verify Recruitment Page Visibility", dependsOnMethods = "verifyTimePageVisibility")
	public void VerifyRecruitmentPageVisibility() throws Exception {

		driver.findElement(By.xpath("//span[text()='Recruitment']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='Recruitment']")).isDisplayed();
		Reporter.log("Recruitment page displayed successfully---->" + flag, true);

	}

	@Test(enabled = true, priority = 7, description = "To Verify My Info Page Visibility", dependsOnMethods = "VerifyRecruitmentPageVisibility")
	public void verifyMyInfoPageVisibility() throws Exception {

		driver.findElement(By.xpath("//span[text()='My Info']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='PIM']")).isDisplayed();
		Reporter.log("My Info page displayed successfully---->" + flag, true);
	}

	@Test(enabled = true, priority = 8, description = "To Verify Performance Page Visibility", dependsOnMethods = "verifyMyInfoPageVisibility")
	public void verifyPerformancePageVisibility() throws Exception {

		driver.findElement(By.xpath("//span[text()='Performance']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='Performance']")).isDisplayed();
		Reporter.log("Performance page displayed successfully---->" + flag, true);

	}

	@Test(enabled = true, priority = 9, description = "To Verify Directory Page Visibility", dependsOnMethods = "verifyPerformancePageVisibility")
	public void verifyDirectoryPageVisibility() throws Exception {

		driver.findElement(By.xpath("//span[text()='Directory']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='Directory']")).isDisplayed();
		Reporter.log("Directory page displayed successfully---->" + flag, true);

	}

	@Test(enabled = true, priority = 10, description = "To Verify Maintenance Page Visibility", dependsOnMethods = "verifyDirectoryPageVisibility")
	public void verifyMaintenancePageVisibility() throws Exception {

		driver.findElement(By.xpath("//span[text()='Maintenance']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(5000);

		boolean flag = driver.findElement(By.xpath("//h6[text()='Maintenance']")).isDisplayed();
		Reporter.log("Directory page displayed successfully---->" + flag, true);

	}

	@Test(enabled = true, priority = 11, description = "To Verify Claim Page Visibility", dependsOnMethods = "verifyMaintenancePageVisibility")
	public void verifyClaimPageVisibility() throws Exception {

		driver.findElement(By.xpath("//span[text()='Claim']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='Claim']")).isDisplayed();
		Reporter.log("Claim page displayed successfully---->" + flag, true);
	}

	@Test(enabled = true, priority = 12, description = "To Verify Buzz Page Visibility", dependsOnMethods = "verifyClaimPageVisibility")
	public void verifyBuzzPageVisibility() throws Exception {

		driver.findElement(By.xpath("//span[text()='Buzz']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='Buzz']")).isDisplayed();
		Reporter.log("Buzz page displayed successfully---->" + flag, true);
	}

	// -------------------------------------------------------------------------------------------------------------------------

	@BeforeClass
	public void openBrowserWithLogin() throws Exception {

		driver = new ChromeDriver();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);

		boolean flag = driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed();
		Reporter.log("Dashboard page displayed successfully---->" + flag, true);
		Thread.sleep(3000);
	}

	@AfterClass
	public void closeBrowserWithLogout() throws Exception {

		driver.findElement(By.xpath("//img[@alt='profile picture']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		Thread.sleep(5000);

		boolean flag = driver.findElement(By.xpath("//h5[text()='Login']")).isDisplayed();
		Reporter.log("Logout clicked successfully anb back to Login page---->" + flag, true);
		Thread.sleep(5000);

		driver.quit();

	}

}
