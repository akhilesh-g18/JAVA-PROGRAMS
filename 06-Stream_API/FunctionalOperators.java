package StreamApis;

import java.util.function.IntBinaryOperator;

public class FunctionalOperators {
	public static void main(String[] args) {
		IntBinaryOperator add = (a, b) -> a + b;
		System.out.println(add.applyAsInt(23, 85));
		IntBinaryOperator sub=(a,b)->(a-b)/2;
		System.out.println(sub.applyAsInt(56, 12));
	}
}
