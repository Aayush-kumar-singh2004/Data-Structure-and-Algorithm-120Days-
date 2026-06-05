
import java.util.*;

public class QueueB {

    public static void reverse(Queue<Integer> q) {
        // For Stack
        Stack<Integer> s = new Stack<>();
        //loop for Queue
        while (!q.isEmpty()) {
            s.push(q.remove());
        }

        //Loop for Stack
        while (!s.isEmpty()) {
            q.add(s.pop());
        }
    }

    public static void main(String args[]) {
        // For Queue
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        reverse(q);

        //print Queue 
        while (!q.isEmpty()) {
            System.out.print(q.remove() + " ");
        }

        System.out.println();

    }
}
