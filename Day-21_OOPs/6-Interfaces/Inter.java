public class Inter{
    public static void main(String args[]){
     Queen q1 = new Queen();
     q1.moves();
    }
}
 //Interfaces
interface ChessPlayer{
    //abstraction
    void moves();
}

class Queen implements ChessPlayer {
    public void moves(){
        System.out.println("Up, down, left, right, diagonal(in all 4 direction)");
    }
}

class Rook implements ChessPlayer {
    public void moves(){
        System.out.println("Up, down, left, right");
    }
}

class King implements ChessPlayer {
    public void moves(){
        System.out.println("Up, down, left, right, diagonal-(in all 2 direction)");
    }
}