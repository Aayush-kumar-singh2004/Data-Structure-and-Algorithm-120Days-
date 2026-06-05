
import java.util.ArrayList;
public class addAll2{
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("mango");

        System.out.println(fruits);

        ArrayList<String> vegetable = null;
        fruits.addAll(vegetable);// throws NullPointerException

    }
}