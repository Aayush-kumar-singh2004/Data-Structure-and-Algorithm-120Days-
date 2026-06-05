import java.util.*;

public class addAll{
    public static void main(String args[]){
        ArrayList<String> letters = new ArrayList<>();
        letters.add("A");
        letters.add("B");
        System.out.println(letters);


        ArrayList<String> words = new ArrayList<>();
        words.add("Apple");
        words.add("balls");
        words.add("cat");
        System.out.println(words);

        //System.out.println(letters.addAll(words));// true
         letters.addAll(words);
        System.out.println(letters);
    }
}
