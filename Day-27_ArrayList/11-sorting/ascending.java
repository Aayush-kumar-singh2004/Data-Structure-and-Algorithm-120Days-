// import java.util.ArrayList;
// import java.util.Collections;
import java .util.*;

public class ascending{
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(7);
        list.add(2);
        list.add(9);
        list.add(23);

        //Printing before sorting
        System.out.println("Before sorting" +list);

        //Sorting in ascending oder
        Collections.sort(list);

        System.out.println("After sorting" + list);


        //sorting in descending
        Collections.sort(list, Collections.reverseOrder());

        System.out.println("sorting in descending order" + list);
    }
}