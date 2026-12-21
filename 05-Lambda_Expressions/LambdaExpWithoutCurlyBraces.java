package lambda_expressions;
interface Calculator1{
	int mul(int a,int b);
}
public class LambdaExpWithoutCurlyBraces {
	public static void main(String[] args) {
		Calculator1 c=(a,b)-> a*b;
		System.out.println(c.mul(192,643));
	}
}
