package exceptionHandling;

import java.io.FileInputStream;

public class Exception1Example4 {

	public static void main(String[] args) {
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
		} catch (ArithmeticException e) {
			System.out.println("Number is divided by zero.");
		}catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
		}catch (Exception e) {
		System.out.println(e);
		}finally {
			System.out.println("This is finally block.");
		}
		
	
		
		System.out.println(1);
		System.out.println(1);
		System.out.println(1);
		System.out.println(1);

	}

}
