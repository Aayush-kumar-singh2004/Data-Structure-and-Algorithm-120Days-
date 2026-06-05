//Problem11- Tilling Problem
public class Problem11{
      public static int tillingProblem(int n){
        //base case 
        if( n==0 || n==1 ){
            return 1;
        }
    //kaam
    //Vertically
    int fnm1 = tillingProblem(n-1);
    
    //Hrizontally
    int fnm2 = tillingProblem(n-2);

    //total ways
    int totalways = fnm1 + fnm2;
    return totalways;
      }





    public static void main(String args[]){
       System.out.println( tillingProblem(4));
    }
}