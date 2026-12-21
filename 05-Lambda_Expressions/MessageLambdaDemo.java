package lambda_expressions;

interface Message{
	void display(String name);
}
public class MessageLambdaDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Message m=name->{
			System.out.println("Welcome to "+name);
		};
		m.display("Java 8");
	}

}