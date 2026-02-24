public class AVLTrees {

    static class Node {
        int data, height;
        Node left, right;
        Node(int data) {
            this.data = data;
            height = 1;
        }
    }
    
    public static Node root;

    public static int height(Node root) {
        if(root == null) {
            return 0;
        }
        return root.height;
    }

    static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    public static Node rightRotate(Node y) {   //right rotate subTree rooted with y
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;    //perform rotations using 3 nodes
        y.left = T2;

        y.height = max(height(y.left), height(y.right)) + 1;   //update heights
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;  //return new node
    }

    public static Node leftRotate(Node x) {    //left rotate subTree rooted with x
        Node y = x.right; 
        Node T2 = y.left;

        y.left = x;     //perform rotations using 3 nodes
        x.right = T2;

        x.height = max(height(x.left), height(x.right)) + 1;    //update heights
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;  //return new root
    }

    public static int getBalance(Node root) {  //get balance factor (bf) of a node
        if(root == null) {
            return 0;
        }
        return height(root.left) - height(root.right);
    }

    public static Node insert(Node root, int key) {
        if(root == null) {
            return new Node(key);
        }
        if(key < root.data) {
            root.left = insert(root.left, key);
        }
        else if(key > root.data) {
            root.right = insert(root.right, key);
        } else {
            return root;   //duplicate keys are not allowed
        }

        root.height = max(height(root.left), height(root.right)) + 1;  //update root height

        int bf = getBalance(root);   //get root's balance factor

        if(bf > 1 && key < root.left.data) {   //left-left case
            return rightRotate(root);
        }
        if(bf < -1 && key > root.right.data) {  //right-right case
            return leftRotate(root);
        }
        if(bf > 1 && key > root.left.data) {   //left-right case
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }
        if(bf < -1 && key < root.right.data) {   //right-left case
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;  //returned if AVL balanced
    }

    public static void preOrder(Node root) {
        if(root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void main(String args[]) {
        System.out.println("Hello AVL trees ");
        root = insert(root, 10);
        root = insert(root, 20);
        root = insert(root, 30);
        root = insert(root, 40);
        root = insert(root, 50);
        root = insert(root, 25);

        preOrder(root);
    }
}