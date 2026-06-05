import java.util.LinkedList;

public class ClassRoom{
    public static void main(String args[]){
        //create
        LinkedList <Integer> list = new LinkedList<>();
        //add
        list.addLast(1);
        list.addLast(2);
        list.addFirst(0);
        System.out.println(list);
        //remove
        list.removeFirst();
        list.removeLast();
        System.out.println(list);
        
    }
}