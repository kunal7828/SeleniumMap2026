package api;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FBLoginPageFieldAvaibility {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();

		boolean unFlag = driver.findElement(By.id("")).isDisplayed();
		if (unFlag) {
			System.out.println("User name text box is available");
		} else {
			System.out.println("User name text box is not available");
		}

	}

}
