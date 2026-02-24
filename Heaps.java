import java.util.*;

public class Heaps {

    static class Student implements Comparable<Student> {
        String name;
        int rank;
        public Student(String name, int rank) {
            this.name = name;
            this.rank = rank;
        }
        @Override
        public int compareTo(Student s2) {
            return this.rank - s2.rank;  //sort in ascending order
        }
    }

    static class Heap {
        ArrayList<Integer>arr = new ArrayList<>();
        public void add(int data) {                     // tc = O(log n)
            arr.add(data);  //add at last index

            int x = arr.size() - 1;  //child idx
            int par = (x - 1) / 2;  //parent idx

            while(arr.get(x) < arr.get(par)) {     //minHeap
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x = par;
                par = (x - 1) / 2;
            }
        }

        public int peek() {    //get minimum in heap
            return arr.get(0);
        }

        public int remove() {
            int data = arr.get(0);

            int temp = arr.get(0);   //swap first with last
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1, temp);

            arr.remove(arr.size()-1);  //delete last

            heapify(0);   //special function call heapify

            return data;
        }

        public boolean isEmpty() {
            return arr.size() == 0;
        }

        private void heapify(int i) {    //tc = O(log n)
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int minIdx = i;

            if(left < arr.size() && arr.get(minIdx) > arr.get(left)) {
                minIdx = left;
            }
            if(right < arr.size() && arr.get(minIdx) > arr.get(right)) {
                minIdx = right;
            }

            if(minIdx != i) {         //swap
                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);

                heapify(minIdx);
            }
        }
    }

    public static void heapSort(int arr[]) {    // tc = O(n * log n)
        int n = arr.length;    //build maxHeap
        for(int i=n/2; i>=0; i--) {    //or we can use n/2-1 instead of n/2 because it includes an extra iteration
            heapify(arr, i, n);
        }
                //push largest at the end
        for(int i=n-1; i>0; i--) {   
            int temp = arr[0];        //swap first(largest) with last
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, 0, i);
        }
    }
    public static void heapify(int arr[], int i, int size) {
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        int maxIdx = i;

        if(left < size && arr[left] > arr[maxIdx]) {
            maxIdx = left;
        }
        if(right < size && arr[right] > arr[maxIdx]) {
            maxIdx = right;
        }

        if(maxIdx != i) {
            int temp = arr[i];   //swap
            arr[i] = arr[maxIdx];
            arr[maxIdx] = temp;

            heapify(arr, maxIdx, size);
        }
    }

    static class Point implements Comparable<Point> {  //nearby cars
        int x;
        int y;
        int distSq;
        int idx;
        public Point(int x, int y, int distSq, int idx) {
            this.x = x;
            this.y = y;
            this.distSq = distSq;
            this.idx = idx;
        }
        @Override
        public int compareTo(Point p2) {
            return this.distSq - p2.distSq;
        }
    }

    static class Row implements Comparable<Row> {   //weakest soldiers
        int soldiers;
        int idx;
        public Row(int soldiers, int idx) {
            this.soldiers = soldiers;
            this.idx = idx;
        }
        @Override
        public int compareTo(Row r2) {
            if(this.soldiers == r2.soldiers) {
                return this.idx - r2.idx;
            } else {
                return this.soldiers - r2.soldiers;
            }
        }
    }

    static class Pair implements Comparable<Pair> {   //sliding window maximum
        int val;
        int idx;
        public Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }
        @Override
        public int compareTo(Pair p2) {
            return p2.val - this.val;    //descending order sorting (high priority to high value)
        }
    }

    public static void main(String args[]) {
        System.out.println("Hello Heaps  / Priority Queue");

        PriorityQueue<Integer> pq = new PriorityQueue<>();  //sort in ascending order
        //PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());  //sort in descending order
        // pq.add(3);
        // pq.add(4);
        // pq.add(1);
        // pq.add(7);
        // while(!pq.isEmpty()) {
        //     System.out.println(pq.peek());
        //     pq.remove();
        // }



        //Priority Queue For Objects
        PriorityQueue<Student> p = new PriorityQueue<>();
        // p.add(new Student("A", 4));
        // p.add(new Student("B", 5));
        // p.add(new Student("C", 2));
        // p.add(new Student("D", 12));
        // while(!p.isEmpty()) {
        //     System.out.println(p.peek().name + "->" + p.peek().rank);
        //     p.remove();
        // }





        //heap concept
        Heap h = new Heap();
        // h.add(3);
        // h.add(4);
        // h.add(1);
        // h.add(5);

        // while(!h.isEmpty()) {    //print in ascending order
        //     System.out.println(h.peek());
        //     h.remove();
        // }



        //HeapSort    tc = O(n * log n)
        int arr[] = {1, 2, 4, 5, 3};
        // heapSort(arr);
        // for(int i=0; i<arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }
        // System.out.println();




        //Nearby Cars
        //we are given N points in a 2D plane which are locations of N cars. If we are at origin, print the nearest k cars.
        //c0(3, 3)  ,  c1(5, -1)  ,  c2(-2, 4)   and k = 2
        int pts[][] = {{3,3}, {5,-1}, {-2,4}};
        //int k = 2;

        PriorityQueue<Point> pq1 = new PriorityQueue<>();
        // for(int i=0; i<pts.length; i++) {
        //     int distSq = pts[i][0] * pts[i][0]  +   pts[i][1] * pts[i][1];
        //     pq1.add(new Point(pts[i][0], pts[i][1], distSq, i));
        // }

        // for(int i=0; i<k; i++) {   //nearest k cars
        //     System.out.println("C" + pq1.remove().idx);
        // }
        // System.out.println();




        //Connect N ropes
        /*Given N ropes of different lengths, the task is to connect these ropes into one rope with minimum cost, such 
        that the cost to connects two ropes is equal to the sum of their  lengths.
        rope = {4, 3, 2, 6}
        rope2 ={2, 3, 3, 4, 6} */
        int ropes[] = {2, 3, 3, 4, 6};
        PriorityQueue<Integer> pq3 = new PriorityQueue<>();
        // for(int i=0; i<ropes.length; i++) {
        //     pq3.add(ropes[i]);
        // }
        // int cost = 0;
        // while(pq3.size() > 1) {
        //     int min = pq3.remove();
        //     int min2 = pq3.remove();
        //     cost += min + min2;

        //     pq3.add(min+min2); 
        // }
        // System.out.println("The Minimum cost to connect N ropes = " + cost);






        //Weakest Soldiers
        /*we are given an m X n binary matrix of 1's(soldiers) and 0's(civilians). The soldiers are positioned in front
        of the civilians. That is , all the 1's will appear to the left of all the 0's in each row.
        A row i is weaker than a row j if one of the following is true.
        -The number of soldiers in row i is less than the number of soldiers in row j.
        -Both rows have the same number of soldiers and i < j.
        Find the k weakest rows.
        m = 4, n = 4, k = 2
        1 0 0 0
        1 1 1 1
        1 0 0 0 
        1 0 0 0 */
        int army[][] = {{1, 0, 0, 0}, {1, 1, 1, 1}, {1, 0, 0, 0}, {1, 0, 0, 0}};
        int key = 2;

        PriorityQueue<Row>pq4 = new PriorityQueue<>();
        // for(int i=0; i<army.length; i++) {
        //     int count = 0;
        //     for(int j=0; j<army[0].length; j++) {
        //         count += army[i][j] == 1 ? 1 : 0;
        //     }
        //     pq4.add(new Row(count, i));
        // }

        // for(int i=0; i<key; i++) {
        //     System.out.println("R" + pq4.remove().idx);
        // }






        //Sliding Window Maximum / maximum of all subArrays of size k
        //arr={1, 2, 3, 4, 5, 6, 7, 8, 9, 10}  for k = 3
        //ans=3, 4, 5, 6, 7, 8, 9, 10
        int array[] = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;   //window size

        int res[] = new int[array.length - k + 1];  //n-k+1

        PriorityQueue<Pair>pq5 = new PriorityQueue<>();
        for(int i=0; i<k; i++) {             //first window
            pq5.add(new Pair(array[i], i));
        }

        res[0]= pq5.peek().val;

        for(int i=k; i<array.length; i++) {
            while(pq5.size() > 0 && pq5.peek().idx <= (i-k)) {
                pq5.remove();
            }
            pq5.add(new Pair(array[i], i));
            res[i-k+1] = pq5.peek().val;
        }

        for(int i=0; i<res.length; i++) {
            System.out.print(res[i] + " ");
        }
        System.out.println();









    }
}