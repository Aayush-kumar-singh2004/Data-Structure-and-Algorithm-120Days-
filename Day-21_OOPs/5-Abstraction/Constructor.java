//Constructor in Abstraction
public class Constructor{
    public static void main(String args[]){
     Horse h1 = new Horse();
     System.out.println(h1.color);
    }
}

abstract class Animal {
    String color;

    //create 1 constructor
    Animal(){
        color="brown";
    }

}

class Horse extends Animal{
    
    void changeColor(){
        color ="darkbrown";
    }
}

class Chicken extends Animal{
    
    void changeColor(){
        color ="Yellow";

    }
}