package testNG;

import java.io.File;
import java.lang.reflect.Method;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.AfterMethod;
//Snippet
public class ScreenshotCode {
	@AfterMethod
	public void takeScreenshot(Method method) throws Exception {
		// System.out.println("Test case name-->"+method.getName());
	
		String testCaseName = method.getName();
		TakesScreenshot take = (TakesScreenshot) driver;
		File scr = take.getScreenshotAs(OutputType.FILE);
		File des = new File(testCaseName + ".png");
		FileHandler.copy(scr, des);
	}
}

