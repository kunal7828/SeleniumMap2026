package pages;

import java.io.IOException;

import org.testng.Reporter;

import common.BaseSetup;
import common.SafeAction;

public class HRMPimPage extends SafeAction {

	String pimTabL = "//span[text()='PIM']";
	String pimHeaderL = "//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']";

	// Add Employee
	String addButtonL = "//button[text()=' Add ']";
	String addButtonValidateL = "//h6[text()='Add Employee']";
	String employeeFullNameLabelValidateL = "//label[text()='Employee Full Name']";

	String getAttribute = "placeholder";

	String employeeFirstNameL = "//label[text()='Employee Full Name']//following::input[1]";
	String employeeMiddleNameL = "//label[text()='Employee Full Name']//following::input[2]";
	String employeeLastNameL = "//label[text()='Employee Full Name']//following::input[3]";

	String employeeIdLableValidateL = "//label[text()='Employee Id']";

	String createLoginDetailsL = "//p[text()='Create Login Details']//following::span[1]";

	String userNameL = "//label[text()='Username']//following::input[1]";

	String passwordL = "//label[text()='Username']//following::input[4]";

	String confirmPasswordLocator = "//label[text()='Username']//following::input[5]";

	String saveButtonAddEmployeeLocator = "//button[text()=' Save ']";

	// Personal Detail
	String otherIdL = "//label[text()='Other Id']//following::input[1]";

	String driversLicenseNumberL = "//label[text()='Other Id']//following::input[2]";

	String licenseExpiryDateClick = "//label[text()='Other Id']//following::input[3]";
	String licenseExpiryDateYearClick = "//p[text()='2024']";
	String licenseExpiryDateYearSelect = "//ul[@class='oxd-calendar-dropdown'and@role='menu']//child::li[text()='2024']";
	String licenseExpiryDateMonthClick = "//div[@class='oxd-calendar-selector-month-selected']//child::i";
	String licenseExpiryDateMonthSelect = "//ul[@class='oxd-calendar-dropdown'and@role='menu']//child::li[12]";
	String licenseExpiryDateDaySelect = "//div[@class=\"oxd-calendar-date\"and text()='30']";
	String nationalityL = "//label[text()='Nationality']//following::div[5]";
	String nationalityIndian = "//span[text()='Indian']";
	String maritalStatusL = "//label[text()='Marital Status']//following::div[4]";
	String maritalStatusSingleL = "//span[text()='Single']";
	String maritalStatusMarriedL = "//span[text()='Married']";
	String maritalStatusOtherL = "//span[text()='Other']";
	String dobL = "//label[text()='Date of Birth']//following::input[1]";

	String genderMaleL = "//label[text()='Male']";
	String genderFemaleL = "//label[text()='Female']";
	String militaryServiceL = "//label[text()='Military Service']//following::input[1]";
	String personalDetailsSaveButtonL = "//p[text()=' * Required']//following::button[1]";

	String bloodTypeL = "//label[text()='Blood Type']//following::div[4]";
	String bloodTypeABpositive = "//label[text()='Blood Type']//following::div[6]//following-sibling::span[text()='AB+']";
	String saveButtonCustomFieldsL = "//p[text()=' * Required']//following::button[2]";
	String employeeNameInSearchBarL = "//label[text()='Employee Name']//following::input[1]";
	String searchButtonL = "//button[text()=' Search ']";
	String searchValidateL = "//span[text()='(1) Record Found']";
	String updateButtonL = "//div[text()='Actions']//following::button[1]";
	String deleteButtonL = "//div[text()='Actions']//following::button[2]";
	String yesDeleteButtonL = "//button[text()=' Yes, Delete ']";
	String employeeListL = "//a[text()='Employee List']";

	public void clickOnPIM() {
		safeExplicitWaitVisibilityOfElement(pimTabL, NORMALWAIT);
		safeClickByXpath(pimTabL);
		BaseSetup.logInfo("PIM clicked successfully");
	}

	public void validatePim() throws IOException {
		takeFullPageScreenshot("PimPage");
	}

	public void clickOnAdd() {
		safeExplicitWaitVisibilityOfElement(addButtonL, NORMALWAIT);
		safeClickByXpath(addButtonL);

		BaseSetup.logInfo("Add clicked successfully");
	}

