public class Problem13{
    public static int friendsPairing(int n){
        //Base Case
        if( n==1 || n==2){
            return n;
        }

/*  //choice
       //Single
       int fnm1 = friendsPairing(n-1);
       
       //pairing
       int fnm2 = friendsPairing(n-2);
       int pairways = fnm1 + fnm2;
    
       //totalways
       int totalways = fnm1 + pairways;
       return totalways;
*/
    return friendsPairing(n-1) + (n-1 * friendsPairing(n-2));
    }
    
    public static void main(String[] args) {
        System.out.println(friendsPairing(4));
    }
}