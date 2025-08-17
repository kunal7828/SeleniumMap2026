package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeSuite;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;

public class HardAssertion {
  @Test
  public void hardAssertionExample() {
	  System.out.println("clickOnAdmin");
	  System.out.println("Admin page visible successfully.");
	  Assert.assertEquals(true, true);
	  System.out.println("clickOnPIM");
	  System.out.println("PIM page visible successfully.");
	  Assert.assertEquals(false, true);
	  System.out.println("clickOnLeave");
	  System.out.println("leave page visible successfully.");
	  Assert.assertEquals(true, true);
	  
  }
  @Test
  public void verifyAdd() {
	  System.out.println("clickOnAdd");
	  System.out.println("Add page visible successfully.");
  }

}
