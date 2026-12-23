package errorhandling;

public class Numberforamat {
	public static void main(String[] args) {
		String value="ABC";
		try {
			int number=Integer.parseInt(value);
			System.out.println(number);
		}
		catch(NumberFormatException e) {
			System.out.println("Invalid number format");
			System.out.println(e.getMessage());
		}
	}

}
