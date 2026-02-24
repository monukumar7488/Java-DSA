import java.util.*;
import java.util.LinkedList;
import java.util.HashMap;

public class BinaryTrees {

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

        public static void preOrder(Node root) {     //root -> left subtree -> right subtree
            if(root == null) {
                return;
            }
            System.out.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
        }

        public static void inOrder(Node root) {    //left subtree -> root -> right subtree
            if(root == null) {
                return;
            }
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }

        public static void postOrder(Node root) {    //left subtree -> right subtree -> root
            if(root == null) {
                return;
            }
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + " ");
        }

        public static void levelOrder(Node root) {
            if(root == null) {
                return;
            }
            Queue<Node>q = new LinkedList<>();
            q.add(root);
            q.add(null);
            while(!q.isEmpty()) {
                Node currNode = q.remove();
                if(currNode == null) {
                    System.out.println();
                    if(q.isEmpty()) {
                        break;
                    } else {
                        q.add(null);
                    }
                } else {
                    System.out.print(currNode.data + " ");
                    if(currNode.left != null) {
                        q.add(currNode.left);
                    }
                    if(currNode.right != null) {
                        q.add(currNode.right);
                    }
                }
            }
        }

        /*public static int height(Node root) {
            if(root == null) {
                return 0;
            }
            int lh = height(root.left);
            int rh = height(root.right);

            return Math.max(lh, rh) + 1;
        }*/
    }



    public static int height(Node root) {   //calculating height in terms of Nodes in a binaryTree
        if(root == null) {
        return 0;
        }
        int lh = height(root.left);
        int rh = height(root.right);

        return Math.max(lh, rh) + 1;
    }

    public static int count(Node root) {   //calculating total number of nodes in a binaryTree
        if(root == null) {
            return 0;
        }
        int  leftCount = count(root.left);
        int rightCount = count(root.right);

        return leftCount + rightCount + 1;
    }

    public static int sum(Node root) {   //sum of all the nodes in a binaryTree
        if(root == null) {
            return 0;
        }
        int leftSum = sum(root.left);
        int rightSum = sum(root.right);

        return leftSum + rightSum + root.data;
    }

    public static int diameter(Node root) {  //diameter is the number of nodes in the longest path between 2 leaves node in binaryTree
        if(root == null) {                   //timeComplexity = O( n*2 )
            return 0;
        }
        int leftDiam = diameter(root.left);
        int leftHt = height(root.left);
        int rightDiam = diameter(root.right);
        int rightHt = height(root.right);

        int selfDiam = leftHt + rightHt + 1;  //diameter passing through root

        return Math.max(selfDiam, Math.max(leftDiam, rightDiam));
    }
    static class Info {
        int diam;
        int ht;
        public Info(int diam, int ht) {
            this.diam = diam;
            this.ht = ht;
        }
    }
    public static Info diameter2(Node root) {  //t.c = O(n)
        if(root == null) {
            return new Info(0, 0);
        }
        Info leftInfo = diameter2(root.left);
        Info rightInfo = diameter2(root.right);

        int diam =Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
        int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;

        return new Info(diam, ht);
    }

    public static boolean isSubTree(Node root, Node subRoot) {
        if(root == null) {
            return false;
        }
        if(root.data == subRoot.data) {
            if(isIdentical(root, subRoot)) {
                return true;
            }
        }
        return isSubTree(root.left, subRoot) || isSubTree(root.right, subRoot);
    }
    public static boolean isIdentical(Node node, Node subRoot) {
        if(node == null && subRoot == null) {
            return true;
        } else if(node == null || subRoot == null || node.data != subRoot.data) {
            return false;
        }

        if(!isIdentical(node.left, subRoot.left)) {
            return false;
        }
        if(!isIdentical(node.right, subRoot.right)) {
            return false;
        }

        return true;
    }

    static class Info2 {
        Node node;
        int hd;
        public Info2(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }
    public static  void topView(Node root) {
        Queue<Info2>q = new LinkedList<>();   //for level order traversal
        HashMap<Integer,Node>map = new HashMap<>();

        int min = 0, max = 0;
        q.add(new Info2(root,0));
        q.add(null);

        while(!q.isEmpty()) {
            Info2 curr = q.remove();
            if(curr == null) {
                if(q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                if(!map.containsKey(curr.hd)) {   //first time my hd is occurring
                    map.put(curr.hd, curr.node);
                }
                if(curr.node.left != null) {
                    q.add(new Info2(curr.node.left, curr.hd-1));
                    min = Math.min(min, curr.hd-1);
                }
                if(curr.node.right != null) {
                    q.add(new Info2(curr.node.right, curr.hd+1));
                    max = Math.max(max, curr.hd+1);
                }
            }
        }
        for(int i=min; i<=max; i++) {
            System.out.print(map.get(i).data + " ");
        }
        System.out.println();
    }

    public static void kthLevel(Node root, int level, int k) {    //recursive approach
        if(root == null) {
            return;
        }
        if(level == k) {
            System.out.print(root.data + " ");
            return;
        }
        kthLevel(root.left, level + 1, k);
        kthLevel(root.right, level + 1, k);
    }
    //public static void kthLevel2()       //iterative approach

    public static Node lca(Node root, int n1, int n2) {   //approach1  tc and sc = O(n)
        ArrayList<Node>path1 = new ArrayList<>();
        ArrayList<Node>path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        int i = 0;
        for(; i<path1.size() && i<path2.size(); i++) {   //lca
            if(path1.get(i) != path2.get(i)) {
                break;
            }
        }
        Node lca = path1.get(i-1);   //last equal value-> (i-1)
        return lca;
    }
    public static boolean getPath(Node root, int n, ArrayList<Node>path) {
        if(root == null) {
            return false;
        }
        path.add(root);

        if(root.data == n) {
            return true;
        }

        boolean foundLeft = getPath(root.left, n, path);
        boolean foundRight = getPath(root.right, n, path);

        if(foundLeft || foundRight) {
            return true;
        }
        path.remove(path.size()-1);
        return false;
    }

    public static Node lca2(Node root, int n1, int n2) {   //approach2    tc = O(n)  and sc = O(1)
        if(root == null || root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftLca =lca2(root.left, n1, n2);
        Node rightLca =lca2(root.right, n1, n2);

        if(rightLca == null) {
            return leftLca;
        }
        if(leftLca == null) {
            return rightLca;
        }

        return root;
    }

    public static int minDist(Node root, int n1, int n2) {  //no of minimum edges between n1 and n2 nodes
        Node lca = lca2(root, n1, n2);   //helper function
        int dist1 = lcaDist(lca, n1);
        int dist2 = lcaDist(lca, n2);

        return dist1 + dist2;
    }
    public static int lcaDist(Node root, int n) {
        if(root == null) {
            return -1;
        }
        if(root.data == n) {
            return 0;
        }

        int leftDist= lcaDist(root.left, n);
        int rightDist = lcaDist(root.right, n);

        if(leftDist == -1 && rightDist == -1) {
            return -1;
        }else if(leftDist == -1) {
            return rightDist + 1;
        } else {
            return leftDist + 1;
        }
    }

    public static int kthAncestor(Node root, int n, int k) {
        if(root == null) {
            return -1;
        }
        if(root.data == n) {
            return 0;
        }

        int leftDist = kthAncestor(root.left, n, k);
        int rightDist = kthAncestor(root.right, n, k);

        if(leftDist == -1 && rightDist == -1) {
            return -1;
        }
        int max = Math.max(leftDist, rightDist);
        if(max + 1 == k) {
            //System.out.println(root.data);
            return root.data;
        }

        return max + 1;
    }

    public static int transform(Node root) {
        if(root == null) {
            return 0;
        }

        int leftChild = transform(root.left);
        int rightChild = transform(root.right);

        int data = root.data;
        
        int newLeft = root.left == null ? 0 : root.left.data;
        int newRight = root.right == null ? 0 : root.right.data;

        root.data = newLeft + leftChild + newRight + rightChild;

        return data;
    }
    public static void preOrder(Node root) {     //root -> left subtree -> right subtree
        if(root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }



    public static void main(String args[]) {
        System.out.println("Hello Binary Tree");

        // int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        // BinaryTree tree = new BinaryTree();
        // Node root = tree.buildTree(nodes);
        //System.out.println(root.data);

        // tree.preOrder(root);
        // System.out.println();

        // tree.inOrder(root);
        // System.out.println();

        // tree.postOrder(root);
        // System.out.println();

        // tree.levelOrder(root);
        // System.out.println();

        //System.out.println(tree.height(root));



        Node root = new Node(1);  //creating binaryTree with the help of nodes 
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);


        // System.out.println(height(root));
        // System.out.println(count(root));
        // System.out.println(sum(root));

        // System.out.println(diameter(root));  //time complexity = O(n*2)

        // System.out.println(diameter2(root).diam);  //time complexity = O(n)
        // System.out.println(diameter2(root).ht);


        //subTree of another tree
        Node subRoot = new Node(2);
        subRoot.left =new Node(4);
        subRoot.right = new Node(5);
        //System.out.println(isSubTree(root, subRoot));



        
        //Top view of a tree
        //topView(root);


        //Kth level of a tree
        int k = 3;
        //kthLevel(root, 1, k);    //recursive approach
        //kthLevel2();   //iterative approach



        //Lowest Common Ancestor(LCA)
        int n1 = 4, n2 = 5;
        //System.out.println(lca(root, n1, n2).data);   //approach 1
        //System.out.println(lca2(root, n1, n2).data);  //approach 2


        //minimum distance between 2 nodes
        //System.out.println(minDist(root, n1, n2));


        //Kth Ancestor of Node
        //System.out.print(kthAncestor(root, 5, 2));


        //transform to sum tree
        Node root1 = new Node(1);  
        root1.left = new Node(2);
        root1.right = new Node(3);
        root1.left.left = new Node(4);
        root1.left.right = new Node(5);
        root1.right.left = new Node(6);
        root1.right.right = new Node(7);

        transform(root);
        preOrder(root);






        





      


    }
}