package pages;

import common.BaseSetup;

public class HRMLeavePage extends OrangeHRMUtility {
	String leaveTabL = "//span[text()='Leave']";
	String applyTabL = "//a[text()='Apply']";
	String leaveListTabL = "//a[text()='Leave List']";
	String leaveTypeL = "//label[text()='Leave Type']//following::div[5]";
	String fromDateL = "//label[text()='From Date']//following::input[1]";
	String clearButtonL = "//div[text()='Clear']";
	String saveButtonL = "//button[text()=' Save ']";
	String toDateL = "//label[text()='To Date']//following::input[1]";
	String commentsL = "//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']";
	String applyButtonL = "//button[text()=' Apply ']";
	String showLeaveWithStatus = "//label[text()='Show Leave with Status']//following::div[5]";
	String leaveTypeCANFMLAL = "//span[text()='CAN - FMLA']";
	String searchButtonL = "//button[text()=' Search ']";
	String threeDotsL = "//i[@class='oxd-icon bi-three-dots-vertical']";
	String addCommentL = "//ul[@class='oxd-dropdown-menu']//child::li[1]";
	String viewLeaveDetailsL = "//ul[@class='oxd-dropdown-menu']//child::li[2]";
	String backButtonL = "//button[text()=' Back ']";
	String viewPIMInfoL = "//ul[@class='oxd-dropdown-menu']//child::li[3]";
	String cancelLeaveL = "//ul[@class='oxd-dropdown-menu']//child::li[4]";
	String leaveRequestDetailsL = "//h6[text()='Leave Request Details']";
	String personalDetailsL = "//h6[text()='Personal Details']";
	String myLeaveL = "//a[text()='My Leave']";
	String myLeaveListL = "//h5[text()='My Leave List']";
	String listContainerL = "//div[@class='orangehrm-paper-container']";

	public void clickOnLeaveTab() {
		safeClickByXpath(leaveTabL);
		BaseSetup.logInfo("Leave tab clicked successfully");
	}

	public void validateLeaveTab() {
		safeExplicitWaitVisibilityOfElement(leaveListTabL, NORMALWAIT);
		safeValidationIsDisplayed(leaveListTabL);
		BaseSetup.logPass("Leave tab validated successfully");
	}

	public void clickOnApplyTab() {
		safeExplicitWaitVisibilityOfElement(applyTabL, NORMALWAIT);
		safeClickByXpath(applyTabL);
		BaseSetup.logInfo("Apply Tab clicked successfully");
	}

	public void selectCanFmlalLeaveType() {
		safeExplicitWaitVisibilityOfElement(leaveTabL, NORMALWAIT);
		safeClickByXpath(leaveTypeL);
		safeExplicitWaitVisibilityOfElement(leaveTypeCANFMLAL, NORMALWAIT);
		safeClickByXpath(leaveTypeCANFMLAL);
		BaseSetup.logInfo("Leave type CANFMLA selected successfully");
	}

	public void enterFromDate(String fromDateValue) {
		safeExplicitWaitVisibilityOfElement(fromDateL, NORMALWAIT);
		safeClickByXpath(fromDateL);
		safeExplicitWaitVisibilityOfElement(clearButtonL, NORMALWAIT);
		safeClickByXpath(clearButtonL);
		safeExplicitWaitVisibilityOfElement(fromDateL, NORMALWAIT);
		safeType(fromDateL, fromDateValue);
		BaseSetup.logInfo("From Date entered successfully");
	}

	public void enterToDate(String toDateValue) {
		safeExplicitWaitVisibilityOfElement(toDateL, NORMALWAIT);
		safeClickByXpath(toDateL);
		safeExplicitWaitVisibilityOfElement(clearButtonL, NORMALWAIT);
		safeClickByXpath(clearButtonL);
		safeExplicitWaitVisibilityOfElement(fromDateL, NORMALWAIT);
		safeType(toDateL, toDateValue);
		BaseSetup.logInfo("To Date entered successfully");
	}

	public void enterComments(String commentsValue) {
		safeExplicitWaitVisibilityOfElement(commentsL, NORMALWAIT);
		safeType(commentsL, commentsValue);
		BaseSetup.logInfo("Comments entered successfully");
	}

