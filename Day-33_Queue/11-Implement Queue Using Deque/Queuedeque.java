
import java.util.*;

public class Queuedeque {

    public static class Queue {

        Deque<Integer> deque = new LinkedList<>();

        //push => addLast
        public void add(int data) {
            deque.addLast(data);
        }

        //pop => removeFirst
        public int remove() {
            return deque.removeFirst();
        }

        //peek => getLast
        public int peek(){
            return deque.getFirst();
        }

    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);

        System.out.println("Peek =" + q.peek());
        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.remove());
    }
}
