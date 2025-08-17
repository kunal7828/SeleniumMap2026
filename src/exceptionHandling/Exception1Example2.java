package exceptionHandling;

public class Exception1Example2 {

	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50};
		
		System.out.println(1);
		System.out.println(1);
		System.out.println(1);
		
		try {
			System.out.println(1/0);	
		} catch (Exception e) {
			System.out.println("Number is divided by zero.");
		}
		
		try {
			System.out.println(arr[3]);
		} catch (Exception e) {
			System.out.println("Array index out of bound");
		}
	
		
		System.out.println(1);
		System.out.println(1);
		System.out.println(1);
		System.out.println(1);

	}

}