package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionExample {
	 @Test
	  public void hardAssertionExample() {
		 SoftAssert sa=new SoftAssert();
		  System.out.println("clickOnAdmin");
		  System.out.println("Admin page visible successfully.");
		  sa.assertEquals(false, false);
		  System.out.println("clickOnPIM");
		  System.out.println("PIM page visible successfully.");
		  sa.assertEquals(true, false);
		
		  System.out.println("clickOnLeave");
		  System.out.println("leave page visible successfully.");
		  sa.assertEquals(false, false);
		  sa.assertAll();
		
		  
	  }
}
