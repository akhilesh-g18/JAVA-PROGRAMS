package lambda_expressions;

import java.util.function.Consumer;

public class ConsumerFunctionalInterface {
	public static void main(String[] args) {
		Consumer<String> s = name -> System.out.println("Student " + name);
		Consumer<Integer> x = marks -> System.out.println("Marks " + marks);
		s.accept("Akhil");
		x.accept(85);
	}
}
