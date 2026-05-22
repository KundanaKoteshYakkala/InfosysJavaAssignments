package ExceptionNotes;
class Student{
	int[] marks = {100, 99, 95};
	int average;
	public void calculateAverage() {
		int sum = 0;
		int totalSubs = 0;
		try {
			for(int i=0;i<=marks.length;i++) {
			//for(int i=0;i<marks.length;i++) {
				sum += marks[i];
			}
			average = sum/totalSubs;
		}
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
public class MultipleCatchBlocks {
	public static void main(String[] args) {
		Student s = new Student();
		s.calculateAverage();
	}
}
