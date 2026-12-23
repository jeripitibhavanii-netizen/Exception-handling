package errorhandling;

public class errorcurrection {
	public static void main(String[] args) {
		try {
		int a=10;
		int b=0;
		int r=a/b;
		System.out.println(r);
	}
	catch(Exception e) {
		System.out.println("cant divide by zero");
		System.out.println(e.getMessage());
	}
	}
}

