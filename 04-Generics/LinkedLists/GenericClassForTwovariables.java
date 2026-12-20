package LinkedLists;
class BIN<X,Y>{
	private X val1;
	private Y val2;
	public void setValue1(X val1,Y val2) {
		this.val1=val1;
		this.val2=val2;
	}
	public X getValue1() {
		return val1;
	}
	public Y getValue2() {
		return val2;
	}
}
public class GenericClassForTwovariables {
	public static void main(String[] args) {
		BIN<Integer,String> a= new BIN<>();
		a.setValue1(100,"Nani");
		System.out.println(a.getValue1());
		System.out.println(a.getValue2());
		BIN<String,Integer> b= new BIN<>();
		b.setValue1("AKHIL", 559);
		System.out.println(b.getValue1());
		System.out.println(b.getValue2());
	}
}
