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

        if (root == null) {

            root = new Node(val);
            return root;
        }

        if (val < root.data) {

            root.left = insert(root.left, val);
        }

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
    // FIND INORDER SUCCESSOR
    // =====================================================

    public static Node inorderSuccessor(Node root) {

        // Move to leftmost node
        while (root.left != null) {

            root = root.left;
        }

        return root;
    }

    // =====================================================
    // DELETE FUNCTION
    // =====================================================

    public static Node delete(Node root, int val) {

        // ================================================
        // SEARCH NODE
        // ================================================

        if (root.data <val) {

            root.right = delete(root.right, val);
        }

        else if (root.data > val) {

            root.left = delete(root.left, val);
        }

        // ================================================
        // NODE FOUND
        // ================================================

        else {

            // ============================================
            // CASE 1:
            // LEAF NODE
            // ============================================

            if (root.left == null && root.right == null) {

                return null;
            }

            // ============================================
            // CASE 2:
            // ONLY RIGHT CHILD
            // ============================================

            if (root.left == null) {

                return root.right;
            }

            // ============================================
            // CASE 2:
            // ONLY LEFT CHILD
            // ============================================

            else if (root.right == null) {

                return root.left;
            }

            // ============================================
            // CASE 3:
            // TWO CHILDREN
            // ============================================

            Node IS = inorderSuccessor(root.right);

            // Replace value
            root.data = IS.data;

            // Delete inorder successor
            root.right = delete(root.right, IS.data);
        }

        return root;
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

        // Print before deletion
        System.out.println("Before Deletion:");

        inorder(root);

        System.out.println();

        // Delete node
        root = delete(root, 1);

        // Print after deletion
        System.out.println("After Deletion:");

        inorder(root);
    }
}