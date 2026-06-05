
public class Hybrid {
    public static void main(String args[]){
        //SHARK
        Shark s1 = new Shark();
        s1.name="Shark";
        System.out.println(s1.name +"");
        s1.fly();
        s1.color();


        //
        Dog d1 = new Dog();
       
        s1.name="Dog";
        System.out.println(s1.name +"");
        d1.brid();

    }    
}

class Animals{
    String name;
    void fly(){
        System.out.println("flying");
    }

    void brid(){
        System.out.println("Chines");
    }
}
 //Hybrid Inheritance
//derived class-1 from parent animal
class Fish extends Animals{
      void color(){
        System.out.println("white");
      }
}
//derived class-1 from parent Fish
class Shark extends Fish{
         
}
//derived class-2 from parent Fish
class Dolphin extends Fish{

}



//derived class-2 from parent animal
class Birds extends Animals{
       
}
//derived class-1 from parent Birds
class Peacock extends Birds{

}



////derived class-3 from parent animal
class Mammals extends Animals{
    void meou(){
        System.out.println("crying");
    }
}
//derived class-1 from parent Mammals
class Cat extends Mammals{
    
}

//derived class-2 from parent Mammals
class Dog extends Mammals{
    
}