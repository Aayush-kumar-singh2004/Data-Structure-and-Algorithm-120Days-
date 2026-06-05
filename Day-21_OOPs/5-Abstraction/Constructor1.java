// Constructor in Abstraction how its call which 1 execute first
public class Constructor1{
    public static void main(String args[]){
        // hierarchical Animal-->Horse-->Mustang
     Mustang myHorse = new Mustang();
    }
}

abstract class Animal {
    String color;
    //create 1 constructor
    Animal(){
        System.out.println("Animal Constructor is called");
    }
}

class Horse extends Animal{
     Horse() {
        System.out.println("Horse Constructor is called");
    }
    void changeColor(){
        color ="darkbrown";
    }
}

class Mustang extends Horse{
     Mustang() {
        System.out.println("Mustang Constructor is called");
    }
}

class Chicken extends Animal{
    void changeColor(){
        color ="Yellow";
    }
}