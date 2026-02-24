import java.util.*;

public class bitmanipulation_assign {

    public static void main(String args[]) {
        System.out.println("hello world");

        /*Q1- what is the value of (x^x) for any value of x ? */
        /*soluiotn - zero */



        /*Q2- Swap two numbers without using third variable. */
        int a = 5, b = 3;
        a = a ^ b;          //or a = a + b;
        b = a ^ b;          //   b = a - b;
        a = a ^ b;          //   a = a - b; 
        System.out.println(a);
        System.out.println(b);



        /*Q3- Add 1 to an integer using bit manipulation. (Hint : try using bitwise NOT operator) */
        int x = 6;
        System.out.println(x + " + " + 1 + " is " + -~x);  //output = 7
        x = -4;
        System.out.println(x + " + " + 1 + " is " + -~x);  //output = -3
        x = 0;
        System.out.println(x + " + " + 1 + " is " + -~x);  //output = 1





        /*Q4- Convert uppercase characters to lowercase using bits. */
        //There is a trick to solve this question
        for(char ch='A'; ch<='Z'; ch++) {
            System.out.print((char) (ch | ' ') + " ");
        }




        /*Q5- A good read of hacks using bits(you can check this out in your free time) */


    }
}