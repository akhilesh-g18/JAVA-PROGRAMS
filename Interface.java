package tap_programs;

interface Animal3{
	void sound();
	void eat();
}
class Dragon implements Animal3{
	public void sound() {
		System.out.println("Dragon BARKS ");
	}
	public void eat() {
		System.out.println("Dragons eats whatever they see");
	}
}
public class Interface {
	public static void main(String[] args) {
		Dragon d= new Dragon();
		d.sound();
		d.eat();
	}
}
