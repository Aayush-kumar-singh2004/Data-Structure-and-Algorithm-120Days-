
public class Superkey {
    public static void main(String args[]){
    Horse h = new Horse();
    System.out.println(h.color);

    }
}

class Animal{
        String color;
    // constructor
    Animal(){
        System.out.println("Animal constructor called");
    }
}

class Horse extends Animal{

    Horse(){
        // super(); // java called by default super(), if you want then write other wise leave
        super.color = "Brown";
         System.out.println("Horse constructor called");
    }
}