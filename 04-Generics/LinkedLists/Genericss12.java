package LinkedLists;

class Box<T> {
	private T value;

	public void setValue(T value) {
		this.value = value;
	}

	public T getValue() {
		return value;
	}
}

public class Genericss12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Box<Integer> a=new Box<>();
		a.setValue(100);
		System.out.println(a.getValue());
		Box<String> b1= new Box<>();
		b1.setValue("chinnoda");
		System.out.println(b1.getValue());
		}

}
