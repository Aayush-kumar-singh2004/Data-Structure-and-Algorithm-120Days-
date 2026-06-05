/*
The remove() method of Java ArrayList class removes the first matching object in the ArrayList.
Syntax:
public boolean remove (Object object)  
*/

import java.util.ArrayList;

public class remove {
    public static void main(String args[]){
        //
        ArrayList<String> list = new ArrayList<>();

        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        System.out.println(list);

        //remove element from the list
        //list.remove("C");
        System.out.println(list.remove("C"));//true
        System.out.println(list);
    
    
    
    }
}
