//print the factorial of n 
public class Problem3 {
    public static int factorial(int n){
       if( n==0){
        return 1;
       }
       int factm1 = factorial(n-1);
       //int fn = n * factorial(n-1);
        int fn = n * factm1;
       return fn;
       
    }
    public static void main(String args[]){
        int n=5;
        System.out.println(factorial(n));
    }
}

