public class BST1 {

    // =====================================================
    // NODE CLASS
    // =====================================================

    static class Node {

        // Data/value stored inside node
        int data;

        // Reference of left child
        Node left;

        // Reference of right child
        Node right;

        // Constructor
        public Node(int data) {

            // Store value inside node
            this.data = data;

            // Initially children are null
            this.left = null;
            this.right = null;
        }
    }

    // =====================================================
    // INSERT FUNCTION
    // =====================================================

    public static Node insert(Node root, int val) {

        // STEP 1:
        // If root is null,
        // create new node
        if (root == null) {

            // Create node
            root = new Node(val);

            // Return node
            return root;
        }

        // STEP 2:
        // If value is smaller,
        // go to left subtree
        if (val < root.data) {

            // Recursive call on left subtree
            root.left = insert(root.left, val);
        }

        // STEP 3:
        // If value is greater,
        // go to right subtree
        else {

            // Recursive call on right subtree
            root.right = insert(root.right, val);
        }

        // STEP 4:
        // Return current root
        return root;
    }

    // =====================================================
    // INORDER TRAVERSAL
    // =====================================================

    public static void inorder(Node root) {

        // Base condition
        if (root == null) {
            return;
        }

        // Visit left subtree
        inorder(root.left);

        // Print current node
        System.out.print(root.data + " ");

        // Visit right subtree
        inorder(root.right);
    }

    // =====================================================
    // SEARCH FUNCTION
    // =====================================================

    public static boolean search(Node root, int key) {

        // CONDITION 1:
        // If node becomes null,
        // key not found
        if (root == null) {
            return false;
        }

        // CONDITION 2:
        // Key found
        if (root.data == key) {
            return true;
        }

        // CONDITION 3:
        // If key is smaller,
        // search in left subtree
        if (key < root.data) {

            return search(root.left, key);
        }

        // CONDITION 4:
        // If key is greater,
        // search in right subtree
        else {

            return search(root.right, key);
        }
    }

    // =====================================================
    // MAIN METHOD
    // =====================================================

    public static void main(String args[]) {

        // Array of values
        int values[] = {5, 1, 3, 4, 2, 7};

        // Initially tree is empty
        Node root = null;

        // =================================================
        // INSERT ALL VALUES INTO BST
        // =================================================

        for (int i = 0; i < values.length; i++) {

            // Insert one by one
            root = insert(root, values[i]);
        }

        /*
                Final BST:

                      5
                     / \
                    1   7
                     \
                      3
                     / \
                    2   4
        */

        // =================================================
        // PRINT BST USING INORDER
        // =================================================

        System.out.println("Inorder Traversal:");

        inorder(root);

        /*
            Output:

            1 2 3 4 5 7

            WHY SORTED?

            Because inorder traversal of BST
            always gives sorted order.
        */

        System.out.println();

        // =================================================
        // SEARCH ELEMENT
        // =================================================

        int key = 4;

        if (search(root, key)) {

            System.out.println(key + " Found in BST");
        }

        else {

            System.out.println(key + " Not Found in BST");
        }
    }
}