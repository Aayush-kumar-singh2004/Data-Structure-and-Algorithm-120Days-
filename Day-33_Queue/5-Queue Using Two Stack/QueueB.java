// q-2: Queue using 2 stacks

import java.util.*;



      public class QueueB {

        public static class Queue{
        
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        //empty
        public static boolean isEmpty() {
            return s1.isEmpty();
        }

        //add ->o(n)
        public static void add(int data) {
            while (!s1.isEmpty()) { //case1
                s2.push(s1.pop()); // s2 khalai raiga to s1 ko pop ker daina s2 mai 
            }

            s1.push(data);
            while (!s2.isEmpty()) { //case-2
                s1.push(s2.pop());
            }
        }

        //remove ->o(1)
        public static int remove() {
            if (isEmpty()) {
                System.out.println("queue is empty");
                return -1;
            }
            return s1.pop();
        }

        //peek -> o(1)
        public static int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return s1.peek();
        }
    }

    public static void main(String args[]) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
