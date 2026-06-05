
import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueues {

    static class Student implements Comparable<Student> {

        String name;
        int rank;

        //constructor
        public Student(String name, int rank) {
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student s2) {

             // Ascending order
            return this.rank - s2.rank;
        }
    }

    public static void main(String[] args) {
        //Aascending by default
        // PriorityQueue<Student> pq = new PriorityQueue<>();

          PriorityQueue<Student> pq = new PriorityQueue<>(Comparator.reverseOrder());

        pq.add( new Student("A", 4));
        pq.add( new Student("B", 2));
        pq.add( new Student("D", 7));
        pq.add( new Student("C", 1));

        while( !pq.isEmpty()){
            System.out.println(pq.peek().name + "->" + pq.peek().rank);

            pq.remove();
        }
    }
}
