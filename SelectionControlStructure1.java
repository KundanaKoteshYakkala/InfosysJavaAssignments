import java.util.Scanner;
public class SelectionControlStructure1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int A = sc.nextInt();
		int B = sc.nextInt();
		sc.close();
		
		int sum;
		if(A == B) sum = A+B;
		else sum = 2*(A+B);
		
		System.out.println(sum);
		return;
	}
}
