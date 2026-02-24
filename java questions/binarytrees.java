import java.util.*;

public class binarytrees {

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

    static class BinaryTree {
        static int idx = -1;
        public static Node buildTree(int nodes[]) {   // to build a binary tree
            idx++;
            if(nodes[idx] == -1) {
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }
    }

    public static void preOrder(Node root) {     //root -> left subtree -> right subtree
        if(root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static boolean uniValuated(Node root, int n) {
        if(root == null) {
            return true;
        }
        //static int n = root.data;
        if(root.left.data == n && root.right.data == n) {
            if(!uniValuated(root.left, n)) {
                return false;
            }
            if(!uniValuated(root.right, n)) {
                return false;
            }
        }
        return false;
    }

    public static void  binaryInvert(Node root) {
        if(root == null) {
            return;
        }
        Node newNode = root.left;
        root.left = root.right;
        root.right = newNode;
        binaryInvert(root.left);
        binaryInvert(root.right);
    }

    public static int deleteNodes(Node root, int n) {
        if(root == null) {
            return 0;
        }
        
        int leftNode = deleteNodes(root.left, n);
        int rightNode = deleteNodes(root.right, n);
        if(leftNode == 0 && rightNode == 0) {
            if(root.data == n) {
                root = null;
                return 0;
            }
        }
        return -1;
    }
    static int sol = 0;
    public static int maxSum(Node root) {
        if(root == null) {
            return 0;
        }
        int leftSum = maxSum(root.left);
        int rightSum = maxSum(root.right);
        int rootSum = root.data + leftSum + rightSum;
        sol = Math.max(rightSum, Math.max(rootSum, leftSum));

        return sol;
    }

    public static void main(String args[]) {
        System.out.println("Hello World");

        Node root = new Node(1);  //creating binaryTree with the help of nodes 
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        //preOrder(root);
        // int n = root.data;
        // if(uniValuated(root, n)) {
        //     System.out.print("yes");
        // } else {
        //     System.out.print("No");
        // }

        // preOrder(root);
        // System.out.println();
        // binaryInvert(root);
        
        // preOrder(root);
        // System.out.println();



        Node root1 = new Node(1);  //creating binaryTree with the help of nodes 
        root1.left = new Node(3);
        root1.right = new Node(3);
        root1.left.left = new Node(3);
        root1.left.right = new Node(2);

        preOrder(root1);
        System.out.println();
        // System.out.println(deleteNodes(root1, 3));
        // preOrder(root1);
        System.out.println("max sum = " + maxSum(root));
    }
}