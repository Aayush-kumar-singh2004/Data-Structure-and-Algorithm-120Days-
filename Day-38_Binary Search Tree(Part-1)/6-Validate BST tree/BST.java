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
    // VALIDATE BST
    // =====================================================

    public static boolean isValidBST(Node root, Node min, Node max) {

        // Base Case
        if (root == null) {
            return true;
        }

        // Check min condition
        if (min != null && root.data <= min.data) {
            return false;
        }

        // Check max condition
        if (max != null && root.data >= max.data) {
            return false;
        }

        // Check left and right subtree
        return isValidBST(root.left, min, root) &&
               isValidBST(root.right, root, max);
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

        boolean valid = isValidBST(root, null, null);

        System.out.println("Is Valid BST : " + valid);
    }
}