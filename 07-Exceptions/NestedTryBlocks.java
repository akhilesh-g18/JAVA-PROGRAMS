package ExceptionHandlingssss;

public class NestedTryBlocks {

	public static void main(String[] args) {
		try {
			System.out.println("Outer try");
			try {
				int a = 10 / 0;
				System.out.println(a);

			} catch (ArithmeticException e) {
				System.out.println("Catch block for inner try block");
				System.out.println(e.getMessage());

			}
			int arr[] = { 1, 2, 3 };
			System.out.println(arr[9]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
			System.out.println("Catch Block for Outer Catch");
		}
	}

}
