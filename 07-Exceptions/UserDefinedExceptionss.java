package ExceptionHandlingssss;

public class UserDefinedExceptionss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age = 13;
		if (age < 18) {
			throw new ArithmeticException("not eligible to vote");
		}
		System.out.println("Eligible to vote");
	}

}
