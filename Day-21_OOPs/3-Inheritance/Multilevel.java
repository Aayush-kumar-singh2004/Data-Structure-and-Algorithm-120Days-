public class Multilevel {
    public static void main(String args[]){
    Grappes g1 = new Grappes();
    g1.name="Grappes";
    System.out.println("This fruit name is: "+ g1.name);
    g1.testy();
    g1.weight= 5;
    System.out.println(g1.weight +"kg");
    g1.color();
    g1.season();
    }
}

// Parent class/ base class
class Fruits{
    String name;

    void testy(){
        System.out.println("This fruit is  tasty");
    }
}

//Multilevel Inheritance
//child class / derived class

class Mango extends Fruits{
    int weight;
     
     void color(){
        System.out.println("Colour is green");
    }

    
}

class Grappes extends Mango{
     

      void season(){
        System.out.println("May");
    }
}