import java.util.*;

public class SegmentTree {

    static int tree[];
    public static void init(int n) {  //initialization
        tree = new int[4 * n];
    }

    public static int buildST(int arr[], int i, int start, int end) {  //TC = O(n)   store subArray sum in a range
        if(start == end) {
            tree[i] = arr[start];
            return arr[start];
        }

        int mid =  start + (end-start)/2;
        buildST(arr, 2*i+1, start, mid);  //left subtree
        buildST(arr, 2*i+2, mid+1, end); //right subtree
        tree[i] = tree[2*i+1] + tree[2*i+2];

        return tree[i];
    }
    public static void printTree(int tree[]) {  
        for(int i=0; i<tree.length; i++) {
            System.out.print(tree[i] + " ");
        }
        System.out.println();
    }

    public static int getSum(int arr[], int qi, int qj) {   //subArray sum in a range
        int n = arr.length;
        return getSumUtil(0, 0, n-1, qi, qj);
    }
    public static int getSumUtil(int i, int si, int sj, int qi, int qj) {   //TC = O(log n)
        if(qj <= si || qi >= sj) {  //non overlapping
            return 0;
        }
        else if(si >= qi && sj <= qj) {  //complete overlapping
            return tree[i];
        } else {                          //partial overlapping
            int mid = si + (sj -si) / 2;
            int left = getSumUtil(2*i+1, si, mid, qi, qj);
            int right = getSumUtil(2*i+2, mid+1, sj, qi, qj);

            return left + right;
        }
    }

    public static void update(int arr[], int idx, int newVal) {   //update in segment tree
        int n = arr.length;
        int diff = newVal - arr[idx];
        arr[idx] = newVal;  //array update

        updateUtil(0, 0, n-1, idx, diff);  //segment tree update
    }
    public static void updateUtil(int i, int si, int sj, int idx, int diff) {  // TC = O(log n)
        if(idx > sj || idx < si) {
            return;
        }
        tree[i] += diff;
        if(si != sj) {    //non- leaf
            int mid = si + (sj-si) / 2;
            updateUtil(2*i+1, si, mid, idx, diff);  //left
            updateUtil(2*i+2, mid+1, sj, idx, diff);  //right
        }
    }


    public static void buildST1(int i, int si, int sj, int num[]) {   //store max element in a range
        if(si == sj) {
            tree[i] = num[si];
            return;
        }
        int mid = si + (sj-si) / 2;
        buildST1(2*i+1, si, mid, num);
        buildST1(2*i+2, mid+1, sj, num);
        tree[i] = Math.max(tree[2*i+1], tree[2*i+2]);
    }

    public static int getMax(int num[], int qi, int qj) {   //get max element in a range
        int n = num.length;
        return getMaxUtil(0, 0, n-1, qi, qj);
    }
    public static int getMaxUtil(int i, int si, int sj, int qi, int qj) {    // TC = O(log n)
        if(si > qj || sj < qi) {
            return Integer.MIN_VALUE;
        }
        else if(si >= qi && sj <= qj) {
            return tree[i];
        } else {
            int mid = si + (sj-si)/2;
            int leftAns = getMaxUtil(2*i+1, si, mid, qi, qj);
            int rightAns = getMaxUtil(2*i+2, mid+1, sj, qi, qj);

            return Math.max(leftAns, rightAns);
        }
    }

    public static void update1(int num[], int idx, int newVal) {
        num[idx] = newVal;   //update in array
        int n = num.length;

        updateUtil1(0, 0, n-1, idx, newVal);  //update in segment tree
    }
    public static void updateUtil1(int i, int si, int sj, int idx, int newVal) {  //TC = O(log n)
        if(idx < si || idx > sj) {
            return;
        }
        if(si == sj) {
            tree[i] = newVal;
        }
        if(si != sj) {
            tree[i] = Math.max(tree[i], newVal);
            int mid = si + (sj-si)/2;
            updateUtil1(2*i+1, si, mid, idx, newVal);
            updateUtil1(2*i+2, mid+1, sj, idx, newVal);
        }
    }

    public static void main(String args[]) {
        System.out.println("Hello Segment Tree " );
        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8};
        // int n = arr.length;

        // init(n);
        // buildST(arr, 0, 0, n-1);
        // printTree(tree);

        // System.out.println(getSum(arr, 2, 5));   //subArray sum in a range

        // update(arr, 2, 2);

        // System.out.println(getSum(arr, 2, 5));





        //Q- Maximum Element Queries
        //Given an array, we have to answer few queries
        //(a)- output maximum for the subArray[i....j].
        //(b)- update the element at index.
        int num[] = {6, 8, -1, 2, 17, 1, 3, 2, 4};
        int n = num.length;

        init(n);
        buildST1(0, 0, n-1, num);
        printTree(tree);

        System.out.println(getMax(arr, 2, 5));   //max element in a range

        update1(arr, 2, 20);

        System.out.println(getMax(arr, 2, 5));

        //for the minimum element queries problem just replace Math.max with Math.min


    }
}