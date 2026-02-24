//import java.util.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Deque;

public class Queues {
    /*public static class Queue {     //Implementing Queue Using Array (fixed size)
        static int arr[];
        static int size;
        static int rear;
        Queue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
        }
        public static boolean isEmpty() {
            return rear == -1;
        }
        public static void add(int data) {
            if(rear == size - 1) {
                System.out.println("Queue is full");
                return;
            }
            rear = rear + 1;
            arr[rear] = data;
        }
        public static int remove() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            int front = arr[0];
            for(int i=0; i<rear; i++) {
                arr[i] = arr[i+1];
            }
            rear = rear - 1;
            return front;
        }
        public static int peek() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[0];
        }
    }*/

    /*static class Queue {           //Implementing Circular Queue Using Array
        static int arr[];
        static int size;
        static int rear;
        static int front;
        Queue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }
        public static boolean isEmpty() {
            return rear == -1 && front == -1;
        }
        public static boolean isFull() {
            return (rear+1) % size == front;
        }
        public static void add(int data) {
            if(isFull()) {
                System.out.println("Queue is full");
                return;
            }
            if(front == -1) {
                front = 0;
            }
            rear = (rear+1) % size;
            arr[rear] = data;
        }
        public static int remove() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            int result = arr[front];
            if(rear == front) {
                rear = front = -1;
            } else {
                front = (front+1) % size;
            }
            return result;
        }
        public static int peek() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[front];
        }
    }*/

    /*static class Node {          //Implementing Queue Using LinkedList
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    static class Queue {
        static Node head = null;
        static Node tail = null;
        public static boolean isEmpty() {
            return head == null && tail == null;
        }
        public static void add(int data) {
            Node newNode = new Node(data);
            if(head == null) {
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            tail = newNode;
        }
        public static int remove() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            int front = head.data;
            if(tail == head) {
                tail = head = null;
            } else {
                head = head.next;
            }
            return front;
        }
        public static int peek() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return head.data;
        }
    }*/

    /*static class Queue {     //Implementing queue Using 2 Stacks
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();
        public static boolean isEmpty() {
            return s1.isEmpty();
        }
        public static void add(int data) {    //t.c = O(n)
            while(!s1.isEmpty()) {
                s2.push(s1.pop());
            }
            s1.push(data);
            while(!s2.isEmpty()) {
                s1.push(s2.pop());
            }
        }
        public static int remove() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return s1.pop();
        }
        public static int peek() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return s1.peek();
        }
    }*/

    /*static class Stack {    //Implementing Stack using 2 Queues
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();
        public static boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();
        }
        public static void push(int data) {
            if(!q1.isEmpty()) {
                q1.add(data);
            } else {
                q2.add(data);
            }
        }
        public static int pop() {     //t.c = O(n)
            if(isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            int top = -1;
            if(!q1.isEmpty()) {
                while(!q1.isEmpty()) {
                    top = q1.remove();
                    if(q1.isEmpty()) {
                        break;
                    }
                    q2.add(top);
                }
            } else {
                while(!q2.isEmpty()) {
                    top = q2.remove();
                    if(q2.isEmpty()) {
                        break;
                    }
                    q1.add(top);
                }
            }
            return top;
        }
        public static int peek() {   //t.c = O(n)
            if(isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            int top = -1;
            if(!q1.isEmpty()) {
                while(!q1.isEmpty()) {
                    top = q1.remove();
                    q2.add(top);
                }
            } else {
                while(!q2.isEmpty()) {
                    top = q2.remove();
                    q1.add(top);
                }
            }
            return top;
        }
    }*/

    /*public static void printNonRepeating(String str) {
        int freq[] = new int[26];
        Queue<Character> q = new LinkedList<>();
        for(int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);
            q.add(ch);
            freq[ch-'a']++;

            while(!q.isEmpty() && freq[q.peek()-'a'] > 1) {
                q.remove();
            }
            if(q.isEmpty()) {
                System.out.print(-1 + " ");
            } else {
                System.out.print(q.peek() + " ");
            }
        }
        System.out.println();
    }*/

