package StreamApis;

import java.util.*;

public class EvenNummbersUsingStream {
	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(10, 23, 2, 48, 38, 34, 69, 5, 8, 45, 62, 38, 60, 69, 26, 47, 89);
		num.stream().filter(n -> n % 2 == 0).forEach(System.out::println);
	}
}
