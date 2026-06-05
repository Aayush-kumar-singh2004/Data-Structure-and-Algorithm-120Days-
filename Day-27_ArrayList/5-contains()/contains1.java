// Java program to demonstrate the use of contains() 
// method with ArrayList of Strings (Names)
import java.util.ArrayList;

public class contains1 {
    public static void main(String[] args) {
      
        // Create an ArrayList of Strings
        ArrayList<String> s = new ArrayList<>();
        s.add("Ram");
        s.add("Shyam");  
        s.add("Gita"); 

        // Check if "Hari" exists in the ArrayList
        System.out.println(s.contains("Hari"));

        // Check if "Ram" exists in the ArrayList
        System.out.println(s.contains("Ram")); 
    }
}