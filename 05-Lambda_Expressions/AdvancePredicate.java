package lambda_expressions;

import java.util.function.Predicate;

public class AdvancePredicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Predicate<Integer> res = p1 -> p1  > 0;
		Predicate<Integer> res1 = p1 -> p1 < 90;
		System.out.println(res.and(res1).test(8));
		System.out.println(res.and(res1).test(133));
		System.out.println(res.or(res1).test(98));
		System.out.println(res.negate().test(98));
	}

}
