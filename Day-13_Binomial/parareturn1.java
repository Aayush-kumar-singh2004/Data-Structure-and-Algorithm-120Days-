import java.util.*;
public class parareturn1{
    public static int calculateSum(int num1, int num2){
        int sum1 = num1+num2;
        return sum1;
    }
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = calculateSum( a, b );
        System.out.println("Sum is : " + sum);
    }
}