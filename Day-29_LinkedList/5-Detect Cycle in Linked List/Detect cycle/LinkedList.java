public class LinkedList {

    // Inner class to represent each node of the Linked List
    class Node {
        int data;     // stores value
        Node next;    // reference to next node

        // Constructor to create a new node
        Node(int data) {
            this.data = data;
            this.next = null; // initially next is null
        }
    }

    Node head; // head of the linked list (starting point)

    // Method to add a new node at the end of the list
    void addLast(int data) {
        Node newNode = new Node(data); // create new node
        // If list is empty, new node becomes head
        if (head == null) {
            head = newNode;
            return;
        }

        // Traverse till last node
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        // Attach new node at the end
        current.next = newNode;
    }

    // Method to create a cycle for testing
    // It connects last node to node at given index
    void createCycle(int index) {

        // If list is empty, do nothing
        if (head == null) return;

        Node cycleNode = head;

        // Move to the node at given index
        for (int i = 0; i < index; i++) {
            if (cycleNode == null)
             return; // safety check
            cycleNode = cycleNode.next;
        }

        // Find the last node
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }

        // Connect last node to cycleNode → creates cycle
        last.next = cycleNode;
    }

    // Method to detect cycle using Floyd's Cycle Detection Algorithm
    boolean hasCycle() {
        // If list has 0 or 1 node → no cycle possible
        if (head == null || head.next == null) {
            return false;
        }
        // Initialize two pointers
        Node slow = head; // moves 1 step
        Node fast = head; // moves 2 steps
        // Traverse the list
        while (fast != null && fast.next != null) {
            slow = slow.next;         // move slow by 1 step
            fast = fast.next.next;    // move fast by 2 steps
            // If both pointers meet → cycle exists
            if (slow == fast) {
                return true;
            }
        }

        // If fast reaches null → no cycle
        return false;
    }

    // Main method (execution starts here)
    public static void main(String[] args) {

        // Create first linked list
        LinkedList ll1 = new LinkedList();

        // Add elements
        ll1.addLast(1);
        ll1.addLast(2);
        ll1.addLast(3);
        ll1.addLast(4);
        ll1.addLast(5);

        // Check before creating cycle
        System.out.println("Cycle present: " + ll1.hasCycle()); 
        // Output: false (no cycle yet)

        // Create a cycle: last node connects to index 1 (value = 2)
        ll1.createCycle(1);

        // Check after creating cycle
        System.out.println("Cycle present: " + ll1.hasCycle()); 
        // Output: true (cycle exists)

        // Create second linked list with single node
        LinkedList ll2 = new LinkedList();
        ll2.addLast(10);

        // Check cycle in single node list
        System.out.println("Cycle present: " + ll2.hasCycle()); 
        // Output: false
    }
}