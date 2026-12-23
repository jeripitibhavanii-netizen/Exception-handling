package errorhandling;

public class Demo4 {
	public static void main(String[] args) {
		try {
			int a=10/2;
			int b=10/0;
			System.out.println(a);
			System.out.println(b);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("code completed");
		}
	}

}
