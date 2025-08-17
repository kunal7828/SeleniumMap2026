package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import common.BaseSetup;
import common.SafeAction;

public class HRMLoginPage extends SafeAction {

	String usernameL = "//input[@name='username']";
	String passwordL = "//input[@name='password']";
	String loginL = "//button[@type='submit']";
	String authenticationMessageL = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']";
	String expectedAuthenticationMessage = "Invalid credentials";
	String blankFieldMessageL = "//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']";
	String expectedBlankFieldMessage = "Required";

	public void enterUsername(String usernameValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(usernameL, NORMALWAIT);
		safeType(usernameL, usernameValue);
	}

	public void enterPassword(String passwordValue) throws Exception {
		safeExplicitWaitVisibilityOfElement(passwordL, NORMALWAIT);
		safeType(passwordL, passwordValue);
	}

	public void clickOnLoginButton() throws Exception {
		safeExplicitWaitVisibilityOfElement(loginL, NORMALWAIT);
		safeClickByXpath(loginL);
	}

	public void getAuthenticationMessage() throws Exception {
		safeExplicitWaitVisibilityOfElement(loginL, NORMALWAIT);
		String actualAuthenticationMessage = safeGetText(authenticationMessageL);
		System.out.println(actualAuthenticationMessage);
		Assert.assertEquals(actualAuthenticationMessage, expectedAuthenticationMessage);

	}

	public void getBlankFieldsMessage() throws Exception {
		safeExplicitWaitVisibilityOfElement(loginL, NORMALWAIT);
		String ActualBlankFieldMessage = safeGetText(blankFieldMessageL);
		System.out.println(ActualBlankFieldMessage);
		Assert.assertEquals(ActualBlankFieldMessage, expectedBlankFieldMessage);
	}

}
