
class LinkedList1 {

    class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node head;

    // Add elements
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

    // Create cycle (for testing)
    public void createCycle() {
        Node temp = head;
        Node joinNode = head.next; // cycle starts at second node

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = joinNode;
    }

    // Remove cycle
    public void removeCycle() {

        Node slow = head;
        Node fast = head;
        boolean cycle = false;

        // Step 1: Detect cycle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                cycle = true;
                break;
            }
        }

        // If no cycle
        if (!cycle) {
            return;
        }

        // Step 2: Find start of cycle
        slow = head;
        Node prev = null;

        while (slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }

        // Step 3: Remove cycle
        prev.next = null;
    }

    // Print list
    public void printList() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedList1 list = new LinkedList1();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);

        list.createCycle();   // create loop
        list.removeCycle();   // remove loop

        list.printList();     // should print normally
    }
}
