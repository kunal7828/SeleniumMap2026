package common;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sync extends ProjectConstant {
	public static WebDriver driver;

	public Sync() {
		this.driver = BaseSetup.driver;

	}

	public void safeNeedToWait(int second) throws Exception {
		Thread.sleep(second * 1000);
	}

	public void needTowait(String locator, int second) {

	}

	public void safeImplicitWait(int second) {
		driver.manage().timeouts().implicitlyWait(second, TimeUnit.SECONDS);
	}

	public void safeExplicitWaitPresenceOfElement(String locator, int second) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(second));
		// WebElement element =
		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(locator)));

	}

	public void safeExplicitWaitVisibilityOfElement(String locator, int second) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(second));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));

	}

	public void safeFluentWait(String locator, int maxtimeOutSecond, int pollingEverySecond) {
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(maxtimeOutSecond))
				.pollingEvery(Duration.ofSeconds(pollingEverySecond)).ignoring(NoSuchElementException.class);

	}

}
