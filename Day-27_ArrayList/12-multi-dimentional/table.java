import java.util.*;

public class table{
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();

        ArrayList<Integer> list1 = new ArrayList<>();//list1 arrayList
        ArrayList<Integer> list2 = new ArrayList<>();//list1 arrayList
        ArrayList<Integer> list3 = new ArrayList<>();//list1 arrayList

        //lop
        for(int i=1; i<=5; i++){
            list1.add(i*1); //1 2 3 4 5
            list2.add(i*2);//2 4 6 8 1 0
            list3.add(i*3);//3 6 9 12 15
        }
        
        //add allList to mainList
        mainList.add(list1);
        mainList.add(list2);
        mainList.add(list3);
        //we can remove
        list2.remove(2);
        list2.remove(3);
        
        System.out.println(mainList);

        //nestedLoop
        for(int i=0; i<mainList.size(); i++){
            ArrayList<Integer> currList = mainList.get(i);
            for(int j=0; j<currList.size(); j++){
                System.out.print(currList.get(j) + " ");
            }
              System.out.println();
        }
    }
}