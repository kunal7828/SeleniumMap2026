package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

public class TestNGFlow1 {
  @Test
  public void verifyLoginFunWithValidData() {
	  System.out.println("Test Case 1");
  }
  @Test
  public void verifyLoginFunWithInValidData() {
	  System.out.println("Test Case 2");
	  Assert.fail();
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("@BeforeMethod");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("@AfterMethod");
  }

}
