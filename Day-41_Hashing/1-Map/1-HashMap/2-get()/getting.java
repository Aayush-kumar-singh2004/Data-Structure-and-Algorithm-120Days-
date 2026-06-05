import java.util.HashMap;
public class getting {
 public static void main(String args[]){
        //create hashmap
      HashMap<String, Integer> hm = new HashMap<>();

      //insert(add) => O(1); put(key, value)
      hm.put("India", 150); //key: India,   Value: 150
      hm.put("USA", 200);
      hm.put("china", 20);
      System.out.println(hm);

      //get(key)
     int population= hm.get("India"); // key: "india"
     System.out.println(population);
     
    }
}
