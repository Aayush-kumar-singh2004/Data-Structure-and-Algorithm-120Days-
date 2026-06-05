
import java.util.ArrayList;

public class reverse{
    public static void main(String args[]){
        ArrayList<Integer> n = new ArrayList<>();
        n.add(1);
        n.add(2);
        n.add(9);
        n.add(4);
        n.add(5);
        //Reverse print
        for(int i=n.size()-1; i>=0; i--){
            System.out.print(n.get(i) + " ");
        }
        System.out.println();
    }
}