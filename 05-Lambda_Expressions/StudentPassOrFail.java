package lambda_expressions;


import java.util.function.Predicate;
public class StudentPassOrFail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Predicate<Integer> res=marks->marks>=35;
		System.out.println("Akhil passed "+res.test(69));
		System.out.println("Thor passed "+res.test(26));
	}

}
