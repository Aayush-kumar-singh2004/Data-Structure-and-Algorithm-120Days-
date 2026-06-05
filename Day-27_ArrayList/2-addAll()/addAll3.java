import java.util.*;
public class addAll3 {
    public static void main(String args[]){
        ArrayList<String> letters = new ArrayList<>();
        letters.add("A");
        letters.add("B");
        letters.add("C");
        System.out.println(letters);

        ArrayList<String> names = new ArrayList<>();
        names.add("Adel");
        names.add("Ahmed");
        names.add("Aayush");
        System.out.println(names);
        
        letters.addAll(1, names);
        System.out.println(letters);
    }
}
