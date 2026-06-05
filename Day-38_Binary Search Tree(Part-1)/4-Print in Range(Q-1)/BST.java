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

        // If root is null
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
    // PRINT IN RANGE
    // =====================================================

    public static void printInRange(Node root, int k1, int k2) {

        // Base case
        if (root == null) {

            return;
        }

        // ================================================
        // CASE 1:
        // Current node lies inside range
        // ================================================

        if (root.data >= k1 && root.data <= k2) {

            // Visit left subtree
            printInRange(root.left, k1, k2);

            // Print current node
            System.out.print(root.data + " ");

            // Visit right subtree
            printInRange(root.right, k1, k2);
        }

        // ================================================
        // CASE 2:
        // Current node smaller than k1
        // ================================================

        else if (root.data < k1) {

            // Ignore left subtree
            // Go right only
            printInRange(root.right, k1, k2);
        }

        // ================================================
        // CASE 3:
        // Current node greater than k2
        // ================================================

        else {

            // Ignore right subtree
            // Go left only
            printInRange(root.left, k1, k2);
        }
    }

    // =====================================================
    // MAIN METHOD
    // =====================================================

    public static void main(String args[]) {

        int values[] = {8, 5, 3, 1, 4, 6, 10, 11, 14};

        Node root = null;

        // Create BST
        for (int i = 0; i < values.length; i++) {

            root = insert(root, values[i]);
        }
        inorder(root);
        System.out.println();
        
        /*
                    8
                  /   \
                 5     10
                / \      \
               3   6      11
              / \           \
             1   4           14
        */

        // int k1 = 5;
        // int k2 = 12;

        System.out.println("Nodes in Range:");

        printInRange(root, 5, 12);


    }
}