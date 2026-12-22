package StreamApis;

import java.util.function.Consumer;

public class ConsumerFuntionalInterface {
	static void display(String name) {
		System.out.println(name);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Consumer<String> s = ConsumerFuntionalInterface::display;
		s.accept("Akhil");
	}

}
