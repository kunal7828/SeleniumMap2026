package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage1 {
	public WebDriver driver;
	public HomePage1(WebDriver driver) {
		this.driver=driver;
	}
	String dashboardLoc="//h6[text()='Dashboard']";
	
	
	public void validateDashboardAvailability()
	{
	boolean flag=	driver.findElement(By.xpath(dashboardLoc)).isDisplayed();
	System.out.println("Home is visible: "+flag);
	}

}
