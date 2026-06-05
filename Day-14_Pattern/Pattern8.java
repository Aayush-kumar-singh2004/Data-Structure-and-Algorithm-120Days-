public class Pattern8{
    public static void hollow_rhobus(int n){
        for(int i=1; i<=n; i++){
            // Space
            for(int j=1; j<=(n-i); j++){
                    System.out.print("");
           }
        //    hollow rectangle_stars
        for(int j=1; j<=n; j++){
            if( i==1 || i==n || j==1 || j==n){
                System.out.print("*");
            }else{
                System.out.print(" ");
            }
          }
        }
    }
    public static void main(String args[]){
    hollow_rhobus(5);
    }
}