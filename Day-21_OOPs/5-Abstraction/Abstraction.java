


public class Abstraction {

    public static void main(String[] args) {
        Horse s1 = new Horse();
        s1.eat();
        s1.walk();

        Chicken c1 = new Chicken();
        c1.eat();
        c1.walk();
        //Animal is abstract; cannot be instantiated
        //Animal a = new Animal();
     }
  }

//
abstract class Animal {

    //non-Abstract or Function
    void eat() {

        System.out.println("eating");
    }

    //Abstarct method or Function
    abstract void walk();
}

class Horse extends Animal {

    void walk() {
        System.out.println("walk on 4 leg");
    }
}

class Chicken extends Animal {

    void walk() {
        System.out.println("walk on 2 leg");
    }
}
