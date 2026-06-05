import java.util.*;
public class get{
    public static void main(String args[]){
        //
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.add(50);
        System.out.println(arr);
        //get element by index
         int e = arr.get(2);
       // arr.get(2);
        System.out.println("the element at index 2 is" + e );


    }
}