public class MultipleInheretence {
    public static void main(String args[]){
     Bear b = new Bear();
     b.moves();
     b.eat();
    }
}

interface Herbivores{
    void moves();
}

interface Carnivores{
        void eat();
}

//multiple Inheretence
class Bear implements Herbivores, Carnivores{
       public void moves(){
        System.out.println("Hervivores animals eats non-veg ");
       }

       public void eat(){
         System.out.println("Carnivores animals eats veg ");
       }
}