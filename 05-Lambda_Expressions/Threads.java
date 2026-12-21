package lambda_expressions;

public class Threads {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runnable r = () -> {
			System.out.println("Hello");
		};
		r.run();
	}

}
