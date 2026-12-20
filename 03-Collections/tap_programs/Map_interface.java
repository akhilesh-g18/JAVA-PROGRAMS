package tap_programs;

import java.util.*;

public class Map_interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<Integer, String> s = new HashMap<>();
		s.put(100, "akhil");
		s.put(101, "nani");
		s.put(102, "Amarendra");
		s.put(103, "vikram");
		s.put(104, "Sahoo");
		s.put(105, "Salaar");
		System.out.println(s);
		System.out.println(s.get(105));
		System.out.println(s.containsKey(105));
		System.out.println("Map contains Salaar " + s.containsValue("Salaar"));
		System.out.println(s.size());
		s.remove(100);
		System.out.println(s);
		
	}

}
