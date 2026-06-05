/* 
Java ArrayList remove(int index) method
The remove (int index) method of Java ArrayListclass removes an element of specified index of the ArrayList.
Syntax:
public E remove (int index)  
*/
import java.util.*;

public class remove1 {
    public static void main(String[] args) {
        //
        ArrayList<String> list = new ArrayList<>();

        list.add("red");
        list.add("blue");
        list.add("green");
        System.out.println(list);
        //remove
        //System.out.println(list.remove(0));
        list.remove(2);
        System.out.println(list);
        
    }
}
