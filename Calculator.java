package tap_programs;

interface Calci {
	double add();

	double sub();

	double mul();

	double div();
}

class Calculator1 implements Calci {

	public double add(double a, double b) {
		return a + b;
	}

	public double sub(double a, double b) {
		return a - b;
	}

	public double mul(double a, double b) {
		return a * b;
	}

	public double div(double a, double b) {
		return a / b;
	}

	public double add() {
		return 0;
	}

	public double sub() {
		return 0;
	}

	public double mul() {
		return 0;
	}

	public double div() {
		return 0;
	}
}

public class Calculator {

	public static void main(String[] args) {
		Calculator1 c1 = new Calculator1();
		double a = c1.add(2, 269);
		System.out.println(a);
		double b = c1.sub(68, 2.369);
		System.out.println(b);
		double x = c1.mul(2.39, 6398.12);
		System.out.println(x);
		double v = c1.div(22, 7);
		System.out.println(v);
	}

}
