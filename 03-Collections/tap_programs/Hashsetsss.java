package tap_programs;

import java.util.*;

public class Hashsetsss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String> names = new HashSet<>();
		names.add("Akhil");
		names.add("Nani");
		names.add("Sunil");
		names.add("Sai Pradeep");
		System.out.println(names);
		names.remove("Sunil");
		System.out.println("sunil is in the list " + names.contains("Sunil"));
		System.out.println("Hashset is full " + names.isEmpty());
		names.clear();
		System.out.println(names);
	}

}
