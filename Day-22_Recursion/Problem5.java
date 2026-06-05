// print the Nth Fibonacci number?
public class Problem5{
    public static int fibonacci(int n){
        if( n==0 || n==1){
            return n;
        }
        int fbN_1 = fibonacci(n-1);
        int fbN_2 = fibonacci(n-2);
          // int fb = fbN_1 + fbN_2;
        //return fb;
           return fbN_1 + fbN_2;
    }
    public static void main(String args[]){
        int n=5;
        System.out.println(fibonacci(n));
    }
}