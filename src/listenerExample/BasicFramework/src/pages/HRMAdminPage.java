package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import common.BaseSetup;
import common.Log4JTest;
import common.SafeAction;

public class HRMAdminPage extends SafeAction {
	final Logger log = LogManager.getLogger(HRMAdminPage.class);

	String adminTabL = "//span[text()='Admin']";
	String adminHeaderL = "//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']";
	String addButtonL = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']";
	String userRoleDropDownL = "//label[text()='User Role']//following::i[1]";
	String userRoleForFirstValueOfDDL = "//label[text()='User Role']//following::span[1]";
	String employeeNameL = "//input[@placeholder='Type for hints...']";
	String emplyeeSelectL = "//div[@role='option'and@class='oxd-autocomplete-option'][1]";
	String statusClickL = "//div[text()='-- Select --']";
	String enabledStatusL = "//span[text()='Enabled']";
	String usernameL = "//label[text()='Username']//following::input[1]";
	String passwordL = "//label[text()='Password']//following::input[1]";
	String confirmPasswordL = "//label[text()='Password']//following::input[2]";
	String saveButtonL = "//button[text()=' Save ']";
	String toasterMessageL = "div[class='oxd-toast-container oxd-toast-container--bottom']";
	String searchBarL = "//h5[text()='System Users']//following::input[1]";
	String searchButtonL = "//button[@type='submit']";
	String validateSearchL = "//div[text()='Actions']//following::div[8]";
	String updateButtonL = "//div[text()='Username']//following::button[2]";
	String deleteButtonL = "//div[text()='Username']//following::button[1]";
	String yesDeleteButtonL = "//button[text()=' Yes, Delete ']";
	String validateDeleteL = "//span[text()='No Records Found']";
	String userContainerL = "//div[@class='orangehrm-paper-container']";

	public void clickOnAdmin() throws Exception {
		safeExplicitWaitVisibilityOfElement(adminTabL, NORMALWAIT);
		safeClickByXpath(adminTabL);
		BaseSetup.logInfo("Admin button clicked");

	}

	public void validateAdmin() throws Exception {
		safeExplicitWaitVisibilityOfElement(adminHeaderL, NORMALWAIT);
		takeFullPageScreenshot("AdminValidate");
		boolean flag = safeValidationIsDisplayed(adminHeaderL);
		Assert.assertTrue(flag);
		BaseSetup.logPass("Admin validated successfuly");
	}

	public void clickOnAdd() throws Exception {
		safeExplicitWaitVisibilityOfElement(addButtonL, NORMALWAIT);
		safeClickByXpath(addButtonL);
		BaseSetup.logInfo("Add button clicked");
	}

	public void clickOnUserRole() throws Exception {
		safeExplicitWaitVisibilityOfElement(userRoleDropDownL, NORMALWAIT);
		safeClickByXpath(userRoleDropDownL);
		BaseSetup.logInfo("User Role button clicked");
	}

	public void selectUserRole() throws Exception {
		safeExplicitWaitVisibilityOfElement(userRoleForFirstValueOfDDL, NORMALWAIT);
		safeClickByXpath(userRoleForFirstValueOfDDL);
		BaseSetup.logInfo("User Role Admin selected");
	}

	public void enterEmployeeName(String employeeNameValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(employeeNameL, NORMALWAIT);
		safeType(employeeNameL, employeeNameValue);
		BaseSetup.logInfo("Employee name entered ");
	}

	public void selectFirstEmployeeName() throws Exception {
		safeExplicitWaitVisibilityOfElement(userRoleForFirstValueOfDDL, NORMALWAIT);
		safeClickByXpath(userRoleForFirstValueOfDDL);
		BaseSetup.logInfo("First employee selected");
	}

	public void clickOnStatus() throws Exception {
		safeExplicitWaitVisibilityOfElement(statusClickL, NORMALWAIT);
		safeClickByXpath(statusClickL);
		BaseSetup.logInfo("Status button clicked");
	}

	public void selectStatus() throws Exception {
		safeExplicitWaitVisibilityOfElement(enabledStatusL, NORMALWAIT);
		safeClickByXpath(enabledStatusL);
		BaseSetup.logInfo("Enable status selected ");
	}

