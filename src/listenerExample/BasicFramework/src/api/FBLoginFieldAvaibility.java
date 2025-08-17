package api;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FBLoginFieldAvaibility {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.facebook.com/");

		driver.manage().window().maximize();

		Thread.sleep(5000);

		String usernamePlaceholder = driver.findElement(By.id("email")).getAttribute("placeholder");
		System.out.println("usernamePlaceholder--->" + usernamePlaceholder);

		Thread.sleep(5000);

		boolean passwordFlag = driver.findElement(By.name("pass")).isDisplayed();
		System.out.println("passwordFlag---->" + passwordFlag);

		Thread.sleep(5000);

		boolean loginButtonFlag = driver.findElement(By.name("login")).isDisplayed();
		System.out.println("loginButtonFlag------>" + loginButtonFlag);

		String forgottenLinkGetTextValue = driver.findElement(By.partialLinkText("Forgotten p")).getText();
		System.out.println("forgottenLinkGetTextValue--->" + forgottenLinkGetTextValue);

		Thread.sleep(10000);

		driver.quit();

	}

}
