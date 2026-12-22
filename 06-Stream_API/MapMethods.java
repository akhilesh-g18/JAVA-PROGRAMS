package StreamApis;

import java.util.*;

public class MapMethods {
	public static void main(String[] args) {
		List<String> names=Arrays.asList("NaNi","aKhiL","sahoo","salaar");
		names.stream()
		.map(String::toUpperCase)
		.forEach(System.out::println);
		names.stream()
		.map(String::toLowerCase)
		.forEach(System.out::println);
	}
}
