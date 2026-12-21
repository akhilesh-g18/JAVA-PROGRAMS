package lambda_expressions;

import java.util.*;

public class StreamApis {
	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(10, 20, 26, 35, 4, 89);
		num.stream().filter(n -> n > 25).forEach(System.out::println);
	}
}
