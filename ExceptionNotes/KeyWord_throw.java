package ExceptionNotes;
class Students{
	int[] marks = {100,-99,95};
	int average;
	public void calculateAverage() {
		int sum = 0;
		int totalSubs = marks.length;
		try {
			for(int i=0;i<totalSubs;i++) {
				if(marks[i] < 0) {
					throw new Exception("Marks cannot be negative.");
				}
				sum += marks[i];
			}
			average = sum/totalSubs;
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
	}
}
public class KeyWord_throw {
	public static void main(String[] args) {
		Students s = new Students();
		s.calculateAverage();
	}
}
