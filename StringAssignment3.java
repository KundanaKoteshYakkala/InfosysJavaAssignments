public class StringAssignment3 {
	public static String reverseEachWord(String str){
	    //Implement your code here and change the return value accordingly
		String[] words = str.split(" ");
		String rev = "";
		for(int i=0;i<words.length;i++) {
			for(int j=words[i].length()-1;j>=0;j--) {
				rev += words[i].charAt(j);
			}
			if(i != words.length-1)rev += " ";
		}
        return rev;
	}
	
	public static void main(String args[]){
	    String str = "all cows eat grass";
	    System.out.println(reverseEachWord(str));
	}
}