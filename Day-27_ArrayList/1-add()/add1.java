import java.util.*;
//import java.util.ArrayList;
public class add1 {
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();

        //
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println(list);
        //adding a element at specified position/index;
        list.add(2, 21);
        System.out.println(list);
    }
}
