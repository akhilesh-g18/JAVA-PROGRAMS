package ExceptionHandlingssss;

public class NummberFormatExceptionns {
	public static void main(String[] args) {
		String a = "AKHIL";
		try {
			int x = Integer.parseInt(a);
			System.out.println(x);
		} catch (NumberFormatException e) {
			System.out.println("Invalid number format");
			System.out.println(e.getMessage());

		}
	}
}
