package tests;

import org.testng.annotations.Test;

import common.BaseSetup;
import pages.AdminPage;

public class AdminTest extends BaseSetup {
  @Test(enabled= true, priority=1)
  public void verifyAddUserFun() throws Exception {
	  AdminPage adminPage=new AdminPage();
	  adminPage.clickOnAdminTab();
	  adminPage.clickOnAddButtonUnderUM();
	  adminPage.clickOnUserRole();
	  adminPage.clickOnStatus();
	  adminPage.clickOnEmployeeName();
	  adminPage.enterUserNameUnderAddPage();
	  adminPage.enterPassowrd();
	  adminPage.enterConfirmPassword();
	  adminPage.clickOnSaveButton();
	  
  }
  
  
  @Test(enabled = true, priority=2)
  public void verifySearchUserFun() throws Exception {
	  AdminPage adminPage=new AdminPage();
	//  adminPage.clickOnAdmin();
         adminPage.enterUsernameInSearchPanel("username");
	  

	
  }
  @Test(enabled = true, priority=3)
  public void verifyUpdateUserFun() throws Exception {
	  AdminPage adminPage=new AdminPage();
	  adminPage.clickOnEditButton();
	  adminPage.clickOnEnterUserRole();
	  adminPage.enterUserRole();
	  adminPage.clickOnEditSaveButton();
	 
  }
  @Test(enabled = true, priority=4)
  public void verifyDeleteUserFun() throws Exception {
	  AdminPage adminPage=new AdminPage();
	  adminPage.clickUserNameLoc();
	  adminPage.clickOnSearchUserName();
	  adminPage.clickOnDeleteButton();
	  adminPage.clickonConfirmDelete();
	  
	  
	  
  }
  
 
}
