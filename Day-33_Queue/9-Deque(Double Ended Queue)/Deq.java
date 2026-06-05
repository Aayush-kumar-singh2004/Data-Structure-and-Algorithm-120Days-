import java.util.*;
public class Deq{
    public static void main(String[] args) {
        Deque<Integer> deque = new LinkedList<>();

        deque.addFirst(1);
        deque.addFirst(2);
        deque.addFirst(3);
         System.out.println(deque);
        deque.addLast(6);
       System.out.println(deque);

       deque.removeFirst();
       System.out.println(deque);

       
       System.out.println("getFirst= " + deque.getFirst());
       System.out.println("getFirst= " + deque.getLast());


        
    }
}