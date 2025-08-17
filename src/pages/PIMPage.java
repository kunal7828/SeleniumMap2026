package pages;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

import common.BaseSetup;
import common.WebActions;
public class PIMPage extends WebActions {
	WebDriver driver;
	
	public PIMPage() {
		this.driver=BaseSetup.driver;
	BaseSetup baseSetup=new BaseSetup();
		this.driver=baseSetup.driver;
		
	}
	
	
	String PIMLeftPenalLoc="//span[text()='PIM']";
	String PIMPageLoc="//h6[text()='PIM']";
	String PIMAddButtonLoc="//button[text()= ' Add ']";
	String employeeFullNameLoc="//label[text()='Employee Full Name']";
	String employeeFirstNameLoc="//input[@name='firstName']";
	String employeemiddleNameLoc="//input[@name='middleName']";
	String employeeLastNameLoc="//input[@name='lastName']";
	String enterEmployeeIdLoc="//label[text()='Employee Id']//following::input[1]";
	String createLoginDetailsLoc="//p[text()='Create Login Details']";
	String clickCreateLoginDetailsLoc="//span[@class='oxd-switch-input oxd-switch-input--active --label-right']";
	String userNameLoc="//label[text()='Username']//following::input[1]";
	String statusLoc="//label[text()='Status']//following::div[2]";
	String enterPasswordLoc="//label[text()='Password']//following::div[1]";
	String enterConformPasswordLoc="//label[text()='Confirm Password']//following::div[1]";
	String clickonSaveButtonLoc="//button[text()=' Save ']";
	String employeeUserNameLoc="//label[text()='Employee Name']//following::input[1]";
	String employeeIdLoc="//label[text()='Employee Id']//following::input[1]";
	
	
	
	String employementStatusLoc="//label[text()='Employment Status']//following::div[1]";
	String employementStatusDropDownLoc="//span[text()='Full-Time Contract']";
	String includeLoc="//label[text()='Include']//following::div[4]";
	//String includeDropDwonLoc="//span[text()='Current and Past Employees']";
	
	
	String supervisorNameLoc="//label[text()='Supervisor Name']//following::input[1]";
	//String selectsupervisorNameLoc=""
	String jobTitleLoc="//label[text()='Job Title']//following::i[1]";
	String jobTitleDropDownLoc="//span[text()='Account Assistant']";
	
	String subTiUnitLoc="//label[text()='Sub Unit']//following::div[4]";
	String subUnitDropDownLoc="//span[text()='OrangeHRM']";
	String clickOnSearchButtonLoc="//button[text()=' Search ']";
	
	
	
	
	
	public void clickOnPIMTab() throws Exception
	{
		safeExplicitWaitVisibilityOfElement(PIMLeftPenalLoc, 10);
		safeClick(PIMLeftPenalLoc);
		safeClick(PIMPageLoc);
		Reporter.log("PIM clicked successfully.", true);
	}
	public void clickOnPIMAddButtonUnderPIM() throws Exception
	{
		safeExplicitWaitVisibilityOfElement(PIMAddButtonLoc, 10);
		safeClick(PIMAddButtonLoc);
		Reporter.log("Add button clicked successfully.", true);
	}
	public void enterEmployeefullname() throws Exception {
		safeExplicitWaitPresenceOfElement(employeeFullNameLoc, 10);
		safeClick(employeeFullNameLoc);
		Reporter.log("Employee Full Name click successfully.",true);
	}
	public void enterFirstName() throws Exception {
		safeExplicitWaitPresenceOfElement(employeeFirstNameLoc, 10);
		safeType(employeeFirstNameLoc, "vaishali");
		Reporter.log("enter employee first name successfully.",true);
	}
	public void enterMiddleName() throws Exception {
		safeExplicitWaitPresenceOfElement(employeemiddleNameLoc, 10);
		safeType(employeemiddleNameLoc, "sss");
		Reporter.log("enter employee Middle name successfully.",true);
	}
	public void enterLastName() throws Exception {
		safeExplicitWaitPresenceOfElement(employeeLastNameLoc, 10);
		safeType(employeeLastNameLoc, "Rathod");
		Reporter.log("enter employee Last name successfully.",true);
	}
	
