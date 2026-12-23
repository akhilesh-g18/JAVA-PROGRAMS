package ExceptionHandlingssss;

public class ArthematicException {
	public static void main(String[] args) {
		try {
			int a = 10, b = 0;
			int r = a / b;
			System.out.println(r);
		}catch(Exception e) {
			System.out.println("Denominator can't be zero");
			System.out.println(e.getMessage());
		}
	}
}
