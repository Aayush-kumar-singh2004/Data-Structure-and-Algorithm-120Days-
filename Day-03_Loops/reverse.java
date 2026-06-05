public class reverse {
    public static void main(String args[]){
    //     int n=821099;
    //     while(n>0){
    //         int lastDigit=n%10;
    //         System.out.print(lastDigit);
    //         n= n/10;
    //     }
    //      System.out.println();


    //with for loop 

    for(int n=12345; n>0; n=n/10){
        int lastDigit= n%10;
        System.out.print(lastDigit);
    }
     System.out.println();
     }
    
}
