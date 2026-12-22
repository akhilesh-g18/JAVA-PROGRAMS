package StreamApis;

import java.util.stream.Stream;

public class StreamIterate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stream.iterate(1,n->n+1)
		.limit(100)
		.forEach(System.out::println);
	}

}
