package ExceptionHandlingssss;

class LowBalance extends Exception {
	LowBalance(String msg) {
		super(msg);
	}
}

public class CustomExeptionss {
	static void withdraw(int bal, int amount) throws LowBalance {
		if (amount > bal) {
			throw new LowBalance("Insufficient balance");
		}
		System.out.println("Withdraw completed");
	}

	public static void main(String[] args) {
		int bal = 2000;
		try {
			withdraw(bal, 10000);
		} catch (Exception e) {
			System.out.println("Entered Withdrawn amount is greater than your balance ");
			System.out.println(e.getMessage());
		}
	}
}
