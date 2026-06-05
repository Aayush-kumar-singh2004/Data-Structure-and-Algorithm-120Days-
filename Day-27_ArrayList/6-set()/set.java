/* 
The set() method replaces an item at a specified position in the list and returns the item that was previously at that position.
Syntax
public T set(int index, T item)
T refers to the data type of items in the list.
*/

import java.util.ArrayList;
public class set {
    public static void main(String args[]){
        //
        ArrayList<String> cars = new ArrayList<>();

        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");

        //set
        cars.set(0, "Mercedez");
        System.out.println(cars);
    }
}
