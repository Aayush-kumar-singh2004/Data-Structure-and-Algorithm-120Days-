public class AddMiddle {
  public static class Node{
        int data;
        Node next;


    public Node(int data){
        this.data = data;
        this.next = null;
      }
    }
    public static Node head;
    public static Node tail;

    //addFirst in linked list
    public void addFirst(int data){
        //step-1: create new Node
        Node newNode = new Node(data);
         if(head == null){
            head=tail=newNode;
            return;
         }
        //step-2: newNode next = head
        newNode.next = head;//Link
        //step-2: head = newNod
        head = newNode;   
    }
     //addLast in linked list
    public void addLast(int data){
        //step-1: create new Node
        Node newNode = new Node(data);
         if(head == null){
            head=tail=newNode;
            return;
         }
        //step-2: newNode next = head
        tail.next = newNode;
        //step-2: head = newNod
        tail = newNode;
    }

    public void print(){
       
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

     //AddMiddle
     public void add(int idx, int data){
        Node newNode = new Node(data);
        Node temp = head;
        int i=0;
        while(i < idx-1){
            temp = temp.next;
            i++;
        }
        // i =idx-1; => temp->prev
        newNode.next = temp.next;
        temp.next = newNode;
     }


    public static void main(String args[]){
    AddMiddle ll = new AddMiddle();
    ll.addFirst(2);
    ll.addFirst(1);
    ll.addLast(3);
    ll.addLast(4);
    ll.add(2, 9);
     ll.print();
    }
}

