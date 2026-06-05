public class reverse2 {
    public static void main(String args[]){
        int n=123456; //initialize
        int rev=0;
        while(n>0){
            int lastDigit= n%10;
            rev = (rev*10)+lastDigit;
            n= n/10;//update
        }
        System.out.println(rev);
    }
}
