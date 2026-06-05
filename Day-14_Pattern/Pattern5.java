
public class Pattern5 {
    public static void floyds_triangle(int n) {
        // outer loop 
        int counter = 1;
        for (int i=1; i<=n; i++) {
            // inner will how mnay times counter will printed
            for (int j=1; j<=i; j++) {
                System.out.print(counter+ " ");
                counter++;
            }
            System.out.println( );
        }
    }

    public static void main(String args[]) {
        floyds_triangle(6);
    }
}
/* */
