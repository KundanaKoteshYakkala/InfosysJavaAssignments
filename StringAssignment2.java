public class StringAssignment2 {
	public static boolean checkPalindrome(String str){
	    //Implement your code here and change the return value accordingly
		String rev = "";
		for(int i=str.length()-1;i>=0;i--) {
			rev += str.charAt(i);
		}
		if(str.equals(rev)) return true;
        return false;
	}
	
	public static void main(String args[]){
		String str = "radar";
		if(checkPalindrome(str))
			System.out.println("The string is a palindrome!");
		else
			System.out.println("The string is not a palindrome!");
	}

}
