import java.util.*;

public class TopViewTree {

    static class Node{
        int data;
        Node left;
        Node right;

        public Node( int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class Info{
        Node node;
        int hd;

        public Info( Node node, int hd ){
            this.node = node;
            this.hd = hd;
        }
    }

    public static void TopView(Node root){
        // Leveltraversal
        Queue<Info> q = new LinkedList<>();
        // HashMap
        HashMap<Integer, Node> map = new HashMap<>();
        int min = 0;
        int max = 0;

        q.add( new Info(root, 0));
        q.add(null);

        // condition for null

        while(!q.isEmpty()){
            Info curr = q.remove();
              if(curr == null){
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
              }
              else
              {
                //if curr exists in map ,if not then add
                if(!map.containsKey(curr.hd)){ //first time hd is occuring
                    map.put(curr.hd, curr.node);
                }

                if(curr.node.left !=null){
                    q.add(new Info(curr.node.left, curr.hd -1));
                    min = Math.min(min, curr.hd -1);
                }

                if(curr.node.left !=null){
                    q.add(new Info(curr.node.left, curr.hd -1));
                    max = Math.min(max, curr.hd +1);
                }
              }
        }

        for( int i=min; i<=max; i++){
            System.out.print(map.get(i).data+ " ");
        }
        System.out.println();

        
    }


    public static void main(String args[]){

         /*
        Tree2
              1
            /   \
          2      3
        /    \     \
      4      5      6
       
        */ 

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.right.left = new Node(5);
        root.right.right = new Node(6);

        TopView(root);
    }
}
