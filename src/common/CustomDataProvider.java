  package common;

  import org.testng.annotations.DataProvider;
  import org.testng.annotations.Test;

  public class CustomDataProvider {
  	@DataProvider(name="LoginInputData")
  	public Object[][] test()
  	{
  		return new Object[][] {
  			{"Kunal", 123, true},
  			{"Mahip", 214, false},
  			{"Vaishali", 213, true},
  			{"Kunal", 123, false},
  			{"Vaishali", 213, true}
  		};
  	}
  	
  	
  	@DataProvider(name="AdminInputData")
  	public Object[][] test2()
  	{
  		return new Object[][] {
  			{"Kunal", 123, true},
  			{"Mahip", 214, false},
  			{"Vaishali", 213, true},
  			{"Kunal", 123, false},
  			{"Vaishali", 213, true}
  		};
  	}
  }
