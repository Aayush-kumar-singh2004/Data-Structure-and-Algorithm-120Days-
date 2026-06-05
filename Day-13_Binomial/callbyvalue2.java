public class callbyvalue2{

    public static void swap(int x, int y){

        int temp = x;
        x=y;
        y=temp;
        
    }

    public static void main(String[] args) {
        // swap- exchange value
        int a = 6;
        int b = 7;
       swap(a, b);
       System.out.println("a =" + a);
    System.out.println("b =" + b);
     }
}