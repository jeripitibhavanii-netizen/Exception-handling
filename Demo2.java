package errorhandling;
import java.io.*;
public class Demo2 {
	public static void main(String[] args) {
		try {
		FileReader file=new FileReader("student.txt");
		System.out.println("file open by Chandan");
		file.close();
		
	}
	catch(IOException e) {
		System.out.println(e.getMessage());
	}

}
}
