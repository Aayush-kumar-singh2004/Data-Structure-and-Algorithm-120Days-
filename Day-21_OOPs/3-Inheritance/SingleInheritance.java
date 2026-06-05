public class SingleInheritance{
    public static void main(String args[]){
     Dog d1 = new Dog();
     d1.name = "Kitty";
     System.out.println("My dog name is: " + d1.name);
     d1.eat(); //calling eat function from parent class animal
     d1.leg=4;
     System.out.println("leg "+d1.leg);
     d1.bark();
     d1.sleep();

    }
}

//Single Inheritance
class Animal{
    String name;

    void eat(){
        System.out.println("eating");
    }

    void colour(){
        System.out.println("Black");
    }
}

//Derived class/ subclass/childclass

class Dog extends Animal{
    int leg;

    void bark(){
        System.out.println("Dog is Barking");
    }

    void sleep(){
        System.out.println("Dog is Sleeping");
    }
}