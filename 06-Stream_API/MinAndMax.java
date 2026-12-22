package StreamApis;

import java.util.*;

public class MinAndMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> num=Arrays.asList(32,6,5,9,8,7,6,2,1,3,91,45,69,8);
		int min=num.stream()
				.min(Integer::compareTo)
				.orElseThrow();
				System.out.println(min);
		int max=num.stream()
				.max(Integer::compareTo)
				.orElseThrow();
		System.out.println(max);
		
	}

}
