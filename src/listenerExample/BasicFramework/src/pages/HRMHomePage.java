package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import common.BaseSetup;

public class HRMHomePage {

	public HRMHomePage() {
		this.driver = BaseSetup.driver;
	}

	WebDriver driver;

	String dashboardHeader = "//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']";
	String timeAtWork = "//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-dashboard-widget'][1]//child::div[@class='oxd-sheet oxd-sheet--rounded oxd-sheet--white orangehrm-dashboard-widget']";
	String myAction = "//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-dashboard-widget'][2]//child::div[@class='oxd-sheet oxd-sheet--rounded oxd-sheet--white orangehrm-dashboard-widget']";
	String quickLaunch = "//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-dashboard-widget'][3]//child::div[@class='oxd-sheet oxd-sheet--rounded oxd-sheet--white orangehrm-dashboard-widget']";
	String buzzLatestPage = "//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-dashboard-widget'][4]//child::div[@class='oxd-sheet oxd-sheet--rounded oxd-sheet--white orangehrm-dashboard-widget']";
	String employeesOnLeaveToday = "//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-dashboard-widget'][5]";
	String employeeDistributionBySubUnit = "//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-dashboard-widget'][6]";
	String employeeDistributionbyLocation = "//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-dashboard-widget'][7]";

	public void validateDashboard() throws Exception {
		Thread.sleep(9000);
		boolean flag = driver.findElement(By.xpath(dashboardHeader)).isDisplayed();
		Assert.assertTrue(flag);
	}

	public void validateTimeAtWork() throws Exception {
		Thread.sleep(9000);
		boolean flag = driver.findElement(By.xpath(timeAtWork)).isDisplayed();
		Assert.assertTrue(flag);
	}

	public void validateMyAction() throws Exception {
		Thread.sleep(9000);
		boolean flag = driver.findElement(By.xpath(myAction)).isDisplayed();
		Assert.assertTrue(flag);
	}

	public void validateQuickLaunch() throws Exception {
		Thread.sleep(9000);
		boolean flag = driver.findElement(By.xpath(quickLaunch)).isDisplayed();
		Assert.assertTrue(flag);
	}

	public void validateBuzzLatestPage() throws Exception {
		Thread.sleep(9000);
		boolean flag = driver.findElement(By.xpath(buzzLatestPage)).isDisplayed();
		Assert.assertTrue(flag);
	}

	public void validateEmployeesOnLeaveToday() throws Exception {
		Thread.sleep(9000);
		boolean flag = driver.findElement(By.xpath(employeesOnLeaveToday)).isDisplayed();
		Assert.assertTrue(flag);
	}

	public void validateEmployeeDistributionBySubUnit() throws Exception {
		Thread.sleep(9000);
		boolean flag = driver.findElement(By.xpath(employeeDistributionBySubUnit)).isDisplayed();
		Assert.assertTrue(flag);
	}

	public void validateEmployeeDistributionbyLocation() throws Exception {
		Thread.sleep(9000);
		boolean flag = driver.findElement(By.xpath(employeeDistributionbyLocation)).isDisplayed();
		Assert.assertTrue(flag);
	}

}