	public void enterUserName(String usernameValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(usernameL, NORMALWAIT);
		safeType(usernameL, usernameValue);
		BaseSetup.logInfo("Username entered ");
	}

	public void enterPassword(String passwordValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(passwordL, NORMALWAIT);
		safeType(passwordL, passwordValue);
		BaseSetup.logInfo("Password entered");

	}

	public void enterConfirmPassword(String confirmPasswordValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(confirmPasswordL, NORMALWAIT);
		safeType(confirmPasswordL, confirmPasswordValue);
		BaseSetup.logInfo("Confirm Password entered");

	}

	public void clickOnSave() throws Exception {
		// safeExplicitWait(saveButtonL, NORMALWAIT);
		safeNeedToWait(VERYVERYSHORTWAIT);
		safeClickByXpath(saveButtonL);
		BaseSetup.logInfo("Save button clicked");

	}

	public void validateAddFun(String usernameValue) throws Exception {
		safeImplicitWait(LONGWAIT);
		searchUserName(usernameValue);
		clickOnSearchButton();
		safeImplicitWait(LONGWAIT);
		scrollToEndOfThePage();
		takeFullPageScreenshot("Validate Add fun");
		clickOnAdmin();
		BaseSetup.logPass("Add fun is working expected");
	}

	public void searchUserName(String usernameValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(searchBarL, NORMALWAIT);
		// safeImplicitWait(NORMALWAIT);
		safeNeedToWait(VERYVERYSHORTWAIT);
		safeType(searchBarL, usernameValue);
		BaseSetup.logInfo("Username entered in searchbar ");
	}

	public void clickOnSearchButton() throws Exception {
		// safeExplicitWait(searchButtonL, NORMALWAIT);
		safeImplicitWait(NORMALWAIT);
		safeClickByXpath(searchButtonL);
		BaseSetup.logInfo("Search button clicked");
	}

	public void validateSearchFun(String username) throws Exception {
		safeImplicitWait(LONGWAIT);
		scrollToEndOfThePage();
		takeFullPageScreenshot("Validate Search fun");
		BaseSetup.logPass("Search fun is working expected");
	}

	public void clickOnUpdate() throws Exception {
		safeExplicitWaitVisibilityOfElement(updateButtonL, NORMALWAIT);
		safeClickByXpath(updateButtonL);
		BaseSetup.logInfo("Update button clicked");
	}

	public void validateUpdateFun(String usernameValue) throws Exception {
		searchUserName(usernameValue);
		safeExplicitWaitVisibilityOfElement(searchButtonL, NORMALWAIT);
		clickOnSearchButton();
		safeImplicitWait(LONGWAIT);
		scrollToEndOfThePage();
		takeFullPageScreenshot("Validate Update Fun");
		BaseSetup.logPass("Update fun is working expected");
	}

	public void clickOnDelete() throws Exception {
		// safeExplicitWait(deleteButtonL, NORMALWAIT);
		safeImplicitWait(NORMALWAIT);
		safeClickByXpath(deleteButtonL);
		BaseSetup.logInfo("Delete button clicked");
	}

	public void clickOnYesDelete() throws Exception {
		// safeExplicitWait(yesDeleteButtonL, NORMALWAIT);
		safeNeedToWait(VERYSHORTWAIT);
		safeImplicitWait(NORMALWAIT);
		safeClickByXpath(yesDeleteButtonL);
		BaseSetup.logInfo("YesDelete button clicked");
	}

	public void validateDeleteFun(String usernameValue) throws Exception {
		safeImplicitWait(LONGWAIT);
		scrollToEndOfThePage();
		takeFullPageScreenshot("Validate Delete Fun");
		BaseSetup.logPass("Delete fun is working expected");
	}

	public void getToasterMessage() throws Exception {
		// safeNeedToWait(VERYSHORTWAIT);
		Thread.sleep(2500);
		takeElementScreenshot(toasterMessageL, "toastermessage");
		// String toastermessage = safeGetText(toasterMessageL);
		// System.out.println(toastermessage);

	}

}