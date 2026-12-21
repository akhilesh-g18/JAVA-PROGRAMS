package lambda_expressions;

interface Calculator {
	int add(int a, int b);
}

public class AddLambdaDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator c = (a, b) -> a * b;
		System.out.println(c.add(1569, 8941));
	}

}
