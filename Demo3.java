package errorhandling;
import java.util.io.*;
public class Demo3 {
	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int c=a/b;
			System.out.println(c);
		}
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
	}
	

}
