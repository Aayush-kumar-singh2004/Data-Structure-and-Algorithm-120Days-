class LinkedList {

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node head;

    // Add Last (for testing)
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

    // Recursive Search Helper
    public int recursiveSearch(Node head, int key) {

        // Base case: not found
        if (head == null) {
            return -1;
        }

        // If found at current node
        if (head.data == key) {
            return 0;
        }

        // Search in remaining list
        int indexInRest = recursiveSearch(head.next, key);

        // If not found in rest
        if (indexInRest == -1) {
            return -1;
        }

        // Add 1 to index
        return indexInRest + 1;
    }

    // Wrapper method
    public int search(int key) {
        return recursiveSearch(head, key);
    }

    // Print List
    public void printList() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);

        list.printList();

        int result = list.search(30);

        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found");
        }
    }
}