	public void clickOnApplyButton() {
		safeExplicitWaitVisibilityOfElement(applyButtonL, NORMALWAIT);
		safeClickByXpath(applyButtonL);
		BaseSetup.logInfo("Apply button clicked successfully");
	}

	public void validateApplyLeave() {
		safeExplicitWaitVisibilityOfElement(myLeaveL, NORMALWAIT);
		safeClickByXpath(myLeaveL);
		safeExplicitWaitVisibilityOfElement(myLeaveListL, NORMALWAIT);
		safeValidationIsDisplayed(myLeaveListL);
		scrollToEndOfThePage();
		takeFullPageScreenshot("Validate Apply Leave");
		BaseSetup.logPass("Apply leave validated successfully");
	}

	public void clickOnLeaveListTab() {
		safeExplicitWaitVisibilityOfElement(leaveTabL, NORMALWAIT);
		safeClickByXpath(leaveListTabL);
		safeExplicitWaitVisibilityOfElement(fromDateL, NORMALWAIT);
		BaseSetup.logInfo("Leave List tab clicked successfully");
	}

	public void clickOnSearch() {
		safeExplicitWaitPresenceOfElement(searchButtonL, NORMALWAIT);
		safeClickByXpath(searchButtonL);
		BaseSetup.logInfo("Search button clicked successfully");
	}

	public void validateLeaveListTab() {
		safeExplicitWaitVisibilityOfElement(listContainerL, NORMALWAIT);
		safeValidationIsDisplayed(listContainerL);
		takeElementScreenshot(listContainerL, "Validate Leave List ");
		BaseSetup.logPass("Leave list validated successfully");
	}

	public void clickOnThreeDots() {
		safeImplicitWait(NORMALWAIT);
		safeExplicitWaitVisibilityOfElement(threeDotsL, NORMALWAIT);
		safeClickByXpath(threeDotsL);
		BaseSetup.logInfo("Three dots clicked successfully");
	}

	public void cliclOnAddComment() {
		safeExplicitWaitVisibilityOfElement(addCommentL, NORMALWAIT);
		safeClickByXpath(addCommentL);
		BaseSetup.logInfo("Add Comments clicked successfully");
	}

	public void clickOnSaveButton() {
		safeExplicitWaitVisibilityOfElement(saveButtonL, NORMALWAIT);
		safeClickByXpath(saveButtonL);
		safeImplicitWait(NORMALWAIT);
		BaseSetup.logInfo("Save button clicked successfully");
	}

	public void clickOnViewLeaveDetails() {
		safeExplicitWaitVisibilityOfElement(viewLeaveDetailsL, LONGWAIT);
		safeClickByXpath(viewLeaveDetailsL);
		BaseSetup.logInfo("View leave details button clicked successfully");

	}

	public void validateViewLeaveDetails() {
		safeExplicitWaitVisibilityOfElement(leaveRequestDetailsL, NORMALWAIT);
		takeElementScreenshot(listContainerL, "validateLeaveDetails");
		BaseSetup.logPass("View leave details validated successfully");
	}

	public void clickOnBackButton() {
		safeExplicitWaitVisibilityOfElement(backButtonL, NORMALWAIT);
		safeClickByXpath(backButtonL);
		BaseSetup.logInfo("Back button clicked successfully");
	}

	public void clickOnViewPIMInfo() {
		safeExplicitWaitVisibilityOfElement(viewPIMInfoL, NORMALWAIT);
		safeClickByXpath(viewPIMInfoL);
		BaseSetup.logInfo("View PIM Info clicked successfully");
	}

	public void navigateToBack() {
		safeNavigateToBack();
		BaseSetup.logInfo("Navigated on back page successfully");
	}

	public void clickOnCancelLeave() {
		safeExplicitWaitVisibilityOfElement(cancelLeaveL, NORMALWAIT);
		safeClickByXpath(cancelLeaveL);
		BaseSetup.logInfo("Cancel leave clicked successfully");
	}

	public void validateCancelLeave() {
		safeExplicitWaitVisibilityOfElement(searchButtonL, LONGWAIT);
		safeClickByXpath(searchButtonL);
		safeExplicitWaitVisibilityOfElement(listContainerL, LONGWAIT);
		takeElementScreenshot(listContainerL, "Validate cancel leave");
		BaseSetup.logPass("Cancel leave validated successfully ");
	}
}
