package lambda_expressions;
import java.util.*;
import java.util.stream.Collectors;
public class StreamApisCollectors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> number=Arrays.asList(10,23,56,85,69);
		String result=number.stream().filter(n->n>30).map(String::valueOf).collect(Collectors.joining(" "));
		System.out.println(result);
	}

}
