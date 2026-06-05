public class callbyvalue1{

    public static void swap(int x, int y){

         int temp = x;
        x=y;
        y=temp;
        

    System.out.println("x =" + x);
    System.out.println("y =" + y);
    }

    public static void main(String[] args) {
        // swap- exchange value
        int a = 6;
        int b = 7;
       swap(a, b);
    
    //    swap(4, 6);
     }
}