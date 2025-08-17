package pages;

import common.BaseSetup;

public class HRMRecruitmentPage extends OrangeHRMUtility {

	String recruitmentTabL = "//span[text()='Recruitment']";
	String addButtonL = "//button[text()=' Add ']";
	String firstNameL = "//label[text()='Full Name']//following::input[1]";
	String middleNameL = "//label[text()='Full Name']//following::input[2]";;
	String lastNameL = "//label[text()='Full Name']//following::input[3]";
	String vacancyL = "//label[text()='Vacancy']//following::div[4]";
	String jobVacancyL = "//label[text()='Job Vacancy']//following::div[4]";
	String seniorQALeadL = "//span[text()='Senior QA Lead']";
	String emailL = "//label[text()='Email']//following::input[1]";
	String contactNumberL = "//label[text()='Email']//following::input[2]";
	String keywordsL = "//label[text()='Email']//following::input[4]";
	String dateOfApplicationL = "//label[text()='Email']//following::input[5]";
	String clearButtonL = "//div[text()='Clear']";
	String notesL = "//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']";
	String consentToKeepDataL = "//input[@type='checkbox']";
	String saveButtonL = "//button[text()=' Save ']";
	String applicationStageContainerL = "//div[@class='orangehrm-card-container']";
	String editButtonL = "//label[text()='Edit']//following::span[1]";
	String softwareEngineerL = "//span[text()='Software Engineer']";
	String yesConfirmL = "//button[text()=' Yes, Confirm ']";

	public void clickOnRecruitmentTab() {
		safeExplicitWaitVisibilityOfElement(recruitmentTabL, NORMALWAIT);
		safeClickByXpath(recruitmentTabL);
		BaseSetup.logInfo("Recruitment Tab clicked successfully");
	}

	public void validateRecruitmentTab() {
		safeExplicitWaitVisibilityOfElement(addButtonL, NORMALWAIT);
		safeValidationIsDisplayed(addButtonL);
		BaseSetup.logPass("Recruitment Tab validated successfully");
	}

	public void clickOnAddButton() {
		safeExplicitWaitVisibilityOfElement(addButtonL, NORMALWAIT);
		safeClickByXpath(addButtonL);
		BaseSetup.logInfo("Add button clicked successfully");
		safeImplicitWait(NORMALWAIT);
	}

	public void enterFirstName(String firstNameValue) {
		safeExplicitWaitVisibilityOfElement(firstNameL, NORMALWAIT);
		safeType(firstNameL, firstNameValue);
		BaseSetup.logInfo("First name entered successfully");
	}

	public void enterMiddleName(String MiddleNameValue) {
		safeExplicitWaitVisibilityOfElement(middleNameL, NORMALWAIT);
		safeType(middleNameL, MiddleNameValue);
		BaseSetup.logInfo("Middle name entered successfully");
	}

	public void enterLastName(String lastNameValue) {
		safeExplicitWaitVisibilityOfElement(lastNameL, NORMALWAIT);
		safeType(lastNameL, lastNameValue);
		BaseSetup.logInfo("Last name entered successfully");
	}

	public void clickOnVacancy() {
		safeExplicitWaitVisibilityOfElement(vacancyL, NORMALWAIT);
		safeClickByXpath(vacancyL);
		BaseSetup.logInfo("Vacancy clicked successfully");
	}

	public void clickOnJobVacancy() {
		safeExplicitWaitVisibilityOfElement(jobVacancyL, NORMALWAIT);
		safeClickByXpath(jobVacancyL);
		BaseSetup.logInfo("Job Vacancy clicked successfully");
	}

	public void selectSeniorQaLeadVacancy() {
		safeExplicitWaitVisibilityOfElement(seniorQALeadL, LONGWAIT);
		safeClickByXpath(seniorQALeadL);
		BaseSetup.logInfo("QA lead vacany selected successfully");
	}

	public void selectSoftwareEngineerVacancy() {
		safeExplicitWaitVisibilityOfElement(softwareEngineerL, NORMALWAIT);
		safeClickByXpath(softwareEngineerL);
		BaseSetup.logInfo("Software Engineer vacany selected successfully");
	}

	public void enterEmail(String emailValue) {
		safeExplicitWaitVisibilityOfElement(emailL, NORMALWAIT);
		safeType(emailL, emailValue);
		BaseSetup.logInfo("Email entered successfully");
	}

	public void enterContactNumber(String contactNumberValue) {
		safeExplicitWaitVisibilityOfElement(contactNumberL, NORMALWAIT);
		safeType(contactNumberL, contactNumberValue);
		BaseSetup.logInfo("Contact NumberL entered successfully");
	}

	public void enterKeywords(String keywordsValue) {
		safeExplicitWaitVisibilityOfElement(keywordsL, NORMALWAIT);
		safeType(keywordsL, keywordsValue);
		BaseSetup.logInfo("keywords entered successfully");
	}

	public void enterDateOfApplication(String DateValue) {
		safeExplicitWaitVisibilityOfElement(dateOfApplicationL, NORMALWAIT);
		safeClickByXpath(dateOfApplicationL);
		safeExplicitWaitVisibilityOfElement(clearButtonL, NORMALWAIT);
		safeClickByXpath(clearButtonL);
		safeType(dateOfApplicationL, DateValue);
		BaseSetup.logInfo("Date Of Application entered successfully");
	}

	public void enterNotes(String notesValue) {
		safeExplicitWaitVisibilityOfElement(notesL, NORMALWAIT);
		safeType(notesL, notesValue);
		BaseSetup.logInfo("Notes entered successfully");
	}

	public void clickOnSaveButton() {
		// safeExplicitWaitVisibilityOfElement(saveButtonL, NORMALWAIT);
		safeClickByXpath(saveButtonL);
		BaseSetup.logInfo("Save button clicked successfully");
	}

	public void validateAddCandidate() {
		safeImplicitWait(LONGWAIT);
		takeElementScreenshot(applicationStageContainerL, "Validate Add Candidate");
		safeImplicitWait(SHORTWAIT);
		BaseSetup.logPass("Add fun candidate validated successfully");
	}

	public void clickOnEditButton() {
		safeImplicitWait(LONGWAIT);
		// safeExplicitWaitVisibilityOfElement(editButtonL, NORMALWAIT);
		safeClickByXpath(editButtonL);
		BaseSetup.logInfo("Edit button clicked successfully");
	}

	public void clickOnYesDeleteButton() {
		safeExplicitWaitVisibilityOfElement(yesConfirmL, NORMALWAIT);
		safeClickByXpath(yesConfirmL);
		BaseSetup.logInfo("Yes Confirm button clicked successfully");
	}

	public void validateEdit() {
		safeImplicitWait(LONGWAIT);
		takeElementScreenshot(applicationStageContainerL, middleNameL);
		BaseSetup.logPass("Edit fun validated successfully");
	}

}
