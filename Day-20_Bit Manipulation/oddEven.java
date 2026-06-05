public class oddEven{
    
    public static void oddOReven( int n){
        int bitMask = 1;
        if( (n & bitMask) == 0){
            System.out.println("even number");
        }
        else{
            System.out.println("odd number");
        }
    }

    public static void main(String args[]){
     oddOReven(3);
        oddOReven(4);
           oddOReven(101010);
              oddOReven(1);
                 oddOReven(11);
    }
}