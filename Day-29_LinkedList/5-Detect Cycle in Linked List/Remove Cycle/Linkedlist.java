class Node {
    int data;       // value stored in node
    Node next;      // pointer to next node

    // Constructor
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Linkedlist {

    Node head; // starting node

    // Add node at end
    void addLast(int data) {
        Node newNode = new Node(data);

        // if list is empty
        if (head == null) {
            head = newNode;
            return;
        }

        // traverse to last node
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        // attach node
        temp.next = newNode;
    }

    // Create cycle for testing
    void createCycle(int index) {
        Node cycleNode = head;

        // move to index
        for (int i = 0; i < index; i++) {
            cycleNode = cycleNode.next;
        }

        // find last node
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }

        // create cycle
        last.next = cycleNode;
    }

    // Detect cycle
    boolean hasCycle() {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;         // 1 step
            fast = fast.next.next;    // 2 steps

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    // Remove cycle
    void removeCycle() {

        if (head == null || head.next == null) return;

        Node slow = head;
        Node fast = head;
        boolean cycle = false;

        // Step 1: detect cycle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                cycle = true;
                break;
            }
        }

        // if no cycle
        if (!cycle) return;

        // Step 2: find start of cycle
        slow = head;
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }

        Node cycleStart = slow;

        // Step 3: find last node of cycle
        Node last = cycleStart;
        while (last.next != cycleStart) {
            last = last.next;
        }

        // Step 4: break cycle
        last.next = null;
    }

    // Print list
    void printList() {
        Node temp = head;
        int limit = 15;

        while (temp != null && limit-- > 0) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // Main method
    public static void main(String[] args) {

        Linkedlist list = new Linkedlist();

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);

        // create cycle
        list.createCycle(2);

        System.out.println("Has Cycle: " + list.hasCycle()); // true

        // remove cycle
        list.removeCycle();

        System.out.println("Has Cycle: " + list.hasCycle()); // false

        // print list
        list.printList(); // 1 -> 2 -> 3 -> 4 -> 5 -> null
    }
}