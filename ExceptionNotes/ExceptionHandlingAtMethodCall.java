package ExceptionNotes;
class CRRStudents{
	int[] marks = {100,-99,95};
	int average;
	public void calculateAverage() {
		int sum = 0;
		int totalSubs = 0;
		for(int i=0;i<totalSubs;i++) {
			sum += marks[i];
		}
		if(totalSubs == 0) {
			throw new ArithmeticException("/ by zero");			
		}
		average = sum/totalSubs;
	}
}
public class ExceptionHandlingAtMethodCall {
	public static void main(String[] args) {
		CRRStudents s = new CRRStudents();
		try {
			s.calculateAverage();
		}
		catch(ArithmeticException e){
			System.out.println(e.getMessage());
		}
	}
}
