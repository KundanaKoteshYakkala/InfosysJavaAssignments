class RegularExpressionExercise1 {

    public static boolean checkNameValidity(String name) {
        //Implement your code here and change the return value accordingly
        boolean flag = false;
        String regex = "([A-Z][a-zA-Z]+)( {1}[A-Z][A-Za-z]+)*";
        if(name.matches(regex)){
            flag = true;
        }
        if(name.length()<2 || name.length()>30){
            flag = false;
        }
        return flag;
    }
    
    public static void main(String[] args) {
        
        //Change the value of name for testing your code with different names
        String name = "roger federer";
        System.out.println("The name is "+ (checkNameValidity(name) ? "valid!" : "invalid!"));      
    }
}
