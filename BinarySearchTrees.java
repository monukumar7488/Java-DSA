import java.util.*;

public class BinarySearchTrees {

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

    public static Node insert(Node root, int val) {   //building binary search tree using array
        if(root == null) {
            root = new Node(val);
            return root;
        }
        if(root.data > val) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }

        return root;
    }

    public static void inOrder(Node root) {
        if(root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public static boolean search(Node root, int key) {  //search a node in a BST
        if(root == null) {
            return false;
        }
        if(root.data == key) {
            return true;
        }
        if(root.data > key) {
            return search(root.left, key);
        } else {
            return search(root.right, key);
        }
    }

    public static Node delete(Node root, int val) {   //delete a node in a BST
        if(root.data < val) {
            root.right = delete(root.right, val);
        }
        else if(root.data > val) {
            root.left = delete(root.left, val);
        }
        else {
            if(root.left == null && root.right == null) {    //case 1 
                return null;
            }
            if(root.left == null) {               //case 2
                return root.right;
            }
            else if(root.right == null) {
                return root.left;
            }

            Node IS =findInOrderSuccessor(root.right);     //case 3
            root.data = IS.data;
            root.right = delete(root.right, IS.data);
        }

        return root;
    }
    public static Node findInOrderSuccessor(Node root) {
        while(root.left != null) {
            root = root.left;
        }
        return root;
    }

    public static void printInRange(Node root, int k1, int k2) {   //print nodes in a range
        if(root == null) {
            return;
        }
        if(root.data >= k1 && root.data <= k2) {
            printInRange(root.left, k1, k2);
            System.out.print(root.data + " ");
            printInRange(root.right, k1, k2);
        }
        else if(root.data < k1) {
            printInRange(root.left, k1, k2);
        } else {
            printInRange(root.right, k1, k2);
        }
    }

    public static void printRoot2leaf(Node root, ArrayList<Integer>path) {  //print all paths from root to leaf in BST
        if(root == null) {
            return;
        }
        path.add(root.data);
        if(root.left == null && root.right == null) {
            printPath(path);
        }

        printRoot2leaf(root.left, path);
        printRoot2leaf(root.right, path);
        path.remove(path.size()-1);
    }
    public static void printPath(ArrayList<Integer>path) {
        for(int i=0; i<path.size(); i++) {
            System.out.print(path.get(i) +  "->");
        }
        System.out.println("Null");
    }

    public static boolean isValidBST(Node root, Node min, Node max) {
        if(root == null) {
            return true;
        }
        if(min != null && root.data <= min.data) {
            return false;
        }
        else if(max != null && root.data >= max.data) {
            return false;
        }

        return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);
    }

    public static Node createMirror(Node root) {   //creating mirror of a BST
        if(root == null) {
            return null;
        }
        Node leftMirror = createMirror(root.left);
        Node rightMirror = createMirror(root.right);

        root.left = rightMirror;
        root.right = leftMirror;

        return root;
    }

    public static Node createBST(int arr[], int st, int end) {   //sorted array to balanced BST
        if(st > end) {
            return null;
        }
        int mid = (st + end) / 2;
        Node root = new Node(arr[mid]);
        root.left = createBST(arr, st, mid-1);
        root.right = createBST(arr, mid+1, end);

        return root;
    }
    public static void preOrder(Node root) {
        if(root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static Node balancedBST(Node root) {    //convert BST to balanced BST
        ArrayList<Integer>inOrder = new ArrayList<>();
        getInOrder(root, inOrder);

        root = createBST(inOrder, 0, inOrder.size()-1);

        return root;
    }
    public static void getInOrder(Node root, ArrayList<Integer> inOrder) {
        if(root == null) {
            return;
        }
        getInOrder(root.left, inOrder);
        inOrder.add(root.data);
        getInOrder(root.right, inOrder);
    }
    public static Node createBST(ArrayList<Integer>inOrder, int st, int end) {
        if(st > end) {
            return null;
        }
        int mid = (st + end) / 2;
        Node root = new Node(inOrder.get(mid));
        root.left = createBST(inOrder, st, mid-1);
        root.right = createBST(inOrder, mid+1, end);

        return root;
    }

    public static int maxBST = 0;   //size of largest BST in Binary Tree
    static class Info {
        boolean isBST;
        int size;
        int min;
        int max;
        public Info(boolean isBST, int size, int min, int max) {
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }
    }
    public static Info largestBST(Node root) {
        if(root == null) {
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }
        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);
        int size = leftInfo.size + rightInfo.size + 1;
        int min = Math.min(root.data, Math.min(leftInfo.min, rightInfo.min));
        int max = Math.max(root.data, Math.max(leftInfo.max, rightInfo.max));

        if(root.data <= leftInfo.max || root.data >= rightInfo.min) {
            return new Info(false, size, min, max);
        }
        if(leftInfo.isBST && rightInfo.isBST) {
            maxBST = Math.max(maxBST, size);
            return new Info(true, size, min, max);
        }

        return new Info(false, size, min, max);
    }

    public static Node mergeBSTs(Node root1, Node root2) {  //merge 2 BSTs
        ArrayList<Integer>arr1 = new ArrayList<>();
        getInOrder(root1, arr1);

        ArrayList<Integer>arr2 = new ArrayList<>();
        getInOrder(root2, arr2);

        int i = 0, j = 0;
        ArrayList<Integer>finalArr = new ArrayList<>();
        while(i < arr1.size() && j < arr2.size()) {
            if(arr1.get(i) <= arr2.get(j)) {
                finalArr.add(arr1.get(i));
                i++;
            } else {
                finalArr.add(arr2.get(j));
                j++;
            }
        }
        while(i < arr1.size()) {
            finalArr.add(arr1.get(i));
            i++;
        }
        while(j < arr2.size()) {
            finalArr.add(arr2.get(j));
            j++;
        }

        return createBST(finalArr, 0, finalArr.size()-1);
    }

    public static void main(String args[]) {
        System.out.println("Hello BST");


        // int values[] = {5, 1, 3, 4, 2, 7};  //building BST using array
        // Node value = null; 
        // for(int i=0; i<values.length; i++) {
        //     value = insert(value, values[i]);
        // }
        // inOrder(value);
        // System.out.println();



        Node root = new Node(8);
        root.left = new Node(5);
        root.left.left = new Node(3);
        root.left.right = new Node(6);
        root.left.left.left = new Node(1);
        root.left.left.right = new Node(4);

        root.right = new Node(10);
        root.right.right = new Node(11);
        root.right.right.right = new Node(14);


        // if(search(root, 14)) {          //Search in a BST
        //     System.out.println("Key Found");
        // } else {
        //     System.out.println("Key Not Found");
        // }


        // inOrder(root);
        // root = delete(root, 1);     //delete a node is a BST
        // System.out.println();
        // inOrder(root);




        // printInRange(root, 5, 12);    //print in a range in BST 
        // System.out.println();



        // printRoot2leaf(root, new ArrayList<>());   //print all possible paths from root to leaf nodes
        // System.out.println();



        // if(isValidBST(root, null, null)) {      //validate BST(check if each node satisfy the properties of BST or not)
        //     System.out.println("BST is valid");
        // } else {
        //     System.out.println("BST is not valid");
        // }



        // inOrder(root);
        // System.out.println();
        // root = createMirror(root);   //creating a mirror image  of a BST (reversing the nodes of a BST)
        // inOrder(root);
        // System.out.println();




        // int arr[] = {3, 5, 6, 8, 10, 11, 12};       //Sorted array to Balanced BST(BST with minimum possible height)
        // Node root1 = createBST(arr, 0, arr.length-1);
        // preOrder(root1);
        // System.out.println();




        Node root2 = new Node(8);
        root2.left = new Node(6);
        root2.left.left = new Node(5);
        root2.left.left.left = new Node(3);

        root2.right = new Node(10);
        root2.right.right = new Node(11);
        root2.right.right.right = new Node(12);


        // root2 = balancedBST(root2);   //convert BST to balanced BST
        // preOrder(root2);
        // System.out.println();



        Node root3 = new Node(50);
        root3.left = new Node(30);
        root3.left.left = new Node(5);
        root3.left.right = new Node(20);

        root3.right = new Node(60);
        root3.right.left = new Node(45);
        root3.right.right = new Node(70);
        root3.right.right.left = new Node(65);
        root3.right.right.right = new Node(80);


        // Info info = largestBST(root3);     //size of largest BST in BinaryTree
        // System.out.println("Largest BST size = " + maxBST);




        Node root4 = new Node(2);
        root4.left = new Node(1);
        root4.right = new Node(4);

        Node root5 = new Node(9);
        root5.left = new Node(3);
        root5.right = new Node(12);


        Node root6 = mergeBSTs(root4, root5);    //merge 2 BSTs into one BST
        preOrder(root6);




    }
}