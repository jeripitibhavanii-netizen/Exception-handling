package errorhandling;

public class multiblecats {
	public static void main(String[] args) {
		try {
			int a=10/0;
			int arr[]= {10,20,30,40};
			System.out.println(arr[5]);
		}
		catch(ArithmeticException e) {
			System.out.println("Arithmatic Exception");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Array insex out of bounds");
		}
		catch(Exception e) {
			System.out.println("general error");
		}
	}

}
