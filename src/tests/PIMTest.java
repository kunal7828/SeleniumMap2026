package tests;

import org.testng.annotations.Test;

import common.BaseSetup;
import pages.PIMPage;

public class PIMTest  extends BaseSetup{
  @Test(enabled= false, priority = 1)
  public void VerifyAddUserFun() throws Exception {
	  PIMPage PIMPage=new PIMPage();
	  PIMPage.clickOnPIMTab();
	  PIMPage.clickOnPIMAddButtonUnderPIM();
	  PIMPage.enterEmployeefullname();
	  PIMPage.enterFirstName();
	  PIMPage.enterMiddleName();
	  PIMPage.enterLastName();
	  PIMPage.enterEmployeeID();
	  PIMPage.clickCreateLoginDetails();
	  PIMPage.clickCreateLoginDetailsLoc();
	  PIMPage.enterUserName();
	  PIMPage.selectStatus();
	  PIMPage.enterConformPassword();
	  PIMPage.clickOnSaveButton();
  }
  
  @Test(enabled= true, priority=2)
  public void VerifySearchUserFun() throws Exception {
	  PIMPage PIMPage=new PIMPage();
	  PIMPage.clickOnPIMTab();
	  PIMPage.enterEmployeeUserName();
	  PIMPage.enterEmployeeId();
	  PIMPage.clickEmployementStatus();
	  PIMPage.clickEmployementStatusdropdown();
	  PIMPage.clickInclude();
	 // PIMPage.selectIncludeDropDown();
	  PIMPage.enterSupervisorName();
	 // PIMPage.clickEmployementStatusdropdown();
	  PIMPage.clickJobTitle();
	  PIMPage.selectJobTitleDropDown();
	  PIMPage.clickSubUnit();
	  PIMPage.selctSubUnitDropDown();
	  PIMPage.clickOnSearchButton();
	  
	  
	  
  }
	
  
}
