package ExceptionHandlingssss;

class InvalidAge extends RuntimeException {
	InvalidAge(String msg) {
		super(msg);
	}
}

public class UncheckedExceptionsRuntimeExceptions {
	static void check(int age) {
		if (age < 18) {
			throw new InvalidAge("Age should be 18 or more ");
		}
		System.out.println("Registration Succesful");
	}

	public static void main(String[] args) {
		try {
			check(14);
		} catch (Exception e) {
			System.out.println(e.toString());
		}
	}
}
