package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.lang.reflect.Method;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;

public class AdminFunCRUD27Jan24 {
	WebDriver driver;
	String Username = "kunal218";

	@Test(enabled = true, priority = 1, description = "To Verify Add User Functionality")
	public void verifyAddUserFun() throws Exception {

		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		Thread.sleep(5000);
		boolean flag = driver.findElement(By.xpath("//h6[text()='Admin']")).isDisplayed();
		Reporter.log("Admin page displayed successfully---->" + flag, true);

		// Verify Add button functionality

		// Clicked On Admin Button
		driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		Thread.sleep(5000);
		// Select User role from drop down
		driver.findElement(By.xpath("//label[text()='User Role']//following::div[1]")).click();
		Thread.sleep(5000);
		// Select Admin role value from user role drop down
		driver.findElement(By.xpath("//label[text()='User Role']//following::div[8]")).click();
		// Type value to search user
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("a");
		Thread.sleep(5000);
		// select username from suggestions
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']//following::span[1]")).click();
		Thread.sleep(5000);
		// Clicked on status drop down
		driver.findElement(By.xpath("//label[text()='Status']//following::div[1]")).click();
		Thread.sleep(5000);
		// select status from dropdown enabled
		driver.findElement(By.xpath("//label[text()='Status']//following::div[8]")).click();
		Thread.sleep(5000);
		// enter username
		driver.findElement(By.xpath("//label[text()='Username']//following::input[1]")).sendKeys(Username);
		Thread.sleep(5000);
		// enter password
		driver.findElement(By.xpath("//label[text()='Password']//following::input[1]")).sendKeys("Kunal@123");
		// enter confirm password
		driver.findElement(By.xpath("//label[text()='Confirm Password']//following::input[1]")).sendKeys("Kunal@123");
		Thread.sleep(5000);
		// click on save button
		driver.findElement(By.xpath("//button[text()=' Save ']")).click();
		Thread.sleep(5000);
		

		

		// Add Toaster functionality added here
		String AddToaster = "//p[text()='Success']";
		String toastermessage1 = driver.findElement(By.xpath(AddToaster)).getText();

		

	//	String AddToaster= "div[class='oxd-toast-container oxd-toast-container--bottom']";
	//	String toastermessage1 = driver.findElement(By.cssSelector(AddToaster)).getText();
	//	String toastermessage1 = driver.findElement(By.cssSelector(AddToaster)).getText();
		Thread.sleep(3000);
		Reporter.log("Verified User Added successfully----->" + toastermessage1, true);
		Thread.sleep(3000);
		Assert.assertEquals(toastermessage1, true);
		Thread.sleep(3000);

		// System.out.println("User Added succesfully");
		// Assert.fail();

//--------------------------------------------------------------------------------------------------------------------------------------------	

	}

	@Test(enabled = false, priority = 2, dependsOnMethods = "verifyAddUserFun")
	//
	public void verifySearchUserFun() throws Exception {

		// search username
		driver.findElement(By.xpath("//label[text()='Username']//following::input[1]")).sendKeys(Username);
		Thread.sleep(5000);
		// Clicked On search Button
		driver.findElement(By.xpath("//button[text()=' Search ']")).click();
		Thread.sleep(5000);

		// System.out.println("User search successfully");
		boolean flag = driver.findElement(By.xpath("//span[text()='(1) Record Found']")).isDisplayed();
		Reporter.log("User Search successfully---->" + flag, true);
		Assert.assertEquals(flag, true);

	}

	// --------------------------------------------------------------------------------------------------------------------------------------------

