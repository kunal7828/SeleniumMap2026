package common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserUtility {

static	WebDriver driver;
	

	public static String WebDriver(String browser) {

		
		
		switch (browser) {
		case "ChromeDriver": {
			driver=new ChromeDriver();
			break;
		}
		case "FirefoxDriver": {
			driver = new FirefoxDriver();
			break;
		}

		default: {
			System.out.println("Add correct browser argument ");
			break;
		}
		}
		return browser;

	}
	
	public static void main(String[] args) {
		BrowserUtility.WebDriver("ChromeDriver");
		driver.get("https://www.guru99.com/testing-methodology.html");
	}
}