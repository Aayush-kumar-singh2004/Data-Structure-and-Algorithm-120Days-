import java.util.HashMap;

public class Find {
     public static void main(String args[]){
        //create hashmap
      HashMap<String, Integer> hm = new HashMap<>();

      //insert(add) => O(1); put(key, value)
      hm.put("India", 150); //key: India,   Value: 150
      hm.put("USA", 200);
      hm.put("china", 20);
      System.out.println(hm);

    //size(key)
     System.out.println(hm.size());
  

     
    }
}

