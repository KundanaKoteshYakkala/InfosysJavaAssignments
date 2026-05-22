public class StringAssignment4 {
	public static int findHighestOccurrence(String str){
		//Implement your code here and change the return value accordingly
		int maxCount = 0;
		for(int i=0;i<str.length();i++) {
			int count = 0;
			for(int j=i;j<str.length();j++) {
				if(str.charAt(i) == str.charAt(j)) {
					count++;
				}
			}
			if(maxCount < count) maxCount = count;
		}
        return maxCount;
	}
	
	public static void main(String args[]){
	    String str = "success";
	    System.out.println(findHighestOccurrence(str));
	}
}
