public class DP{
    public static int fib( int n){
        //Base Case 
        if( n == 0 || n==1){
            return n;
        }
        
        int f = fib(n-1) + fib(n-2);
        return f;
    }
    public static void main(String args[]){
        int n =5;
        // int ans = countWays(n);
        // System.out.println(ans);

        System.out.println(fib(n));
    }
}