public class MethodOverriding {
    public static void main(String args[]){
        Dog d1 = new Dog();
        d1.eat();
    }
}

//MethodOverriding
class Animal{

    void eat(){
        System.out.println("It is eating chicken");
    }
}
     //same funtion name eat
class Dog extends Animal{
     void eat(){
        System.out.println("It is eating");
    }
}

