package throwsKeyword;
class Student{
	int[] marks = {100, -95, 95};
	int averageMarks;
	public void calculateAverage() throws Exception{
		int sum = 0;
		int totalSubs = marks.length;
		for(int i=0;i<totalSubs;i++) {
			if(marks[i] < 0) {
				throw new Exception("Marks cannot be negative"); 
				/*
				 * The above statement generates error because Exception is a checked exception.
				 * To make it work we have to either handle checked excetions in try-catch blocks or
				 * throws keyword with method declaration.
				 * If there is an user-defined exception called NegativeMarksException.
				 * And use "throw new NegativeMarksException("messgae");" statement also makes error.
				 * because these user-defined exceptions are also checked in this environment.
				 */
			}
			sum += marks[i];
		}
		averageMarks = sum/totalSubs;
	}
}
public class Keyword_throws {
	public static void main(String[] args) {
		Student s = new Student();
		try {
			s.calculateAverage();				
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
