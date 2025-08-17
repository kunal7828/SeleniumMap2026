package pages;
import org.openqa.selenium.By;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import common.BaseSetup;
import common.WebActions;

public class AdminPage extends WebActions {
	final Logger log = LogManager.getLogger(AdminPage.class);
	WebDriver driver;

	public AdminPage() {
		this.driver = BaseSetup.driver;
		BaseSetup baseSetup = new BaseSetup();
		this.driver = baseSetup.driver;
	}

	String username = "kunal123";
	String passwordValue = "Kunal@123";
	String confirmPassowordValue = "Kunal@123";
	String adminLeftPanelLoc = "//span[text()='Admin']";
	String addButtonUnderUM = "//button[text()=' Add ']";
	String UserRoleLoactor = "//label[text()='User Role']//following::div[1]";
	String selectUserRoleLocater = "//label[text()='User Role']//following::div[8]";
	String statusLoactor = "//label[text()='Status']//following::div[1]";
	String selectStatusLoactor = "//label[text()='Status']//following::div[8]";
	String employeeNameLoc = "//input[@placeholder='Type for hints...']";
	String selectEmployeenameLoc = "//input[@placeholder='Type for hints...']//following::div[3]";
	String userNameLoactor = "//label[text()='Username']//following::input[1]";
	String enterUserNameLoc = "//label[text()='Username']//following::input[1]";
	String enterPasswordLoc = "//label[text()='Password']//following::input[1]";
	String enterconfirmPasswordLoc = "//label[text()='Confirm Password']//following::input";
	String clickOnSaveButtonLoc = "//button[text()=' Save ']";
	String clickOnAdmin = "//span[text()='Admin']";
	String clickOnUMPageLoc = "//h6[text()='Admin']";
	String usernameUnderSearch = "//label[text()='Username']//following::input[@class='oxd-input oxd-input--active']";
	String searchUserNameLoc = "//label[text()='Username']//following::input[1]";
	String clickOnSearchButtonLoc = "//button[text()=' Search ']";
	String clickOnEditButton = "//div[text()='Username']//following::button[2]";
	String enterUserRoleLoc = "//label[text()='User Role']//following::div[1]";
	String selectUpdateUserRoleLoc = "//label[text()='User Role']//following::div[9]";
	String clickOnupadateSaveButtonLoc = "//button[text()=' Save ']";
	// String clickUserNameLoc="//label[text()='Username']//following::input[1]";
	String clicksearchUserNameLoc = "//button[text()=' Search ']";
	String selectDeleteButtonLoc = "//div[text()='vaishali123']//following::button[1]";
	String confirmDeleteButtonLoc = "//button[text()=' Yes, Delete ']";

	// Verify Add functionality in admin module

	public void clickOnAdminTab() throws Exception {
		safeExplicitWait(adminLeftPanelLoc, NORMALWAIT);

		safeTakeScreenshot(adminLeftPanelLoc);
		safeClick(adminLeftPanelLoc);
		// driver.findElement(By.xpath(adminLeftPanelLoc)).click();
		Reporter.log("Admin clicked successfully.", true);
	}

	public void clickOnAddButtonUnderUM() throws Exception {
		safeExplicitWait(addButtonUnderUM, 10);
		safeClick(addButtonUnderUM);
		// driver.findElement(By.xpath(addButtonUnderUM)).click();
		Reporter.log("Add button clicked successfully.", true);
	}

	public void clickOnUserRole() throws Exception {

		safeExplicitWait(UserRoleLoactor, 10);
		safeClick(UserRoleLoactor);
		Reporter.log("UserRole clicked successfully.", true);
		safeClick(selectUserRoleLocater);
		Reporter.log("click on Admin successfully.", true);
	}

	public void clickOnStatus() throws Exception {
		safeExplicitWait(statusLoactor, 10);
		safeClick(statusLoactor);
		Reporter.log("Status clicked successfully.", true);
		safeClick(selectStatusLoactor);
		Reporter.log("Select Status successfully.", true);
	}

