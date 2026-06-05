
import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueues {

    public static void main(String args[]) {
        //min hip
        // PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        //max heap
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        pq.add(3); //O(logn);
        pq.add(4);
        pq.add(1);
        pq.add(7);
        pq.add(10);

        while (!pq.isEmpty()) {
            System.out.println(pq.peek()); //O(1);
            pq.remove(); //O(logn)
        }
    }
}
