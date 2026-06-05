public class Merge {

    // ✅ ADDED: Node class (you forgot this → caused many errors)
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head; // ✅ ADDED: head (you were using it in main)

    // ✅ ADDED: addFirst method (you used it in main but not defined)
    void addFirst(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // ✅ ADDED: print method (you used it in main but not defined)
    void print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // MID FUNCTION
    private Node getMid(Node head){
        Node slow = head;
        Node fast = head.next;

        // traverse to find middle
        while(fast != null && fast.next != null){
            slow = slow.next;

            // ❌ YOUR CODE: fast = slow.next.next;
            // ✅ FIXED:
            fast = fast.next.next; // move fast by 2 steps
        }

        return slow; // mid node
    }
     
    // MERGE FUNCTION
    private Node merge(Node head1, Node head2){

        Node mergedLL = new Node(-1); // dummy node
        Node temp = mergedLL;

        // merge both sorted lists
        while(head1 != null && head2 != null){

            if(head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
            }else{
                temp.next = head2;
                head2 = head2.next;
            }

            temp = temp.next;
        }

        // remaining elements of head1
        while(head1 != null){
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        // remaining elements of head2
        while(head2 != null){
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }

        return mergedLL.next; // return actual head
    }

    public Node mergeSort(Node head){

        // base case
        if(head == null || head.next == null){
            return head;
        }

        // ❌ YOUR CODE: Node mid = getMid();
        // ✅ FIXED: pass head
        Node mid = getMid(head);

        // split list into two halves
        Node rightHead = mid.next;
        mid.next = null;

        // ❌ YOUR CODE: MergeSort vs mergeSort mismatch
        // ✅ FIXED: correct method name
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        // merge sorted halves
        return merge(newLeft, newRight);
    }

    public static void main(String args[]){

        // ❌ YOUR CODE: LinkedList ll = new LinkedList();
        // ✅ FIXED: using same class (Merge)
        Merge ll = new Merge();

        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(5);

        // list: 5 -> 4 -> 3 -> 2 -> 1
        System.out.print("Before: ");
        ll.print();

        // ❌ YOUR CODE: ll.mergeSort (method name mismatch)
        // ✅ FIXED
        ll.head = ll.mergeSort(ll.head);

        System.out.print("After: ");
        ll.print();
    }
}