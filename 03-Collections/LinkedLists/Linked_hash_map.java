package LinkedLists;

import java.util.*;

public class Linked_hash_map {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashMap<Integer, String> set4 = new LinkedHashMap<>();
		set4.put(1, "Akhil");
		set4.put(2, "nani");
		set4.put(3, "SALAAR");
		set4.put(4, "SHOURYANGA");
		set4.put(5, "VIRAT");
		Object[] keys = set4.keySet().toArray();
		for (int i = 0; i < keys.length; i++) {
			Integer k = (Integer) keys[i];
			String val = set4.get(k);
			System.out.println("ID " + k + " Name " + val);

		}
		System.out.println(set4);
		System.out.println("hash map contains nani " + set4.containsValue("nani"));
		set4.remove(2);
		System.out.println(set4.getOrDefault(10, "not found"));
		set4.replace(1, "Akhilesh");
		System.out.println(set4);
		System.out.println("Size of the hash map is " + set4.size());
	}
}
