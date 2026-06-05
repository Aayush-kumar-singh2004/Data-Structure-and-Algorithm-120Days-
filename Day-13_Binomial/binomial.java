public class binomial{
     
    static int factorial(int n) {
        // initialize
        int f = 1;
        // loops
        for (int i = 1; i <= n; i++) {
            f = f * i;
        }
        return f;
    }
    public static int binCoef(int n, int r){
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_nrm = factorial(n-r);

        int binCoef = fact_n / (fact_r * fact_nrm);
        return binCoef;
    }

    public static void main (String args[]){
    System.out.println(binCoef(5,2));
    }
}