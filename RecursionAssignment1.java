class RecursionAssignment1 {
    static int a = 0;
    static int b = 1;
    public static int findFibonacci(int n) {
        //Implement your code here and change the return value accordingly
        if(n == 1){
            int res = a;
            a = 0;
            b = 1;
            return res;
        }
        else{
            a = a+b;
            b = a-b;
            return findFibonacci(--n);
        }
    }

    public static void main(String args[]) {
        int n = 0;
        if(n!=0)
            System.out.println(findFibonacci(n));
        else
            System.out.println("Please enter a valid value for n");
    }
}
