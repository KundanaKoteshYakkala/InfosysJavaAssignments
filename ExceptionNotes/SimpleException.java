package ExceptionNotes;
public class SimpleException {
	public static void main(String[] args) {
		int a = 0;
		try {
			System.out.println(5/a);
		}
		catch(ArithmeticException e) {
			System.out.println("Divisible by zero is not possible.");
		}
	}
}
