
public class DP1 {
    /*   using recursion + memoization if you are using this 
      public static int lcs(String str1, String str2, int n, int m) {
        //base case
        if (n == 0 || m == 0) {
            return 0;
        }

        //if last character same 
        if (str1.charAt(n - 1) == str2.charAt(m - 1)) {
            return lcs(str1, str2, n - 1, m - 1) + 1;
        } else {
            int ans1 = lcs(str1, str2, n - 1, m);
            int ans2 = lcs(str1, str2, n, m - 1);
            return Math.max(ans1, ans2);
        }
    }
*/
    public static int lcsMemoi(String str1, String str2, int n, int m, int dp[][]) {
        //base case
        if (n == 0 || m == 0) {
            return 0;
        }
        //check alreday same value sore inarray or if then not need to write again store value directly
        if (dp[n][m] != -1) {
            return dp[n][m];
        }

        //if last character same 
        if (str1.charAt(n - 1) == str2.charAt(m - 1)) {
             //return dp[n][m] = lcs(str1, str2, n - 1, m - 1) + 1;// using recur + memoi 
            return dp[n][m] = lcsMemoi(str1, str2, n - 1, m - 1, dp) + 1; // only memoization
        } else {
            int ans1 = lcsMemoi(str1, str2, n - 1, m, dp);
            int ans2 = lcsMemoi(str1, str2, n, m - 1, dp);
            return dp[n][m] = Math.max(ans1, ans2);
        }
    }

    public static void main(String args[]) {
        String str1 = "abcdge";
        String str2 = "abedg"; // lcs="abdg"; length=4

        int n = str1.length();
        int m = str2.length();
        int dp[][] = new int[n + 1][m + 1];

        //Initiazation fill -1 in array
        for (int i = 0; i < n + 1; i++) {
            for (int j = 0; j < m + 1; j++) {
                dp[i][j] = -1;
            }
        }
        // System.out.println(lcs(str1, str2, str1.length(), str2.length()));
        System.out.println(lcsMemoi(str1, str2, n, m, dp));
    }
}
