 import java.util.Scanner;

 public class Taxexample {
    public static void main (String args[]){
    Scanner sc = new Scanner(System.in);
    int income = sc.nextInt();
    int tax; //empty variable java auto let 0

    if(income<500000){
        tax = 0;
    }
    else if(income>=500000 && income<100000){
        tax = (int) (income*0.2);      //20%= 20/100;
    }
    else {
        tax = (int) (income*0.3);     //30%= 30/100;
    }
    
        System.out.println("Your income tax is:" + tax);
    
}
}
