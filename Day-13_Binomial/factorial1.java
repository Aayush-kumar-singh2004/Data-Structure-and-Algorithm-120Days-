
public class factorial1 {
  
    
    static int factorial(int n) {
        // initialize
        int f = 1;
        // loops
        for (int i = 1; i <= n; i++) {
            f = f * i;
        }
        return f;
    }

    public static void main(String args[]) {
        System.out.println(factorial(4));
    }
}
