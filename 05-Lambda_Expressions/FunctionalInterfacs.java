package lambda_expressions;
@FunctionalInterface
interface msg1 {
	void show(String m);
}

public class FunctionalInterfacs {
	public static void main(String[] args) {
		msg1 m = show -> {
			System.out.println("I AM "+show);
		};
		m.show("THOR ODINSON");
	}
}
