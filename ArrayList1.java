import java.util.*;
//import java.util.Arraylist;
//import java.util.Collections;

public  class ArrayList1 {

    public static void printArrList(ArrayList<Integer> list) {   //function to print all elements in the arraylist
        for(int i=0; i<list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }

    public static void reverse(ArrayList<Integer> list) {     //function to print reverse of the arraylist
        for(int i=list.size()-1; i>=0; i--) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }

    public static int findMax(ArrayList<Integer>list) {     //function to find the maximum element in the arraylist
        int max = Integer.MIN_VALUE;
        for(int i=0; i<list.size(); i++) {
            max = Math.max(max, list.get(i));
        }
        return max;
    }

    public static void swap(ArrayList<Integer>list, int idx1, int idx2) {   //function to swap to numbers in the arraylist
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
    }

    public static int storeWater(ArrayList<Integer>height) {   //Container with most water problem solution
        int maxWater = 0;
        int lp=0, rp = height.size()-1;

        while(lp < rp) {
            int ht = Math.min(height.get(lp), height.get(rp));
            int width = rp - lp;
            int currWater = ht * width;
            maxWater = Math.max(maxWater, currWater);

            if(height.get(lp) < height.get(rp)) {
                lp++;
            } else {
                rp--;
            }
        }
        return  maxWater;
    }

    public static boolean pairSum1(ArrayList<Integer>list, int target) {  // arraylist is sorted
        int lp = 0, rp = list.size()-1;

        while(lp != rp) {
            if(list.get(lp) + list.get(rp) == target) {
                return true;
            }
            if(list.get(lp) + list.get(rp) < target) {
                lp++;
            } else {
                rp--;
            }
        }
        return false;
    }

    public static boolean pairSum2(ArrayList<Integer>list, int target) {  //arraylist is sorted and rotated
        int bp = -1;
        int N = list.size();
        for(int i=0; i<N; i++) {
            if(list.get(i) > list.get(i+1)) {
                bp = i;
                break;
            }
        }
        int lp = bp + 1;
        int rp = bp;

        while(lp != rp) {
            if(list.get(lp) + list.get(rp) == target) {
                return true;
            }
            if(list.get(lp) + list.get(rp) < target) {
                lp = (lp + 1) % N;            //using modular Arithmetic 
            } else {
                rp = (N + rp - 1) % N;
            }

        }
        return false;
    }


    public static void main(String args[]) {
        System.out.println("Hello ArrayList");

        //Creating arraylist 
        ArrayList<Integer>list = new ArrayList<>();
        list.add(1);   //To add an element in the arraylist    TC = O(1)
        list.add(2);
        list.add(3);
        list.add(4);
        //System.out.println(list);

        // printArrList(list);

        // System.out.println(list.size());          //To get the size of the arraylist

        // System.out.println(list.get(2));         //To get the value stored in the index      TC = O(1)

        // list.remove(2);                          //To remove the element in the arraylist    TC = O(n)

        // printArrList(list);

        // System.out.println(list.size());
        // list.set(1, 5);                         //To modify the value stored in the index     TC = O(n)
        // System.out.println(list.contains(1));   //To check whether the element is present in the arraylist or not    TC = O(n)

        // list.add(2, 7);             //To add (insert the element at specific index in the arraylist)   TC = O(n)


        // printArrList(list);     //function to print all elements in arraylist
        // reverse(list);         //function to print reverse of an arraylist
        // System.out.println("The Maximum element is : " + findMax(list));    //function to find the value of the maximum element
        // swap(list, 2, 3);     //function to swap 2 number in the arraylist 
        // printArrList(list);


        //inbuilt function to sort arraylist( in ascending order)
        // Collections.sort(list);
        // printArrList(list);

        //inbuilt function to sort arraylist ( in descending order)
        // Collections.sort(list, Collections.reverseOrder());
        // printArrList(list);




        //Multi-Dimensional ArrayList
        // ArrayList<ArrayList<Integer>>mainList = new ArrayList<>();
        // ArrayList<Integer>list1 = new ArrayList<>();
        // ArrayList<Integer>list2 = new ArrayList<>();
        // ArrayList<Integer>list3 = new ArrayList<>();

        // for(int i=1; i<=5; i++) {
        //     list1.add(i);
        //     list2.add(i*2);
        //     list3.add(i*3);
        // }

        // mainList.add(list1);
        // mainList.add(list2);
        // mainList.add(list3);

        // System.out.println(mainList);

        // //To print in the form of matrix
        // for(int i=0; i<mainList.size(); i++) {
        //     ArrayList<Integer>currList = mainList.get(i);
        //     for(int j=0; j<currList.size(); j++) {
        //         System.out.print(currList.get(j) + " ");
        //     }
        //     System.out.println();
        // }







        /*Q- Container with most water (LeetCode = 11)
            for given n lines on X-axis, use 2 lines to form a container such that it holds maximum water*/
        // height = [1, 8, 6, 2, 5, 4, 8, 3, 7]

        // ArrayList<Integer>height = new ArrayList<>();
        // height.add(1);
        // height.add(8);
        // height.add(6);
        // height.add(2);
        // height.add(5);
        // height.add(4);
        // height.add(8);
        // height.add(3);
        // height.add(7);
        // System.out.println(height); 
        // System.out.println(storeWater(height));


        //Q- Pair sum 1
        //   Find if any pair in a sorted arraylist has a target sum.   list = [1, 2, 3, 4, 5, 6], target = 5
        ArrayList<Integer> Sum1 = new ArrayList<>();
        Sum1.add(1);
        Sum1.add(2);
        Sum1.add(3);
        Sum1.add(4);
        Sum1.add(5);
        Sum1.add(6);
        System.out.println(pairSum1(Sum1, 5));




        //Q- Pair sum 2
        // Find if any pair in a sorted and rotated arraylist has a target sum.  list = [11, 15, 6, 8, 9, 10], target = 16
        ArrayList<Integer>sum2 = new ArrayList<>();
        sum2.add(11);
        sum2.add(15);
        sum2.add(6);
        sum2.add(8);
        sum2.add(9);
        sum2.add(10);
        System.out.println(pairSum2(sum2, 16));




        
    }
}