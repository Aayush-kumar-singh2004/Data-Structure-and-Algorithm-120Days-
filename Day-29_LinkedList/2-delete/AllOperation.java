public class AllOperatin{
    class Node {
    int data;
    Node next;
    Node(int data) { this.data = data; this.next = null; }
}

class LinkedList {
    Node head;
    Node tail;

    void addFirst(int data) {
        Node n = new Node(data);
        n.next = head;
        head = n;
        if (tail == null) tail = n;
    }

    void addLast(int data) {
        Node n = new Node(data);
        if (head == null) { head = tail = n; return; }
        tail.next = n;
        tail = n;
    }

    void addAtPosition(int pos, int data) {
        if (pos < 0) { System.out.println("Invalid"); return; }
        if (pos == 0) { addFirst(data); return; }
        Node n = new Node(data);
        Node cur = head; int i = 0;
        while (cur != null && i < pos - 1) { cur = cur.next; i++; }
        if (cur == null) { System.out.println("Out of bounds"); return; }
        n.next = cur.next;
        cur.next = n;
        if (n.next == null) tail = n;
    }

    void deleteAtPosition(int pos) {
        if (head == null) { System.out.println("Empty list"); return; }
        if (pos == 0) {
            head = head.next;
            if (head == null) tail = null;
            return;
        }
        Node cur = head; int i = 0;
        while (cur != null && i < pos - 1) { cur = cur.next; i++; }
        if (cur == null || cur.next == null) {
            System.out.println("Out of bounds"); return;
        }
        Node toDelete = cur.next;
        cur.next = toDelete.next;
        if (cur.next == null) tail = cur;  // deleted the tail
    }

    void printList() {
        Node cur = head;
        while (cur != null) { System.out.print(cur.data + " → "); cur = cur.next; }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);
        ll.addLast(40);
        ll.printList();              // 10 → 20 → 30 → 40 → null

        ll.deleteAtPosition(2);
        ll.printList();              // 10 → 20 → 40 → null

        ll.deleteAtPosition(0);
        ll.printList();              // 20 → 40 → null

        ll.deleteAtPosition(1);
        ll.printList();              // 20 → null

        ll.deleteAtPosition(0);
        ll.printList();              // null  (empty list)
    }
}
}