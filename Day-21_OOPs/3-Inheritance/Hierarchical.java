public class Hierarchical{
    public static void main(String args[]){
    Mango m1 = new Mango();
    m1.name="Mango";
    System.out.println(m1.name+ "");
    m1.weight();
    m1.color();
    m1.tasty="talk";
    System.out.println(m1.tasty +"");
    m1.seasonMay();

    // Apple
    Apple a1 = new Apple();
    a1.name="Apple";
    System.out.println(a1.name+ "");
    a1.weight();
    a1.number=14;
    System.out.println(a1.number +"");
    a1.seasonJune();

    //Potato
     Potato p1 = new Potato();
    p1.name="Potato";
    System.out.println(p1.name+ "");
    p1.weight();
    p1.color();
    System.out.println(a1.number +"");
    p1.seasonJan();
    }
}

//Parents class 
class Fruits{
    String name;
    
    void weight(){
        System.out.println("Weight of this fruits is : 10 kg ");
    }

    void color(){
        System.out.println("green");
    }
}
 //Hybrid Inheritance 
 // Derived class using Base class/Parents class
  // Derive-1
class Mango extends Fruits{
    String tasty;

    void seasonMay(){
        System.out.println(" Available in May ");
    }
}
//derive-2
class Apple extends Fruits {
    int number;

     void seasonJune(){
        System.out.println(" Available in june ");
    }
}

// Derive-3
class Potato extends Fruits{

     void seasonJan(){
        System.out.println(" Available in january ");
    }
}