	@Test(enabled = false, priority = 3, dependsOnMethods = "verifySearchUserFun")
	//
	public void verifyUpdateUserFun() throws Exception {

		// Clicked On edit icon
		driver.findElement(By.xpath("//div[text()='Actions']//following::i[3]")).click();
		Thread.sleep(5000);
		// Edit User role from drop down
		driver.findElement(By.xpath("//label[text()='User Role']//following::div[1]")).click();

		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[text()='User Role']//following::div[9]")).click(); // Update Admin role
																								// value from user role
																								// drop down

		/*
		 * 
		 * driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).
		 * clear();
		 * 
		 * //Clear employee name field values Thread.sleep(5000);
		 * driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).
		 * sendKeys("z");
		 * 
		 * // Type different value to search user
		 * 
		 * Thread.sleep(5000); driver.findElement(By.
		 * xpath("//input[@placeholder='Type for hints...']//following::span[1]")).click
		 * (); // Update username from suggestions Thread.sleep(5000);
		 * driver.findElement(By.xpath("//label[text()='Status']//following::div[1]")).
		 * click(); // Edit status drop down Thread.sleep(5000);
		 * driver.findElement(By.xpath("//label[text()='Status']//following::div[9]")).
		 * click(); // Update status from dropdown disabed Thread.sleep(5000);
		 * driver.findElement(By.xpath("//label[text()='Username']//following::input[1]"
		 * )).clear();
		 * 
		 * 
		 * 
		 * 
		 * //clear old user name value Thread.sleep(2000);
		 * 
		 * driver.findElement(By.xpath("//label[text()='Username']//following::input[1]"
		 * )).sendKeys("kunal20"); // enter username Thread.sleep(5000);
		 * 
		 * driver.findElement(By.
		 * xpath("//label[text()='Change Password ?']//following::i[1]")).click(); //
		 * click on change password checkbox Thread.sleep(5000);
		 * driver.findElement(By.xpath("//label[text()='Password']//following::input[1]"
		 * )).clear(); //clear old password value Thread.sleep(5000);
		 * driver.findElement(By.xpath("//label[text()='Password']//following::input[1]"
		 * )).sendKeys("Kunal123"); // enter password Thread.sleep(5000);
		 * driver.findElement(By.
		 * xpath("//label[text()='Confirm Password']//following::input[1]")).clear();
		 * //clear Confirm Password value Thread.sleep(5000); driver.findElement(By.
		 * xpath("//label[text()='Confirm Password']//following::input[1]")).sendKeys(
		 * "Kunal123"); // enter // confirm // password
		 * 
		 * 
		 * 
		 */

		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[text()=' Save ']")).click();

		// System.out.println("User updated successfully");
		Thread.sleep(5000);

		boolean flag = driver.findElement(By.xpath("//p[text()='Successfully Updated']")).isDisplayed();
		Reporter.log("User Updated successfully---->" + flag, true);
		Assert.assertEquals(flag, true);

		// Assert.fail();
	}

	// --------------------------------------------------------------------------------------------------------------------------------------------

	@Test(enabled = false, priority = 4, dependsOnMethods = "verifyUpdateUserFun")
	public void verifyDeleteUserFun() throws Exception {

		driver.findElement(By.xpath("//label[text()='Username']//following::input[1]")).sendKeys(Username); // search
		Thread.sleep(5000); // username
		driver.findElement(By.xpath("//button[text()=' Search ']")).click(); // Clicked On search Button
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[text()='Actions']//following::i[2]")).click(); // Clicked On delete icon

		driver.findElement(By.xpath("//button[text()=' Yes, Delete ']")).click(); // Clicked On delete Button

		System.out.println("User deleted successfully");

		// verify user deleted toaster message using hard assertion below
		Thread.sleep(5000);
		/*
		 * boolean flag =
		 * driver.findElement(By.xpath("//p[text()='Successfully Deleted']")).
		 * isDisplayed(); Reporter.log("User deleted successfully---->" + flag, true);
		 * Assert.assertEquals(flag, true);
		 */

	}

	// --------------------------------------------------------------------------------------------------------------------------------------------

	@AfterMethod
	public void takeScreenshot(Method method) throws Exception { //
		System.out.println("Test case name-->" + method.getName());

		String testCaseName = method.getName();
		TakesScreenshot take = (TakesScreenshot) driver;
		File scr = take.getScreenshotAs(OutputType.FILE);
		File des = new File(testCaseName + ".png");
		FileHandler.copy(scr, des);
	}

	@BeforeSuite(enabled = true, alwaysRun = true)
	public void openBrowserWithLogin() throws Exception {

		driver = new ChromeDriver();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		/*
		 * boolean flag =
		 * driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed();
		 * Reporter.log("Dashboard page displayed successfully---->" + flag, true);
		 * Thread.sleep(3000);
		 * 
		 */
	}

	@AfterSuite(enabled = true)
	public void closeBrowserWithLogout() throws Exception {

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