package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;

public class AdminFun3 {
	WebDriver driver;

	String Username = "Dennis42";

	@Test(priority = 1, enabled = true)
	public void verifyAdminPageVisibility() throws Exception {
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		Reporter.log("Admin clicked successfullty", true);
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='User Management']")).isDisplayed();
		Reporter.log("UserManagement page visible successfullty....>" + flag, true);

	}

	@Test(priority = 2, enabled = true, dependsOnMethods = "verifyAdminPageVisibility")
	public void verifyUserManagement() throws Exception {
		driver.findElement(By.xpath("//h6[text()='Admin']")).click();
		Reporter.log("Add user managed clicked", true);
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		Reporter.log("Click on Add Button", true);
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[text()='User Role']//following::div[1]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[text()='User Role']//following::div[8]")).click();
		Reporter.log("Select the value in the dropdown filed");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@placeholder=\"Type for hints...\"]")).sendKeys("d");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[text()='Employee Name']//following::span[1]")).click();
		Reporter.log("Search the employee name");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[text()='Status']//following::div[1]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[text()='Enabled']")).click();
		Reporter.log("add the status the dropdown");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[text()='Username']//following::input[1]")).sendKeys(Username);
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[text()='Password']//following::input[1]")).sendKeys("Test@1234");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[text()='Password']//following::input[2]")).sendKeys("Test@1234");
		Reporter.log("Confirm pwsd ", true);
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[text()=' Save ']")).click();

		Reporter.log(" save buttton", true);
		Thread.sleep(5000);

	}

	@Test(priority = 3, enabled = true, dependsOnMethods = "verifyUserManagement")

	public void verifySearchUserFun() throws Exception {
		
		driver.findElement(By.xpath("//label[text()='Username']//following::input[1]")).sendKeys(Username);
		Reporter.log("User search successfully.", true);
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[text()=' Search ']")).click();
		Thread.sleep(3000);

		Reporter.log("User search successfully.", true);
		Thread.sleep(5000);

	}

	@Test(priority = 4, enabled = true, dependsOnMethods = "verifySearchUserFun")

	public void verifyUpdateUserFun() throws Exception {

		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[text()='Actions']//following::i[3]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[text()='User Role']//following::div[1]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[text()='User Role']//following::span[2]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[text()='Status']//following::div[1]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[text()='Status']//following::span[2]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[text()=' Save ']")).click();
		Reporter.log(" save buttton", true);
		Thread.sleep(5000);
	}

	@Test(priority = 5, enabled = true, dependsOnMethods = "verifyUpdateUserFun")

	public void verifyDeleteUserFun() throws Exception {
		driver.findElement(By.xpath("//label[text()='Username']//following::input[1]")).sendKeys(Username);
		Reporter.log("User search successfully.", true);
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[text()=' Search ']")).click();
		Thread.sleep(3000);
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[text()='Actions']//following::i[2]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[text()=' Yes, Delete ']")).click();
		Thread.sleep(5000);
	}

	@BeforeClass
	public void openBrowser() throws Exception {

		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
	}

	@AfterClass
	public void closeBrowser() throws Exception {
		Thread.sleep(5000);
		driver.quit();

	}

}
