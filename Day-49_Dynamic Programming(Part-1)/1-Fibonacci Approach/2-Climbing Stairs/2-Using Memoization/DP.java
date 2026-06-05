
import java.util.*;

public class DP {

    public static int countWays(int n, int ways[]) {
        //Base Case 
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 0;
        }

        //Memoization
        if (ways[n] != -1) {
            return ways[n];
        }
        ways[n] = countWays(n - 1, ways) + countWays(n - 2, ways);
        return ways[n];
    }

    public static void main(String args[]) {
        int n = 5;
        //using Memoization
        int ways[] = new int[n + 1]; // 0 0 0 0 0
        Arrays.fill(ways, -1); // Array =>-1 -1 -1 -1 -1 

        System.out.println(countWays(n, ways));
    }
}
