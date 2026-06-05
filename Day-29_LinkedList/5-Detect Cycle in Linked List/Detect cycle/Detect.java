public class Detect{
    
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node head;

    // Detect Cycle
    public boolean hasCycle() {

        if (head == null) return false;

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;           // move 1 step
            fast = fast.next.next;      // move 2 steps

            if (slow == fast) {
                return true;            // cycle detected
            }
        }

        return false; // no cycle
    }

    // Helper to create cycle (for testing)
    public void createCycle() {
        Node temp = head;
        Node second = head.next;

        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = second; // create cycle
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public static void main(String[] args) {
        Detect list = new Detect();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);
        list.createCycle(); // comment this to test no cycle

        if (list.hasCycle()) {
            System.out.println("Cycle detected");
        } else {
            System.out.println("No cycle");
        }
    }
}