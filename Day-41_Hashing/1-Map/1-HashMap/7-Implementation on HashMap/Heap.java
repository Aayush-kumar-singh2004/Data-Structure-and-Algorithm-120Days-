import java.util.HashMap;
import java.util.Set;
public class Heap{

    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();

        hm.put("India", 300);//hm.put(key, value)
        hm.put("China", 100);
        hm.put("Usa", 30);
        hm.put("Nepal", 20);
        hm.put("Srilanka", 600);
        
        System.out.println(hm);

        //Iteration on Set
        Set<String> keys = hm.keySet();
         System.out.println(keys);

         //itearte direct on set using FOREACH Loop
         for(String k : keys){
            System.out.println("key= " + k + "  Value= " + hm.get(k));
         }
    }
}