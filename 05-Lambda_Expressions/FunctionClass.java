package lambda_expressions;

import java.util.function.*;

public class FunctionClass {
	public static void main(String[] args) {
		Function<Integer, Integer> x1 = n -> n * n;
		Function<Integer,Integer> x2=n->n+n;
		System.out.println(x1.andThen(x2).apply(8));
		System.out.println(x1.compose(x2).apply(5));
	}
}
