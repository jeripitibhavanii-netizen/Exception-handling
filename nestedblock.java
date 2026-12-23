package errorhandling;

public class nestedblock {
	public static void main(String[] args) {
		try {
			System.out.println("outer catch");
			try {
				int a=10/0;
			}
			catch(ArithmeticException e) {
				System.out.println("uter catch");
			}
			int arr[]= {10,2};
			System.out.println(arr[5]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
