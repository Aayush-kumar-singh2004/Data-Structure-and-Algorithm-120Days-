public class DP{
    public static int longestCommomSubstring(String str1, String str2){
        int n = str1.length();
        int m = str2.length();
        int dp[][] = new int[n + 1][m+ 1];
        int ans = 0;
       
        //initialize

    //     for(int i=0; i<n+1; i++){

    //     for(int j=1; j<m+1; j++){
    //         if(i==0 || j==0){
    //             dp[i][j] = 0;
    //         }
    //     }
    // }
          //baove cide is same sam this 
          //first row with 0
         for(int i=0; i<n+1; i++){
             dp[i][0] = 0;
         }
         //first column with 0
         for(int j=1; j<m+1; j++){
             dp[0][j] = 0;
         }

        //O(N*M)
        //tabulation function (Bottom Up)
        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                //case:1-for same character
                if( str1.charAt(i-1) == str2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1] +1;
                    ans = Math.max( ans, dp[i][j] );
                } // for diff character
                else{
                     dp[i][j] = 0;
                }
            }
        }
        return ans;

    }


    public static void main(String args[]){
        String str1= "ABCDE";
        String str2= "ABGCE";
        System.out.println(longestCommomSubstring(str1, str2));
    }
}