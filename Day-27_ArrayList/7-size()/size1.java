/*
Syntax of ArrayList size() Method
           public int size()
*/

import java.util.*;
public class size1 {
    public static void main(String args[]) {
        //
        ArrayList<Integer> number = new ArrayList<>();
        number.add(1);
        number.add(2);
        number.add(3);
        number.add(4);
       // System.out.println(number);

        //size
        System.out.println(number.size());

        //we can iterate through loop
        for(int i =0; i<number.size(); i++){
          System.out.print(number.get(i) + " ");
        }
      System.out.println();
    }
}