	public void clickOnEmployeeName() throws Exception {
		safeExplicitWait(employeeNameLoc, 10);
		safeType(employeeNameLoc, "A");
		Reporter.log("Employee clicked successfully.", true);
		safeExplicitWait(employeeNameLoc, 10);
		safeClick(selectEmployeenameLoc);
		Reporter.log("Employee name select successfully.", true);
	}

	public void enterUserNameUnderAddPage() throws Exception {
		safeExplicitWait(enterUserNameLoc, 10);
		safeType(enterUserNameLoc, username);
		Reporter.log("Enter username successfully.", true);
	}

	public void enterPassowrd() throws Exception {
		safeExplicitWait(enterPasswordLoc, 10);
		safeType(enterPasswordLoc, passwordValue);
		Reporter.log("Enter Password successfully.", true);
	}

	public void enterConfirmPassword() throws Exception {
		safeExplicitWait(enterconfirmPasswordLoc, 10);
		safeType(enterconfirmPasswordLoc, confirmPassowordValue);
		Reporter.log(" Enter conform Password successfully.", true);
	}

	public void clickOnSaveButton() {
		safeClick(clickOnSaveButtonLoc);
		needToWait(1);
		safeTakeScreenshot("clickOnSaveButton");
		safeExplicitWait(clickOnSaveButtonLoc, 10);
		needToWait(8);
		Reporter.log(" Save clicked successfully.", true);
	}

	// Verify Search functionality in admin module

	public void enterUsernameInSearchPanel(String username) {
		safeType(clickOnUMPageLoc, username);

		safeExplicitWait(clickOnUMPageLoc, 10);

		Reporter.log(" UserManagment Page clicked successfully.", true);
	}

	public void enterUserNameUnderSearch() throws Exception {
		safeExplicitWait(usernameUnderSearch, 10);
		safeType(usernameUnderSearch, username);
		Reporter.log(" Click on username successfully.", true);
	}

	public void clickOnSearchButton() throws Exception {
		safeExplicitWait(clickOnSearchButtonLoc, 10);
		safeClick(clickOnSearchButtonLoc);
		Reporter.log(" User search successfully.", true);
		Thread.sleep(5000);
	}

	// Verify Update functionality in admin module

	public void clickOnEditButton() throws Exception {
		safeExplicitWait(clickOnEditButton, 10);
		safeClick(clickOnEditButton);
		Reporter.log(" Clickd on editButton successfully.", true);
	}

	public void clickOnEnterUserRole() throws Exception {
		safeExplicitWait(enterUserRoleLoc, 10);
		safeClick(enterUserRoleLoc);
		Reporter.log(" Userrole select successfully.", true);
	}

	public void enterUserRole() throws Exception {
		safeExplicitWait(selectUpdateUserRoleLoc, 10);
		safeClick(selectUpdateUserRoleLoc);
		Reporter.log(" Enter userrole successfully.", true);
	}

	public void clickOnEditSaveButton() throws Exception {
		safeExplicitWait(clickOnupadateSaveButtonLoc, 10);
		safeClick(clickOnupadateSaveButtonLoc);
		Reporter.log(" Clicked on save button successfully.", true);
	}

	public void clickUserNameLoc() throws Exception {
		// safeExplicitWait(clickUserNameLoc, 20);
		// safeType(clickUserNameLoc,username);
		Reporter.log("  Enter username successfully.", true);
	}

	public void clickOnSearchUserName() throws Exception {
		safeExplicitWaitVisibilityOfElement(clickOnSearchButtonLoc, 20);
		safeClick(clickOnSearchButtonLoc);
		Reporter.log(" UserName search successfully.", true);
	}

	public void clickOnDeleteButton() throws Exception {
		safeExplicitWaitVisibilityOfElement(selectDeleteButtonLoc, 20);
		safeClick(selectDeleteButtonLoc);
		Reporter.log(" Delete button click successfully.", true);
	}

	public void clickonConfirmDelete() throws Exception {
		safeExplicitWaitVisibilityOfElement(confirmDeleteButtonLoc, 20);
		safeClick(confirmDeleteButtonLoc);
		Reporter.log(" Delete successfully.", true);

	}

}
