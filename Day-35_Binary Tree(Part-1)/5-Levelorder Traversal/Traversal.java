import java.util.*;

public class Traversal {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class binaryTree {
        static int idx = -1;
        public static Node buildTree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }

            Node newNode = new Node(nodes[idx]);

            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }

        // Levelorder Traversal
        public static void levelOrder( Node root ){
            if(root == null){
                return;
            }

            //Queue fifo
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);
            //Jab tak queue khali nhe hota tabb tk condition chalaiga
            while( !q.isEmpty() ){
                //ek-ek ker ke currNode ko bhr nikanainga
                Node currNode = q.remove();

                if(currNode == null){
                    System.out.println(); //for print next line
                    if(q.isEmpty()){
                        break;
                    }else{
                        q.add(null);
                    }
                }

                else{
                    System.out.print(currNode.data+ " ");
                    if(currNode.left != null){
                        q.add(currNode.left);
                    }
                    if(currNode.right != null){
                        q.add(currNode.right);
                    }
                }
            }
        }


    }

    
    public static void main(String args[]) {
        int nodes[] = {1, 2, 4, -1, -1, 5,-1, -1, 3, -1, 6, -1, -1};

        binaryTree tree = new binaryTree();

        Node root = tree.buildTree(nodes);

        tree.levelOrder(root);
    }
}
