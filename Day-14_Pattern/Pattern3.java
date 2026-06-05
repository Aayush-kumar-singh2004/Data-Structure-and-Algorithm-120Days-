public class Pattern3{
    public static void inverted_rotated_half_pyramid_number(int n){
    //  outer-loop -line is 5 so i runs 5 times
      for(int i=1; i<=n; i++){
        // inner loop
        for(int j=1; j<=n-i+1; j++){
            System.out.print(j+" ");
        }
        System.out.println();
      }
      
    }

    public static void main(String[] args) {
        inverted_rotated_half_pyramid_number(5);
    }
}