public class Inheritance{
    public static void main(String args[]){
     Fish s1 = new Fish();
     s1.name = "Dolphin";
     System.out.println(s1.name );
     s1.eat();
     s1.leg = 2;
     System.out.println( "Fish has "+ s1.leg+ " leg");

    }
}

//Parent class or Base class
class Animal{
    String name;

    void eat(){
        System.out.println("Eating");
    }

    void breath(){
        System.out.println("Breathing");
    }
}
    //Child class or Derive class
class Fish extends Animal{
    int leg;
    int swim;

    void Swim(){
        System.out.println("Swim in water");
    }
}