import java.util.Scanner;

public class while2 {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:");
        int n = sc.nextInt();
        int count= 1;
        while(count <= n){
            System.out.println(count);
            count= count+1;
        }
    }
    
}