	public void enterEmployeeID() throws Exception {
		safeExplicitWaitPresenceOfElement(enterEmployeeIdLoc, 10);
		safeType(enterEmployeeIdLoc, "0530");
		Reporter.log("enter employeeID successfully.",true);
	}
	public void clickCreateLoginDetails () throws Exception {
		safeExplicitWaitPresenceOfElement(createLoginDetailsLoc, 10);
		safeClick(createLoginDetailsLoc);
		Reporter.log("Click create login Detail successfully.",true);
	}
	public void clickCreateLoginDetailsLoc () throws Exception {
		safeExplicitWaitPresenceOfElement(clickCreateLoginDetailsLoc, 10);
		safeClick(clickCreateLoginDetailsLoc);
		Reporter.log("click Create Login Details successfully.",true);
	}
	public void enterUserName() throws Exception {
		safeExplicitWaitPresenceOfElement(userNameLoc, 10);
		safeType(userNameLoc, "vaishali");
		Reporter.log("enter user name successfully.",true);
	}
	public void selectStatus() throws Exception{
		safeExplicitWaitPresenceOfElement(statusLoc, 10);
		safeClick(statusLoc);
		Reporter.log("Select status successfully.", true);
		
	}
	public void enterPassword() throws Exception {
		safeExplicitWaitPresenceOfElement(enterPasswordLoc, 10);
		safeType(enterPasswordLoc, "vaishali123");
		Reporter.log("enter Password successfully.",true);
	}
	public void enterConformPassword () throws Exception {
		safeExplicitWaitPresenceOfElement(enterConformPasswordLoc, 10);
		safeType(enterConformPasswordLoc, "vaishali123");
		Reporter.log("enter employee first name successfully.",true);
	}
	public void clickOnSaveButton() throws Exception{
		safeExplicitWaitPresenceOfElement(clickonSaveButtonLoc, 10);
		safeClick(clickonSaveButtonLoc);
		Reporter.log("click on save button successfully.",true);
	}
	public void enterEmployeeUserName () throws Exception
	{
		safeExplicitWaitVisibilityOfElement(employeeUserNameLoc, 10);
		safeType(employeeUserNameLoc, "vaishali123");
		Reporter.log(" enter employee name successfully.", true);
	}
	public void enterEmployeeId () throws Exception
	{
		safeExplicitWaitVisibilityOfElement(employeeIdLoc, 10);
		safeType(employeeIdLoc, "0530");
		Reporter.log("enter employee id successfully.", true);
	}
	public void clickEmployementStatus () throws Exception
	{
		safeExplicitWaitVisibilityOfElement(employementStatusLoc, 10);
		safeClick(employementStatusLoc);
		Reporter.log("clicked employee status successfully.", true);
	}
	public void clickEmployementStatusdropdown () throws Exception
	{
		safeExplicitWaitVisibilityOfElement(employementStatusDropDownLoc, 10);
		safeClick(employementStatusDropDownLoc);
		Reporter.log("clicked employee status successfully.", true);
	}
	
	public void clickInclude () throws Exception
	{
		safeExplicitWaitVisibilityOfElement(includeLoc, 20);
		safeClick(includeLoc);
		Reporter.log("clicked include successfully.", true);
	}
	/*public void selectIncludeDropDown () throws Exception
	{
		safeExplicitWaitVisibilityOfElement(includeDropDwonLoc, 20);
		safeClick(includeDropDwonLoc);
		Reporter.log("select include dropdown successfully.", true);
	}*/
	
	public void enterSupervisorName () throws Exception
	{
		safeExplicitWaitVisibilityOfElement(supervisorNameLoc, 10);
		safeType(supervisorNameLoc, "T");
		Reporter.log(" clicked supervisor successfully.", true);
	}
	public void clickJobTitle() throws Exception
	{
		safeExplicitWaitVisibilityOfElement(jobTitleLoc, 20);
		safeClick(jobTitleLoc);
		Reporter.log(" clicked job titlt successfully.", true);
	}
	public void selectJobTitleDropDown() throws Exception
	{
		safeExplicitWaitVisibilityOfElement(jobTitleDropDownLoc, 20);
		safeClick(jobTitleDropDownLoc);
		Reporter.log(" select job title dropdown successfully.", true);
	}
	
	public void clickSubUnit () throws Exception
	{
		safeExplicitWaitVisibilityOfElement(subTiUnitLoc, 10);
		safeClick(subTiUnitLoc);
		Reporter.log("clicked Sub Title successfully.", true);
	}
	public void selctSubUnitDropDown () throws Exception
	{
		safeExplicitWaitVisibilityOfElement(subUnitDropDownLoc, 10);
		safeClick(subUnitDropDownLoc);
		Reporter.log("Select SubUnit dropdown successfully.", true);
	}
	
	public void clickOnSearchButton () throws Exception
	{
		safeExplicitWaitVisibilityOfElement(clickOnSearchButtonLoc, 10);
		safeClick(clickOnSearchButtonLoc);
		Reporter.log("Search clicked successfully.", true);
	}
	
	
}	
	
	


