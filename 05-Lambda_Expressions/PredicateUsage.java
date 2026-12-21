package lambda_expressions;

import java.util.function.Predicate;

public class PredicateUsage {
	public static void main(String[] args) {
		Predicate<String> checkEven = x -> x.endsWith("a");
		System.out.println(checkEven.test("a"));
		System.out.println(checkEven.test("u"));
	}
}
