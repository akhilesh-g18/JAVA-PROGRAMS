package LinkedLists;

public class GenericClassforArrays {
	public static <X> void printArr(X[] arr) {
		for(X a:arr) {
			System.out.println(a);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer[] num= {1,2,3,6,9,8};
		printArr(num);
		String[] alpha= {"a","b","c","d"};
		printArr(alpha);
		Double[] fl= {1.1,2.3,6.5,9.0};
		printArr(fl);
		
	}

}
