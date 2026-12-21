////used to generate OTPs
//package lambda_expressions;
//
//import java.util.Random;
//import java.util.function.*;
//
//public class RandomClass {
//	public static void main(String[] args) {
//		Supplier<Integer> random = () -> 1000 + new Random().nextInt(1000);
//		System.out.println(random.get());
//	}
//}
//character generation
package lambda_expressions;

import java.util.Random;
import java.util.function.*;

public class RandomClass {
	public static void main(String[] args) {
		 Supplier<Character> randomChar = () -> (char) ('a' + new Random().nextInt(70));
		System.out.println(randomChar.get());
	}
}
