package LinkedLists;
import java.util.*;

public class TreeListss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet<Integer> set2=new TreeSet<>();
		set2.add(3);
		set2.add(1);
		set2.add(2);
		set2.add(25);
		set2.add(10);
		System.out.println(set2);
		System.out.println(set2.higher(3));
		System.out.println(set2.higher(2));
		System.out.println(set2.lower(3));
	}
}