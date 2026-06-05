import java.util.ArrayList;

public class BST {

    // =====================================================
    // NODE CLASS
    // =====================================================

    static class Node {

        int data;
        Node left;
        Node right;

        public Node(int data) {

            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // =====================================================
    // INSERT FUNCTION
    // =====================================================

    public static Node insert(Node root, int val) {

        // Base case
        if (root == null) {

            root = new Node(val);
            return root;
        }

        // Go left
        if (val < root.data) {

            root.left = insert(root.left, val);
        }

        // Go right
        else {

            root.right = insert(root.right, val);
        }

        return root;
    }
     // =====================================================
    // INORDER TRAVERSAL
    // =====================================================

    public static void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);

        System.out.print(root.data + " ");

        inorder(root.right);
    }

    // =====================================================
    // PRINT PATH FUNCTION
    // =====================================================

    public static void printPath(ArrayList<Integer> path) {

        for (int i = 0; i < path.size(); i++) {

            System.out.print(path.get(i) + " ");
        }

        System.out.println();
    }

    // =====================================================
    // ROOT TO LEAF PATH FUNCTION
    // =====================================================

    public static void printRootToLeaf(Node root, ArrayList<Integer> path) {

        // Base case
        if (root == null) {
            return;
        }
        // ================================================
        // STEP 1:
        // Add current node into path
        // ================================================
        path.add(root.data);
        // ================================================
        // STEP 2:
        // If leaf node found
        // ================================================
        if (root.left == null &&
            root.right == null) {
            // Print path
            printPath(path);
        }
        // ================================================
        // STEP 3:
        // Go to left subtree
        // ================================================
        printRootToLeaf(root.left, path);
        // ================================================
        // STEP 4:
        // Go to right subtree
        // ================================================
        printRootToLeaf(root.right, path);

     // ================================================
        // STEP 5:
        // Remove current node
        // BACKTRACKING
        // ================================================
        path.remove(path.size() - 1);
    }
    // =====================================================
    // MAIN METHOD
    // =====================================================

    public static void main(String args[]) {

        int values[] = {8, 5, 3, 1, 4, 6, 10, 11};

        Node root = null;

        // Create BST
        for (int i = 0; i < values.length; i++) {

            root = insert(root, values[i]);
        }

        inorder(root);
      System.out.println(); //for next line

        /*
                    8
                  /   \
                 5     10
                / \      \
               3   6      11
              / \
             1   4
        */

        //ArrayList<Integer> path = new ArrayList<>();

        System.out.println( "Root to Leaf Paths:");

        printRootToLeaf(root, new ArrayList<>());
    }
}