import java.util.*;

public class Reverse{
    public static String reverseString(String str){
        Stack<Character> s = new Stack<>();
        int index=0;
        while(index < str.length()){
            s.push(str.charAt(index));
            index++;
        }

        //using string or stringBuilder
        StringBuilder result = new StringBuilder("");
        while(!s.isEmpty()){
            char curr = s.pop();
            result.append(curr);
        }
        return result.toString();
    }

    public static void main(String args[]){
        String str="ABC";
        String result = reverseString(str);
        System.out.println(result);
        
    }
}