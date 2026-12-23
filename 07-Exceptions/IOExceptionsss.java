package ExceptionHandlingssss;

import java.io.*;

public class IOExceptionsss {
	public static void main(String[] args) {
		try {
			FileReader file = new FileReader("Akhil.txt");
			System.out.println("File found ");
			file.close();
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
