//PRINT EVEN OR ODD NUMBER USING TERNARY OPERATOR
public class Texample {
    public static void main(String args[]){
        int number = 56;

        // ternary operator
        // String result = (number%2 ==0)?"even":"odd";
        // System.out.println(result);

        // else-if
        String result;
        if(number%2 == 0){
            result= "even";
        }
        else{
            result= "odd";
        }
        System.out.println(result);
    }
}
