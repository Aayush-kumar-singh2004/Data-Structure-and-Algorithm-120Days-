//using arrayList
import java.util.ArrayList;
public class max2{
    public static void main(String[] args) {
        //using arraylist find max number from arrayList
        ArrayList<Integer> numArray = new ArrayList<>();
         numArray.add(12);
         numArray.add(45);
         numArray.add(2);
         numArray.add(67);
         numArray.add(-8);
         numArray.add(23);

        int min = Integer.MAX_VALUE;

        for (int i = 0; i<numArray.size(); i++) {
            if(numArray.get(i) < min){
                min = numArray.get(i);
            }
        }
        System.out.println("Minimum Array is " + min);
    }
}