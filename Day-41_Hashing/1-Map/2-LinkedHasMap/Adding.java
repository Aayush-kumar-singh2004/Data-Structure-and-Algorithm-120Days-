import java.util.LinkedHashMap;

public class Adding {
    public static void main(String args[]){
        //create hashmap
      LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();

      //insert(add) => O(1);
      lhm.put("India", 150); //key: India,   Value: 150
      lhm.put("USA", 200);
      lhm.put("china", 20);

      System.out.println(lhm);
      
    }
}
