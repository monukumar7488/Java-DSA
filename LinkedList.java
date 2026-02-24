import java.util.*;
//import java.util.LinkedList;


public class LinkedList {
    public class Node {
        int data;
        Node next;
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = tail = newNode;
            size = 1;
            return;
        }
        size++;
        newNode.next = head;
        head =  newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = tail = newNode;
            size = 1;
            return;
        }
        size++;
        tail.next = newNode;
        tail = newNode;
    }

    public void print() {
        if(head == null) {
            System.out.println("LL is empty ");
            return;
        }
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null\n");
    }

    public void add(int idx, int data) {   //add in the middle
        if(idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;
        int i =0;
        while(i < idx-1) {
            temp = temp.next;
            i++;
        }
        size++;
        newNode.next = temp.next;   //temp = previous
        temp.next = newNode;
    }

    public int removeFirst() {
        if(size == 0) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if(size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;

    }

    public int removeLast() {
        if(size == 0) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if(size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        Node prev = head;   // prev = i = size-2
        for(int i=0; i<size-2; i++) {
            prev = prev.next;
        }
        int val = prev.next.data;   //tail.data
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    public int itrSearch(int key) {  //search an element in a LL (iterative approach)
        Node temp = head;
        int i = 0;
        while(temp != null) {
            if(temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    public int recSearch(int key) {   //Search (Recursive approach)
        return helper(head, key);
    }
    public int helper(Node head, int key) {
        if(head == null) {
            return -1;
        }
        if(head.data == key) {
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1) {
            return -1;
        }
        return idx+1;
    }

    public void reverse() {
        Node prev = null;
        Node curr = tail = head;
        Node next;
        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public void deleteNthFromEnd(int n) {   //delete nth node from the end of the LL
        int size = 0;     //calculate size
        Node temp = head;
        while(temp != null) {
            temp =temp.next;
            size++;
        }

        if(n == size) {    //remove first case
            head = head.next;
            return;   
        }
        int i = 1;
        int iToFind = size - n;   //previous index
        Node prev = head;
        while(i < iToFind) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;
    }

    public boolean checkPalindrome() {
        if(head == null || head.next ==  null) {
            return true;
        }
        Node midNode = findMid(head);   //find mid

        Node prev = null;          //reverse 2nd half
        Node curr = midNode;
        Node next;
        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node right = prev;   //right half head
        Node left = head;
        while(right != null) {      //checking left and right half
            if(left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }
    public Node findMid(Node head) {    //slow-fast approach
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public boolean isCycle() {     //Detect a cycle in a LL
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) {
                return true;
            }
        }
        return false;
    }

    public static void removeCycle() {   //remove a cycle in a LL
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(fast == slow) {
                cycle = true;
                break;
            }
        }
        if(cycle == false) {
            return;
        }
        slow = head;
        Node prev = null;
        while(slow != fast) {   //finding meeting point
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }
        prev.next = null;     //removing cycle
    }

    public Node mergeSort(Node head) {    //MergeSort on a LinkedList
        if(head == null || head.next == null) {
            return head;
        }
        Node mid = getMid(head);   //finding mid(prefer 1st half end as mid)
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);         //function call
        Node newRight = mergeSort(rightHead);
        return merge(newLeft, newRight);    //merge
    }
    private Node getMid(Node head) {   //helper function of mergeSort
        Node slow = head;
        Node fast = head.next;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    private Node merge(Node head1, Node head2) {   //helper function of mergeSort 
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;
        while(head1 != null && head2 != null) {
            if(head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }
        while(head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }
        while(head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        return mergedLL.next;
    }

    public void zigZag() {
        Node slow = head;    //finding mid
        Node fast = head.next;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow;

        Node curr = mid.next;    //reverse 2nd half
        mid.next = null;
        Node prev = null;
        Node next;
        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Node left = head;
        Node right = prev;
        Node nextL, nextR;      //alternate merging (zig zag)
        while(left != null && right != null) {
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            left = nextL;
            right = nextR;
        }
    }


\]

    public static void main(String args[]) {
        System.out.println("Hello LinkedList");


        LinkedList ll = new LinkedList();
        // ll.addFirst(3);
        // ll.addFirst(2);
        // ll.addFirst(1);
        // System.out.println(ll.size);
        // ll.print();
        // ll.addLast(4);
        // ll.addLast(5);
        // ll.addLast(6);
        // ll.print();
        // ll.add(2, 7);
        // ll.print();
        // System.out.println(ll.size);
        // ll.removeFirst();
        // ll.print();
        // ll.removeLast();
        // ll.print();


        
        //Search (iterative approach)
        //System.out.println(ll.itrSearch(7));

        //Search (Recursive approach)
        //System.out.println(ll.recSearch(7));


        //reverse a LL
        //ll.reverse();
        //ll.print();

        //Find and remove Nth node from end
        //ll.deleteNthFromEnd(2);
        //ll.print();

        //Check if a LL is palindrome
        LinkedList ll2 = new LinkedList();
        // ll4.addLast(5);
        // ll4.addLast(6);
        // ll4.addLast(7);
        // ll4.addLast(8);
        // ll4.addLast(9);
        // ll4.addLast(10);
        // ll4.print();
        // System.out.println();
        //ll2.tail.next = ll2.head.next.next;   //for implementing loop/cycle
        //ll2.print();
        //System.out.println(ll2.checkPalindrome());



        //Detect a loop/cycle in a LL
        //System.out.println(ll2.isCycle());


        //Remove a loop/cycle in a LL
        //ll2.removeCycle();
        //System.out.println(ll2.isCycle());
        //ll2.print();







        //LinkedList in Java Collections Framework
        // LinkedList <Integer> ll3 = new LinkedList <>();
        // ll3.addLast(1);
        // ll3.addLast(2);
        // ll3.addLast(3);
        // System.out.println(ll3);
        // ll3.removeLast();
        // ll3.removeFirst();
        // System.out.println(ll3);
        // System.out.println(ll3.size());






        //MergeSort on a LinkedList
        // ll2.print();
        // ll2.head = ll2.mergeSort(ll2.head);
        // ll2.print();



        //Zig-Zag LinkedList problem
        LinkedList ll4 = new LinkedList();
        ll4.addLast(5);
        ll4.addLast(6);
        ll4.addLast(7);
        ll4.addLast(8);
        ll4.addLast(9);
        ll4.addLast(10);
        ll4.print();

        ll4.zigZag();
        ll4.print();

        



    }
}