    /*public static void InterLeave(Queue<Integer> q) {
        Queue<Integer> firstHalf = new LinkedList<>();
        int size = q.size();
        for(int i=0; i<size/2; i++) {
            firstHalf.add(q.remove());
        }
        while(!firstHalf.isEmpty()) {
            q.add(firstHalf.remove());
            q.add(q.remove());
        }
    }*/

    /*public static void reverse(Queue<Integer> q) {
        Stack<Integer>s = new Stack<>();
        while(!q.isEmpty()) {
            s.push(q.remove());
        }
        while(!s.isEmpty()) {
            q.add(s.pop());
        }
    }*/

    /*static class Stack {   //implementing Stack using Deque
        Deque<Integer> deque = new LinkedList<>();
        public boolean isEmpty() {
            return deque.size()==0;
        }
        public void push(int data) {
            deque.addLast(data);
        }
        public int pop() {
            return deque.removeLast();
        }
        public int peek() {
            return deque.getLast();
        }
    }*/

    static class Queue {    //implementing Queue using Deque
        Deque<Integer> deque = new LinkedList<>();
        public boolean isEmpty() {
            return deque.size()==0;
        }
        public void add(int data) {
            deque.addLast(data);
        }
        public int remove() {
            return deque.removeFirst();
        }
        public int peek() {
            return deque.getFirst();
        }
    }

    public static void main(String args[]) {
        System.out.println("Hello Queue");
        // Queue q = new Queue();      //implementing Queue using array, linkedList and also circular queue using array
        // q.add(1);
        // q.add(2);
        // q.add(3);
        //System.out.println(q.remove());
        //q.add(4);
        //System.out.println(q.remove());
        //q.add(5);
        // while(!q.isEmpty()) {
        //     System.out.println(q.peek());
        //     q.remove();
        // }


        //Queue<Integer> q = new LinkedList<>();   //Implementing Queue using JCF(java collections framework)
        //Queue<Integer> q = new ArrayDeque<>();
        // q.add(1);
        // q.add(2);
        // q.add(3);
        // while(!q.isEmpty()) {
        //     System.out.println(q.peek());
        //     q.remove();
        // }



        //Queue Using 2 Stacks
        // Queue q = new Queue();
        // q.add(1);
        // q.add(2);
        // q.add(3);
        // while(!q.isEmpty()) {
        //     System.out.println(q.peek());
        //     q.remove();
        // }


        //Stack Using 2 queues
        // Stack s = new Stack();
        // s.push(1);
        // s.push(2);
        // s.push(3);
        // while(!s.isEmpty()) {
        //     System.out.println(s.peek());
        //     s.pop();
        // }



        //Q1- First non-repeating letter in a stream of characters(lowercase)
        // String name = "aabccxb";
        // printNonRepeating(name);




        //Q2- Interleave 2 halves of a Queue (Even Length)
        //input- 1 2 3 4 5 6 7 8 9 10
        //output-1 6 2 7 3 8 4 9 5 10
        // Queue<Integer> q = new LinkedList<>();
        // q.add(1);
        // q.add(2);
        // q.add(3);
        // q.add(4);
        // q.add(5);
        // q.add(6);
        // q.add(7);
        // q.add(8);
        // q.add(9);
        // q.add(10);
        // InterLeave(q);
        // while(!q.isEmpty()) {
        //     System.out.print(q.peek() + " ");
        //     q.remove();
        // }
        // System.out.println();




        //Q3- Queue Reversal
        // Queue<Integer> q = new LinkedList<>();
        // q.add(1);
        // q.add(2);
        // q.add(3);
        // q.add(4);
        // q.add(5);

        // int size = q.size();    //check this logic (what is wrong here)
        // for(int i=0; i<size; i++) {
        //     int remove = q.remove();
        //     q.add(remove);
        // }
        
        // reverse(q);
        // while(!q.isEmpty()) {
        //     System.out.print(q.peek() + " ");
        //     q.remove();
        // }




        // Deque Concept
        // Deque<Integer> deque = new LinkedList<>();    //using JCF
        // deque.addFirst(1);
        // deque.addFirst(2);
        // deque.addLast(3);
        // deque.addLast(4);
        // System.out.println(deque);
        // deque.removeFirst();
        // System.out.println(deque);



        //Implementing Stack using Deque
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        while(!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }




        //Implementing Queue using Deque
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        while(!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }



        
    }
}