/*
Example 2: Here, we use the size() method to get the number of elements in an ArrayList of strings.
 */
// Java program to demonstrate the use of 
// size() method for String ArrayList
import java.util.ArrayList;

public class size2 {

    public static void main(String[] args) {

        // Creating an ArrayList of Strings
        ArrayList<String> f = new ArrayList<>();

        // Adding elements to the ArrayList
        f.add("Apple");
        f.add("Banana");
        f.add("Orange");

        // Getting and printing the 
        // size of the ArrayList
        int s = f.size();
        System.out.println("" + s);
    }
}
