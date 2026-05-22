class RecursionAssignment5 {
    static int s;
    static int e;
    static int counter = 0;
    public static int countSubstring(String inputString, String substring, int count) {
        //Implement your code here and change the return value accordingly
        if(inputString.length() < substring.length()){
            return count;
        }
        else if(inputString.substring(0,substring.length()).equals(substring)){
            count++;
            return countSubstring(inputString.substring(substring.length(), inputString.length()), substring, count);
        }
        else{
            return countSubstring(inputString.substring(1, inputString.length()), substring, count);
        }
    }
   
    public static void main(String args[]) {
        int count = countSubstring("I felt happy because I saw the others were Happy and because I knew I should feel happy, but I was not really happy","happy", 0);
        System.out.println(count);
    }
}

