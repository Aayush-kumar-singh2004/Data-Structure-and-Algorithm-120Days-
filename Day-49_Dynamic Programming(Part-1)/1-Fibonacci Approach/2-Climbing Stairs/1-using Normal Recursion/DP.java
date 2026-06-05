public class DP{
    public static int countWays( int n){
        //Base Case 
        if( n == 0){
            return 1;
        }
        if( n < 0){
            return 0;
        }
        int ways = countWays(n-1) + countWays(n-2);
        return ways;
    }
    public static void main(String args[]){
        int n =5;
        // int ans = countWays(n);
        // System.out.println(ans);

        System.out.println(countWays(n));
    }
}