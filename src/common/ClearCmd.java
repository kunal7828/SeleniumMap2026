package common;

import java.awt.Desktop.Action;

import org.openqa.selenium.WebElement;
import org.testng.Reporter;

public class ClearCmd {
	public void clearInputField(String locator) {
        WebElement element = driver.findElement(By.xpath(locator));
        Action actions = new Actions(driver);
        actions.click(element)  // Focus on the input field
        actions        .keyDown(Keys.CONTROL)  // Hold Control key
        actions       .sendKeys("a")  // Select all text
        actions        .keyUp(Keys.CONTROL)  // Release Control key
        actions         .sendKeys(Keys.BACK_SPACE)  // Delete the selected text
        actions        .perform();  // Perform the action
        
        
    	//clear cmd not working Clear old employee name

		// update new employee name
		// 1. while loop untill the value is deleted or removed using back space
		WebElement element1 = driver.findElement(By.xpath(selectEmployeeName));      // Focus on the input field
		Thread.sleep(3000);
		while (!element1.getAttribute("value").isEmpty()) {
			element1.sendKeys(Keys.BACK_SPACE);
		}
		element1.sendKeys(UpdateEmployeeName);
		Reporter.log("Updated EmployeeName----->" + element1, true);
		Thread.sleep(3000);

		// Select new employee name from suggestions
		driver.findElement(By.xpath(employeeNameSuggestion)).click();
		Thread.sleep(3000);
        
        
        
        
        
        
    }

}