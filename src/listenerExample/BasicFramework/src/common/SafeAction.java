package common;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class SafeAction extends Sync {
	public static WebDriver driver;

	public SafeAction() {
		this.driver = BaseSetup.driver;
	}

	public String safeGetUrl(String URL) {
		try {
			driver.get(URL);
		} catch (Exception e) {
			System.out.println(e);
		}
		return URL;
	}

	public String safeGetCurrentUrl() {
		String currentUrl = null;
		try {
			currentUrl = driver.getCurrentUrl();
			return currentUrl;
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
		return currentUrl;

	}

	public String safeGetTitle() {
		String title = null;
		try {
			title = driver.getTitle();
			System.out.println("Title------------>" + title);
			return title;
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
		return title;

	}

	public String safeGetText(String Locator) {
		String text = null;
		try {
			text = driver.findElement(By.xpath(Locator)).getText();
			System.out.println("Text------------>" + text);
			return text;
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
		return text;

	}

	public String safeGetAttribute(String Locator, String Value) {
		String attribute = null;
		try {
			attribute = driver.findElement(By.xpath(Locator)).getAttribute(Value);
			System.out.println("Attribute=----------->" + attribute);
			return attribute;
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
		return attribute;
	}

	public void safeType(String Locator, String Value) {

		try {
			driver.findElement(By.xpath(Locator)).sendKeys(Value);
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public void safeClickByXpath(String Locator) {
		try {
			driver.findElement(By.xpath(Locator)).click();
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void safeClickByLinkText(String Locator) {
		try {
			driver.findElement(By.linkText(Locator)).click();
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void safeDropDownByValue(String Locator, String Value) {
		try {
			new Select(driver.findElement(By.xpath(Locator))).selectByValue(Value);
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void safeDropDownByIndex(String Locator, int Value) {

		try {
			new Select(driver.findElement(By.xpath(Locator))).selectByIndex(Value);
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void safeDropDownByVisibleText(String Locator, String Value) {

		try {
			new Select(driver.findElement(By.xpath(Locator))).selectByVisibleText(Value);
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public boolean safeValidationIsDisplayed(String Locator) {
		boolean flag = false;
		try {
			flag = driver.findElement(By.xpath(Locator)).isDisplayed();
			return flag;
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}

		return flag;

	}

	public Boolean safeValidationIsEnabled(String Locator) {
		boolean flag = false;
		try {
			flag = driver.findElement(By.xpath(Locator)).isEnabled();
			return flag;
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}

		return flag;
	}

	public Boolean safeValidationIsSelected(String Locator) {
		boolean flag = false;
		try {
			flag = driver.findElement(By.xpath(Locator)).isSelected();
			return flag;
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}

		return flag;
	}

	public void safeClose() {
		try {
			driver.close();
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void safeQuit() {
		try {
			driver.quit();
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void scrollToEndOfThePage() {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public void ScrollToASpecificElementOnThePage(String locator) {
		try {
			WebElement element = driver.findElement(By.xpath(locator));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void ScrollByASpecificPixelValue() {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0, 1000)");
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public void ScrollToTheTopOfThePage() {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

			Thread.sleep(10000);

			JavascriptExecutor js2 = (JavascriptExecutor) driver;
			js2.executeScript("window.scrollTo(0, 0)");
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (ElementNotInteractableException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public static void takeFullPageScreenshot(String filename) {
		try {
			File src = ((ChromeDriver) driver).getScreenshotAs(OutputType.FILE);
			File des = new File(filename + ".png");
			FileHandler.copy(src, des);
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (IOException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
	}
	
	public static void takeFullPageScreenshot(String filename,int wait) {
		
		
		
		
		try {
			new Sync().safeImplicitWait(wait);
			File src = ((ChromeDriver) driver).getScreenshotAs(OutputType.FILE);
			File des = new File(filename + ".png");
			FileHandler.copy(src, des);
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (IOException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void takeElementScreenshot(String locator, String filename) {
		try {
			WebElement element = driver.findElement(By.xpath(locator));
			File source = element.getScreenshotAs(OutputType.FILE);
			File dest = new File(filename + ".png");
			FileHandler.copy(source, dest);
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		} catch (IOException e) {
			System.out.println(e);
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public void safeNavigateToBack() {
		try {
			driver.navigate().back();
		} catch (NoSuchElementException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		}

		catch (Exception e) {
			System.out.println(e);
		}
	}
}
