class Node {
    int data;
    Node next;
    Node(int data) { this.data = data; this.next = null; }
}

class LinkedList {
    Node head;
    Node tail;

    void addLast(int data) {
        Node n = new Node(data);
        if (head == null) { head = tail = n; return; }
        tail.next = n; tail = n;
    }

    boolean search(int target) {
        Node current = head;
        while (current != null) {
            if (current.data == target) return true;
            current = current.next;
        }
        return false;
    }

    int getIndex(int target) {
        Node current = head;
        int index = 0;
        while (current != null) {
            if (current.data == target) return index;
            current = current.next;
            index++;
        }
        return -1;
    }

    int getNodeAt(int position) {
        if (position < 0) return -1;
        Node current = head;
        int index = 0;
        while (current != null) {
            if (index == position) return current.data;
            current = current.next;
            index++;
        }
        return -1;
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);
        ll.addLast(40);
        // list: 10 → 20 → 30 → 40 → null

        System.out.println(ll.search(30));      // true
        System.out.println(ll.search(99));      // false

        System.out.println(ll.getIndex(30));    // 2
        System.out.println(ll.getIndex(99));    // -1

        System.out.println(ll.getNodeAt(2));    // 30
        System.out.println(ll.getNodeAt(10));   // -1
    }
}