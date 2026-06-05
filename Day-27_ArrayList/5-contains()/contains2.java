import java.util.ArrayList;

public class contains2 {
public static void main(String[] args) {
    //
    ArrayList<String> cars = new ArrayList<>();
    cars.add("Volvo");
    cars.add("BMW");
    cars.add("ford");
    cars.add("mazda");

    System.out.println(cars);

    //contains
    System.out.println(cars.contains("BMW"));
    System.out.println(cars.contains("Toyota"));
}
}
