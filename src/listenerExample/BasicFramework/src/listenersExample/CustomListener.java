package listenersExample;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

import common.ProjectConstant;
import common.SafeAction;

public class CustomListener implements ITestListener {
	Method method;
	ProjectConstant projectConstant = new ProjectConstant();
	@Override
	public void onTestFailure(ITestResult tr) {
		System.out.println("Test is failed");

	}

	@Override
	public void onTestSkipped(ITestResult tr) {
		System.out.println("Test is Skipped");
	}

	@Override
	public void onTestSuccess(ITestResult tr) {
		
	SafeAction.takeFullPageScreenshot( "Pass" , projectConstant.NORMALWAIT);

		System.out.println("Test is Pass");

	}

}