	public void employeeFirstNameGetPlaceholder() {
		safeExplicitWaitVisibilityOfElement(employeeFirstNameL, NORMALWAIT);
		String firstNamePlaceholde = safeGetAttribute(employeeFirstNameL, getAttribute);
		System.out.println(firstNamePlaceholde);

	}

	public void employeeMiddleNameGetPlaceholder() {
		String middleNamePlaceholde = safeGetAttribute(employeeMiddleNameL, getAttribute);
		System.out.println(middleNamePlaceholde);
	}

	public void employeeLastNameGetPlaceholder() {
		String lastNamePlaceholde = safeGetAttribute(employeeLastNameL, getAttribute);
		System.out.println(lastNamePlaceholde);
	}

	public void enterEmployeeFirstName(String employeeFirstNameValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(employeeFirstNameL, NORMALWAIT);
		safeType(employeeFirstNameL, employeeFirstNameValue);
		BaseSetup.logInfo("Employee firstname entered successfully");
	}

	public void enterEmployeeMiddleName(String employeeMiddleNameValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(employeeMiddleNameL, NORMALWAIT);
		safeType(employeeMiddleNameL, employeeMiddleNameValue);
		BaseSetup.logInfo("Employee middlename entered successfully");
	}

	public void enterEmployeeLastName(String employeeLastNameValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(employeeLastNameL, NORMALWAIT);
		safeType(employeeLastNameL, employeeLastNameValue);
		BaseSetup.logInfo("Employee lastname entered successfully");
	}

	public void clickOnCreateLoginDetails() throws Exception {
		safeExplicitWaitVisibilityOfElement(createLoginDetailsL, NORMALWAIT);
		safeClickByXpath(createLoginDetailsL);
		BaseSetup.logInfo("Create LoginDetails clicked successfully");
	}

	public void enterEmployeeUserName(String usernameValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(userNameL, NORMALWAIT);
		safeType(userNameL, usernameValue);
		BaseSetup.logInfo("Enter employee's username successfully");
	}

	public void enterPassword(String passwordValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(passwordL, NORMALWAIT);
		safeType(passwordL, passwordValue);
		BaseSetup.logInfo("Password entered successfully");
	}

	public void enterConfirmPassword(String confirmPasswordValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(confirmPasswordLocator, NORMALWAIT);
		safeType(confirmPasswordLocator, confirmPasswordValue);
		BaseSetup.logInfo("Confirm password entered successfully");
	}

	public void clickOnAddEmployeeSaveButton() throws Exception {
		safeExplicitWaitVisibilityOfElement(saveButtonAddEmployeeLocator, NORMALWAIT);
		safeClickByXpath(saveButtonAddEmployeeLocator);
		BaseSetup.logInfo("Add Employee's SaveButton clicked successfully");
	}

	public void enterOtherid(String otherIdValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(otherIdL, LONGWAIT);
		safeType(otherIdL, otherIdValue);
		BaseSetup.logInfo("Otherid entered successfully");

	}

	public void enterDriverLicenseNumber(String driversLicenseNumberValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(driversLicenseNumberL, LONGWAIT);
		safeType(driversLicenseNumberL, driversLicenseNumberValue);
		BaseSetup.logInfo("Driver's license number entered successfully");
	}

	public void selectLicenseExpiryDate() throws Exception {

		safeExplicitWaitVisibilityOfElement(licenseExpiryDateClick, LONGWAIT);
		safeClickByXpath(licenseExpiryDateClick);

		safeExplicitWaitVisibilityOfElement(licenseExpiryDateYearClick, LONGWAIT);
		safeClickByXpath(licenseExpiryDateYearClick);

		safeExplicitWaitVisibilityOfElement(licenseExpiryDateYearSelect, LONGWAIT);
		safeClickByXpath(licenseExpiryDateYearSelect);

		safeExplicitWaitVisibilityOfElement(licenseExpiryDateMonthClick, LONGWAIT);
		safeClickByXpath(licenseExpiryDateMonthClick);

		safeExplicitWaitVisibilityOfElement(licenseExpiryDateMonthSelect, LONGWAIT);
		safeClickByXpath(licenseExpiryDateMonthSelect);

		safeExplicitWaitVisibilityOfElement(licenseExpiryDateDaySelect, SHORTWAIT);
		safeClickByXpath(licenseExpiryDateDaySelect);

		BaseSetup.logInfo("License expiry date selected successfully");

	}

