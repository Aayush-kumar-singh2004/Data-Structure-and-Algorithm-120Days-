
public class Traversal {
    static class Node{
        int data;
        Node left;
        Node right;

        //constructor
        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

  // to find non-identical
  public static boolean isIdentical( Node node, Node subRoot){

    if( node == null && subRoot == null ){
        return true;
    }else if( node == null || subRoot == null || node.data != subRoot.data){
        return false;
    }

    if( !isIdentical(node.left, subRoot.left)){
        return true;
    }

    if(! isIdentical( node.right, subRoot.right)){
        return false;
    }
    //kuch nhe toh
    return true;
  }

  public static boolean isSubtree( Node root, Node subRoot){
    if( root == null ){
        return false;
    }
    if( root.data == subRoot.data){
        if(isIdentical(root, subRoot)){
            return true;
        }
    }

    return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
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


        //subtree
        
        /*
              1
            /   \
          2      3
          
        */

        Node subtree = new Node(1);
        subtree.left = new Node(2);
        subtree.right = new Node(3);

        System.out.println(isSubtree(root, subtree));
    }
}
