package ExceptionHandlingssss;

public class MultipleCatchBlocks {

	public static void main(String[] args) {
		try {
			int a=10/0;
			System.out.println(a);
			int arr[]= {2,5,8,6};
			System.out.println(arr[8]);
		}catch(ArithmeticException e) {
			System.out.println(e.getMessage());
			System.out.println("Denominator cannot be zero");
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
			
		}catch(Exception e) {
			System.out.println("GENERAL ERROR");
		}

	}

}