	public void selectNationality() throws Exception {
		safeNeedToWait(SHORTWAIT);
		safeExplicitWaitVisibilityOfElement(nationalityL, NORMALWAIT);
		safeClickByXpath(nationalityL);
		safeExplicitWaitVisibilityOfElement(nationalityIndian, NORMALWAIT);
		safeClickByXpath(nationalityIndian);
		BaseSetup.logInfo("Nationality selected successfully");
	}

	public void selectMaritalStatus() throws Exception {
		safeExplicitWaitVisibilityOfElement(maritalStatusL, NORMALWAIT);
		safeClickByXpath(maritalStatusL);
		safeExplicitWaitVisibilityOfElement(maritalStatusSingleL, NORMALWAIT);
		safeClickByXpath(maritalStatusSingleL);
		BaseSetup.logInfo("Marital status selected successfully");
	}

	public void enterDOB(String dobValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(dobL, NORMALWAIT);
		safeType(dobL, dobValue);
		BaseSetup.logInfo("DOB entered successfully");
	}

	public void selectGender() throws Exception {
		safeExplicitWaitVisibilityOfElement(genderMaleL, NORMALWAIT);
		safeClickByXpath(genderMaleL);
		BaseSetup.logInfo("Male gender selected successfully");
	}

	public void clickOnPersonalDetailSaveButton() {
		safeExplicitWaitVisibilityOfElement(personalDetailsSaveButtonL, NORMALWAIT);
		safeClickByXpath(personalDetailsSaveButtonL);
		BaseSetup.logInfo("Personal detail's save button clicked successfully");
	}

	public void clickOnEmployeeList() {
		safeExplicitWaitVisibilityOfElement(employeeListL, NORMALWAIT);
		safeClickByXpath(employeeListL);
		BaseSetup.logInfo("Employee list clicked successfully");
	}

	public void searchEmployeeName(String searchEmployeeNameValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(employeeNameInSearchBarL, NORMALWAIT);
		safeType(employeeNameInSearchBarL, searchEmployeeNameValue);
		BaseSetup.logInfo("Employee name entered successfully");
	}

	public void searchButtonClick() {
		safeExplicitWaitVisibilityOfElement(searchButtonL, NORMALWAIT);
		safeClickByXpath(searchButtonL);
		BaseSetup.logInfo("Search button clicked successfully");
	}

	public void searchValidate() throws Exception {
		safeExplicitWaitVisibilityOfElement(searchValidateL, NORMALWAIT);
		safeValidationIsDisplayed(searchValidateL);
		safeImplicitWait(NORMALWAIT);
		takeFullPageScreenshot("SearchValidate");
		BaseSetup.logInfo("Search validated successfully");
	}

	public void clickOnUpdateButton() throws Exception {
		safeExplicitWaitVisibilityOfElement(updateButtonL, NORMALWAIT);
		safeClickByXpath(updateButtonL);
		BaseSetup.logInfo("Update button clicked successfully");
	}

	public void updateOtherId(String updatedOtherIdValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(otherIdL, NORMALWAIT);
		safeType(otherIdL, updatedOtherIdValue);
		BaseSetup.logInfo("Otherid entered successfully");
	}

	public void updateMaritalStatus() throws Exception {
		safeExplicitWaitVisibilityOfElement(maritalStatusL, NORMALWAIT);
		safeClickByXpath(maritalStatusL);
		safeExplicitWaitVisibilityOfElement(maritalStatusMarriedL, NORMALWAIT);
		safeClickByXpath(maritalStatusMarriedL);
		BaseSetup.logInfo("Marital status entered successfully");
	}

	public void clickOnDelete() throws Exception {
		safeExplicitWaitVisibilityOfElement(deleteButtonL, NORMALWAIT);
		safeClickByXpath(deleteButtonL);
		BaseSetup.logInfo("Delete button clicked successfully");
	}

	public void clickOnYesDelete() throws Exception {
		safeExplicitWaitPresenceOfElement(yesDeleteButtonL, NORMALWAIT);
		safeClickByXpath(yesDeleteButtonL);
		BaseSetup.logInfo("Yes Delete button clicked successfully");
	}
}