public class StringAssignment5 {
	public static String removeDuplicatesandSpaces(String str){
        //Implement your code here and change the return value accordingly
		String res = "";
		for(int i=0;i<str.length();i++) {
			char c = str.charAt(i);
			if(c == ' ') continue;
			if(res.indexOf(c) == -1) res += c;
		}
        return res;
	}
	
	public static void main(String args[]){
	    String str = "object oriented programming";
	    System.out.println(removeDuplicatesandSpaces(str));
	}
}