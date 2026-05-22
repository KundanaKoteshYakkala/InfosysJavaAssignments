package ExceptionNotes;
class NegativeMarksException extends Exception{
	public NegativeMarksException(String message) {
		super(message);
	}
}
class Studentss{
	int[] marks = {100, -99, 95};
	int average;
	public void calculateAverage() {
		int sum = 0;
		int totalSubs = marks.length;
		try {
			for(int i=0;i<totalSubs;i++) {
				if(marks[i] < 0) {
					throw new NegativeMarksException("Marks cannot be negative.");
				}
			}
		}
		catch(NegativeMarksException e) {
			System.out.println(e.getMessage());
		}
	}
}
public class User_definedExceptions {
	public static void main(String[] args) {
		Studentss s = new Studentss();
		s.calculateAverage();
	}
}
