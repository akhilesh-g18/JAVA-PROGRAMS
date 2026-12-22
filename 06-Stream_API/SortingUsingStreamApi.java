package StreamApis;

import java.util.*;

public class SortingUsingStreamApi {
	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(9, 8, 6, 3, 2, 1, 4, 5, 7);
		num.stream().sorted().forEach(System.out::println);
		System.out.println();
		num.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

	}
}
