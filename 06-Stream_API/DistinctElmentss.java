package StreamApis;
import java.util.*;

public class DistinctElmentss {
public static void main(String[] args) {
	List<Integer> num=Arrays.asList(10,20,10,26,1,2,1,2,3,6,5,4,8);
	num.stream()
	.distinct()
	.forEach(System.out::println);
}
}
