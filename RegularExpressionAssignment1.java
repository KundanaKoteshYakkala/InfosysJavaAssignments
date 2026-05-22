class RegularExpressionAssignment1 {
    
    public static boolean checkPasswordValidity(String password) {
        //Implement your code here and change the return value accordingly
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%&*_])[A-Za-z\\d!@#$%&*_]{8,20}$";
        if(password.length()<8 || password.length()>20){
            return false;
        }
        if(password.matches(regex)){
            return true;
        }
        return false;
    }
    
    public static void main(String[] args) {
        
        //Change the value of password for testing your code with different passwords
        String password = "P@$sW0rd";
        System.out.println("The password is "+ (checkPasswordValidity(password) ? "valid!" : "invalid!"));
    }
    
}
