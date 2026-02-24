import java.util.*;
public class Stacks {

    /*static class Stack {                              //Stack Using ArrayList
        static ArrayList<Integer> list = new ArrayList<>();
        public static boolean isEmpty() {
            return list.size() == 0;
        }
        public static void push(int data) {
            list.add(data);
        }
        public static int pop() {
            if(isEmpty()) {
                return -1;
            }
            int top = list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        } 
        public static int peek() {
            if(isEmpty()) {
                return -1;
            }
            return list.get(list.size()-1);
        }
    }*/
    
    /*static class Node {                           //stack Using LinkedList
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    static class stack {
        static Node head = null;
        public static boolean isEmpty() {
            return head == null;
        }
        public static void push(int data) {
            Node newNode = new Node(data);
            if(isEmpty()) {
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }
        public static int pop() {
            if(isEmpty()) {
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }
        public static int peek() {
            if(isEmpty()) {
                return -1;
            }
            return head.data;
        }
    }*/

    public static void pushAtBottom(Stack<Integer>s, int data) {
        if(s.isEmpty()) {
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    public static String reverseString(String str) {
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while(idx < str.length()) {
            s.push(str.charAt(idx));
            idx++;
        }
        StringBuilder result = new StringBuilder("");
        while(!s.isEmpty()) {
            char curr = s.pop();
            result.append(curr);
        }
        return result.toString();
    }

    public static void reverseStack(Stack<Integer> s) {
        if(s.isEmpty()) {
            return;
        }
        int top = s.pop();
        reverseStack(s);
        pushAtBottom(s, top);   //using helper function
    }

    public static void stockSpan(int stocks[], int span[]) {
        Stack <Integer> s = new Stack<>();
        span[0] = 1;
        s.push(0);
        for(int i=1; i<stocks.length; i++) {
            int currPrice = stocks[i];
            while( !s.isEmpty() && currPrice >= stocks[s.peek()]) {
                s.pop();
            }
            if(s.isEmpty()) {
                span[i] = i+1;
            } else {
                int prevHigh = s.peek();
                span[i] = i - prevHigh;
            }
            s.push(i);
        }
    }

    public static void nextGreaterElement(int arr[], int nxtGreater[]) {
        Stack<Integer> s = new Stack<>();
        for(int i=arr.length-1; i>=0; i--) {
            while( !s.isEmpty() && arr[s.peek()] <= arr[i]) {
                s.pop();
            }
            if(s.isEmpty()) {
                nxtGreater[i] = -1;
            } else {
                nxtGreater[i] = arr[s.peek()];
            }
            s.push(i);
        }
    }

    public static boolean isValid(String str) {
        Stack<Character>s = new Stack<>();
        for(int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if(ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
            } else {
                if(s.isEmpty()) {
                    return false;
                }
                if( (s.peek()=='(' && ch ==')') || (s.peek()=='{' && ch =='}') || (s.peek()=='[' && ch ==']') ) {
                    s.pop();
                } else {
                    return false;
                }
            }
        }
        if(s.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean isDuplicate(String str) {
        Stack<Character> s = new Stack<>();
        for(int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if(ch == ')') {
                int count = 0;

                while(s.pop() != '(') {
                    count++;
                }
                if(count < 1) {
                    return true;
                }

                        //use anyone while loop

                /*while(s.peek() != '(') {
                    s.pop();
                    count++;
                }
                if(count < 1) {
                    return true;   //duplicate exist
                } else {
                    s.pop();  //opening pair
                }*/
            } else {
                s.push(ch);
            }
        }
        return false;   //duplicate doesn't exist
    }

    public static void maxArea(int arr[]) {
        int maxArea = 0;
        int nsr[] = new int[arr.length];  //next smaller right element
        int nsl[] = new int[arr.length];  //next smaller left element
        Stack<Integer> s = new Stack<>();
        for(int i=arr.length-1; i>=0; i--) {                    //nsr
            while( !s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }
            if(s.isEmpty()) {
                nsr[i] = arr.length;
            } else {
                nsr[i] = s.peek();
            }
            s.push(i);
        }

        s = new Stack<>();
        for(int i=0; i<arr.length; i++) {                    //nsl
            while( !s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }
            if(s.isEmpty()) {
                nsl[i] = -1;
            } else {
                nsl[i] = s.peek();
            }
            s.push(i);
        }

        for(int i=0; i<arr.length; i++) {
            int height = arr[i];
            int width = nsr[i] - nsl[i] - 1;    //width =  nsr[i]-nsl[i]-1   =   j-i-1
            int currArea = height * width;
            maxArea = Math.max(currArea, maxArea);
        }
        System.out.println("The Maximum Area in Histogram = " + maxArea);
    }

    

    public static void main(String args[]) {
        System.out.println("Hello Stack ");
        // Stack s = new Stack();      //Stack using ArrayList and LinkedList
        // s.push(1);
        // s.push(2);
        // s.push(3);
        // s.push(4);
        // while(!s.isEmpty()) {
        //     System.out.println(s.peek());
        //     s.pop();
        // }



        //Inbuilt Stack  (Using java collections framework)
        Stack<Integer> s = new Stack<>();    //(LIFO- Last In First Out)
        // s.push(1);
        // s.push(2);
        // s.push(3);
        // while(!s.isEmpty()) {
        //     System.out.println(s.peek());
        //     s.pop();
        // }



        //Q- Push at the bottom of the stack
        Stack<Integer>s2 = new Stack<>();
        // s2.push(1);
        // s2.push(2);
        // s2.push(3);
        // pushAtBottom(s2, 4);
        // while(!s2.isEmpty()) {
        //     System.out.println(s2.peek());
        //     s2.pop();
        // }



        //Q- Reverse a String using Stack
        // String str = "abcd";
        // String result = reverseString(str);
        // System.out.println(result);




        //Q- Reverse a Stack
        Stack<Integer> num = new Stack<>();
        // num.push(1);
        // num.push(2);
        // num.push(3);
        // reverseStack(num);
        // while(!num.isEmpty()) {
        //     System.out.println(num.peek());
        //     num.pop();
        // }




        //Q- Stock Span Problem  (Find maximum number of consecutive days for which  price <= today's price)
        int stocks[] = {100, 80, 60, 70, 60, 85, 100};
        int span[] = new int[stocks.length];
        // stockSpan(stocks, span);
        // System.out.println(java.util.Arrays.toString(span));




        /*Q- Next Greater Element  (The next greater element of some element x in an array is the first greater element
         that is to the right of x in the same array)   arr[]={6, 8, 0, 1, 3}*/
        int arr[] = {6, 8, 0, 1, 3};
        int nxtGreater[] = new int[arr.length];
        // nextGreaterElement(arr, nxtGreater);
        // System.out.println(java.util.Arrays.toString(nxtGreater));




        /*Q- Valid Parentheses  (Given a String s containing just the characters '(', ')', '{', '}', '[', ']',
            determine if the input String is valid.
        An input is valid if :-
        1-open brackets must be closed by the same type of closing brackets.
        2-open brackets must be closed in the correct order.
        3-every close bracket has a corresponding open bracket of the same type ) */  
        String str = "({[]}())";
        //System.out.println(isValid(str));




        /*Q- Duplicate Parentheses  (Given a balanced expression, find if it contains duplicate parentheses or not.
            A set of parentheses are duplicate if the same subExpression is surrounded by multiple parentheses).
            Return true if it contains duplicates else return false */
        String a = "(((a+(b)))+(c+d))";  //true
        String b = "((((a)+(b))c+d))"; //true
        String c = "((a+b)+(c+d))";   //false
        String d = "(((a+b))+c)";    //true
        //System.out.println(isDuplicate(a));




        /*Q- Maximum Area In Histogram   (Given an array of integers heights representing the histogram's bar height where
            the  width of each bar is 1. Return the area of the largest rectangle in the histogram)
        height[] = {2, 1, 5, 6, 2, 3} */
        int height[] = {2, 1, 5, 6, 2, 3};
        maxArea(height);    //Answer = 10


    }
}