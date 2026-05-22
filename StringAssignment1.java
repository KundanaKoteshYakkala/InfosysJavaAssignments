public class StringAssignment1 {
	public static String moveSpecialCharacters(String str){
		//Implement your code here and change the return value accordingly
		String letters = "";
		String specialSymbols = "";
		String low = "abcdefghijklmnopqrstuvwxyz";
		String high = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		for(int i=0;i<str.length();i++){
		    char c = str.charAt(i);
		    if(low.indexOf(c) == -1 && high.indexOf(c) == -1){
		        specialSymbols += c;
		    }
		    else letters += c;
		}
        return letters+specialSymbols;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "He@#$llo!*&";
	    System.out.println(moveSpecialCharacters(str));
	}

}
