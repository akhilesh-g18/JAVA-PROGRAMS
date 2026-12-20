package LinkedLists;

interface Data<P>{
	void display(P val);
}
class MyData<P> implements Data<P>{
	public void display(P val) {
		System.out.println(val);
	}

}
public class GenericUsingInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyData<Integer> X=new MyData<>();
		X.display(78962213);
		MyData<String> Y=new MyData<>();
		Y.display("Akhilesh");
	}

}
