package tap_programs;

abstract class animal1 {
	abstract void sound();

	void eat() {
		System.out.println("Animal eats");
	}
}

class Dog1 extends animal1 {
	@Override
	void sound() {
		System.out.println("Dog Barks");
	}
}

class Cat1 extends animal1 {
	@Override
	void sound() {
		System.out.println("cat meows");
	}
}

public class Abstract_method {
	public static void main(String[] args) {
		Dog1 d = new Dog1();
		d.sound();
		d.eat();
		Cat1 c = new Cat1();
		c.sound();
		c.eat();
	}
}
