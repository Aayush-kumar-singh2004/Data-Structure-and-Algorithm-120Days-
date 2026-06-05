public class addfirst{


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
        newNode.next = head;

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
        if(head==null){
            System.out.println("LL is the empty");
            return;
        }
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data+"");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String args[]){
    addfirst ll = new addfirst();
    ll.addFirst(1);
    ll.addFirst(2);
    }
}