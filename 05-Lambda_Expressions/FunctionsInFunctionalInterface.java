package lambda_expressions;

import java.util.function.*;

public class FunctionsInFunctionalInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Function<Integer, Integer> s = n -> n * n;
		Function<Integer, Integer> p = n -> n + n;
		Function<String, String> x = n -> n + n;
		System.out.println(x.apply("a"));
		System.out.println(s.apply(2));
		System.out.println(p.apply(6));

	}

}