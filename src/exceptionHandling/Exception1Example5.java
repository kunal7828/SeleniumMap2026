package exceptionHandling;

import java.io.FileInputStream;

public class Exception1Example5 {
	
	
	public void show()
	{
		int a=10; 
		int b=2;
		int arr[]= {10,20,30,40,50};
		String name="ram";
		
		System.out.println(1);
		System.out.println(1);
		System.out.println(1);
	
		try {
			System.out.println(a/b);
			System.out.println(arr[8]);
			System.out.println(name.toUpperCase());	
		} catch (Exception e) {
			// TODO: handle exception
		}
	
			
		
	
		
		System.out.println(1);
		System.out.println(1);
		System.out.println(1);
		System.out.println(1);
	}

	public static void main(String[] args){
		
		Exception1Example5 exception1Example5=new Exception1Example5();
		exception1Example5.show();
	}

}
