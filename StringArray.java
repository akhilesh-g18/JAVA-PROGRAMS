package tap_programs;

import java.util.*;

public class StringArray {
	public static void main(String[] args) {
		ArrayList<String> s = new ArrayList<>();
		s.add("Akhilesh");
		s.add("Nani");
		s.add("Sunil");
		s.add("Sai");
		s.add("Sai pradeep");
		System.out.println("Students " + s);
		System.out.println(s.get(0));
		s.set(3, "pradeep");
		System.out.println("Students " + s);
		s.remove("pradeep");
		System.out.println("Students " + s);
		System.out.println("Size of Array " + s.size());
		System.out.println("pradeep is present in the list " + s.contains("pradeep"));
	}
}