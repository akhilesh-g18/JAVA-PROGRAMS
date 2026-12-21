package lambda_expressions;

@FunctionalInterface
interface msg {
	void show();
}

public class FunctionalInterfacess {
	public static void main(String[] args) {
		msg m = new msg() {
			public void show() {
				System.out.println("I Am Inevitable");
				System.out.println("I Am Ironman");
			}
		};
		m.show();
	}
}
