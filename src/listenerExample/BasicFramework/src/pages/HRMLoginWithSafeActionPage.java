package pages;

import org.testng.Assert;

import common.SafeAction;

public class HRMLoginWithSafeActionPage extends SafeAction {

	String username = "//input[@name='username']";
	String password = "//input[@name='password']";
	String login = "//button[@type='submit']";
	String authenticationMessage = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']";
	String expectedAuthenticationMessage = "Invalid credentials";
	String blankFieldMessage = "//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']";
	String expectedBlankFieldMessage = "Required";

	public void enterUsername(String usernameEnter) throws Exception {
		Thread.sleep(3000);
		safeType(username, usernameEnter);
	}

	public void enterPassword(String passwordEnter) throws Exception {
		Thread.sleep(3000);
		safeType(password, passwordEnter);
	}

	public void clickOnLoginButton() throws Exception {
		Thread.sleep(4000);
		safeClickByXpath(login);
	}

	public void getAuthenticationMessage() throws Exception {
		Thread.sleep(4000);
		String actualAuthenticationMessage = safeGetText(authenticationMessage);
		System.out.println(actualAuthenticationMessage);
		Assert.assertEquals(actualAuthenticationMessage, expectedAuthenticationMessage);

	}

	public void getBlankFieldsMessage() throws Exception {
		Thread.sleep(4000);
		String ActualBlankFieldMessage = safeGetText(blankFieldMessage);
		System.out.println(ActualBlankFieldMessage);
		Assert.assertEquals(ActualBlankFieldMessage, expectedBlankFieldMessage);
	}

}