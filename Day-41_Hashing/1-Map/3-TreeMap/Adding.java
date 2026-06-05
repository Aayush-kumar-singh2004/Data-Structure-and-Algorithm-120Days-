import java.util.TreeMap;

public class Adding {
    public static void main(String args[]){
        //create hashmap
      TreeMap<String, Integer> tm = new TreeMap<>();

      //insert(add) => O(1);
      tm.put("India", 150); //key: India,   Value: 150
      tm.put("USA", 200);
      tm.put("china", 20);
       tm.put("Indonesia", 150);

      System.out.println(tm);
      
    }
}
