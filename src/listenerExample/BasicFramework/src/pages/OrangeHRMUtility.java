package pages;

import org.testng.Assert;

import common.BaseSetup;
import common.SafeAction;

public class OrangeHRMUtility extends SafeAction {
	/*
	 * String usernameL = "//label[text()='Username']//following::input[1]"; String
	 * passwordL = "//label[text()='Password']//following::input[1]"; String
	 * confirmPasswordL = "//label[text()='Confirm Password']//following::input";
	 * String addButtonL =
	 * "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']";
	 * String userNameInSearchBarL =
	 * "//h5[text()='System Users']//following::input[1]"; String employeeNameL =
	 * "//input[@placeholder='Type for hints...']"; String searchButtonL =
	 * "//button[text()=' Search ']"; String cancelButtonL =
	 * "//button[text()=' Cancel ']"; String saveButtonL =
	 * "//button[text()=' Save ']"; String updateButtonL =
	 * "//div[text()='Username']//following::button[2]"; String deleteButtonL =
	 * "//div[text()='Username']//following::button[1]"; String yesDeleteButtonL =
	 * "//button[text()=' Yes, Delete ']"; String validateHeaderL =
	 * "//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']";
	 * String validateSearchL = "//div[text()='Actions']//following::div[8]";
	 * 
	 * 
	 * 
	 * public void enterUsername(String userNameValue) { safeType(usernameL,
	 * userNameValue); }
	 * 
	 * public void enterPassword(String passwordValue) { safeType(passwordL,
	 * passwordValue); }
	 * 
	 * 
	 * public void enterConfirmPassword(String confirmPasswordValue) throws
	 * Exception { safeExplicitWaitVisibilityOfElement(confirmPasswordL,
	 * NORMALWAIT); safeType(confirmPasswordL, confirmPasswordValue);
	 * 
	 * }
	 * 
	 * public void clickOnAdd() { safeClickByXpath(addButtonL); }
	 * 
	 * public void enterEmployeeName(String employeeNameValue) throws Exception {
	 * safeExplicitWaitVisibilityOfElement(employeeNameL, NORMALWAIT);
	 * safeType(employeeNameL, employeeNameValue); }
	 * 
	 * public void clickOnSave() throws Exception { //safeExplicitWait(saveButtonL,
	 * NORMALWAIT); safeNeedToWait(VERYVERYSHORTWAIT);
	 * safeClickByXpath(saveButtonL);
	 * 
	 * }
	 * 
	 * public void searchUserName(String usernameValue) throws Exception { //
	 * safeExplicitWait(userNameInSearchBarL, NORMALWAIT); //
	 * safeImplicitWait(NORMALWAIT); safeNeedToWait(VERYVERYSHORTWAIT);
	 * safeType(userNameInSearchBarL, usernameValue); }
	 * 
	 * public void clickOnSearchButton() throws Exception { //
	 * safeExplicitWait(searchButtonL, NORMALWAIT); safeImplicitWait(NORMALWAIT);
	 * safeClickByXpath(searchButtonL); }
	 * 
	 * public void validateSearch(String username) throws Exception {
	 * safeExplicitWaitVisibilityOfElement(validateSearchL, NORMALWAIT); String
	 * actualuserName = safeGetText(validateSearchL);
	 * Assert.assertEquals(actualuserName, username); }
	 * 
	 * public void clickOnUpdate() throws Exception {
	 * safeExplicitWaitVisibilityOfElement(updateButtonL, NORMALWAIT);
	 * safeClickByXpath(updateButtonL); }
	 * 
	 * 
	 * public void clickOnDelete() throws Exception { //
	 * safeExplicitWait(deleteButtonL, NORMALWAIT); safeImplicitWait(NORMALWAIT);
	 * safeClickByXpath(deleteButtonL); }
	 * 
	 * public void clickOnYesDelete() throws Exception { //
	 * safeExplicitWait(yesDeleteButtonL, NORMALWAIT);
	 * safeNeedToWait(VERYSHORTWAIT); safeImplicitWait(NORMALWAIT);
	 * safeClickByXpath(yesDeleteButtonL); }
	 * 
	 */

	public void clickOnButton(String buttonName) {
		String locator = "//button[text()='" + buttonName + "']";
		safeClickByXpath(locator);
		BaseSetup.logInfo("Clicked on button: " + buttonName);
	}

	public void enterTextInTB(String label, String value) {
		String locator = "//label[text()='" + label + "']//following::input[1]";
		safeType(locator, value);

	}

	public void selectDropDown(String label, String dropDownValue) {
		String dropDownLocator = "//label[text()='" + label + "']//following::i[1]";
		String dropDownValueLocator = "//span[text()='" + dropDownValue + "']";

		safeClickByXpath(dropDownLocator);
		safeClickByXpath(dropDownValueLocator);

	}

}