//This file contains questions about functions topic.

import java.util.*;

public class assign5 {

    // public static int average(int a, int b, int c) {
    //     //int average = (a + b + c) / 3;               //function to calculate average of three numbers
    //     return (a + b + c) / 3;
    // }


    // public static boolean iseven(int a) {
    //     if(a % 2 == 0) {
    //         return true;                         //function to check even number
    //     }
    //     return false;
    // }


    public static boolean ispalindrome(int num){     //function to check palindrome number
        int palindrome = num;
        int reverse = 0;
        while(palindrome > 0) {
            int remainder = palindrome % 10;
            reverse = (reverse * 10) + remainder;
            palindrome /= 10; 
        }
        if(num == reverse) {
            return true;
        }
        return false;
    }
    

    // public static int sumofdigits(int num) {        //function to calculate sum of its digits
    //     int sum = 0;
    //     while(num > 0) {
    //         int rem = num % 10;
    //         sum += rem;
    //         num /= 10;
    //     }
    //     return sum;
    // }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("helo guys");
         //Q1- write a java method/function to calculate the average of three numbers.
        
        // System.out.println(average(5, 10, 30));
        // System.out.println(average(350, 250, 300));




         /*Q2- write a method named iseven that accepts an int argument. The method should return true if the argument
               is even,or false otherwise. Also write a program to test your method.*/
        
        // System.out.println(iseven(1014));
        // System.out.println(iseven(111));




         /*Q3- write a java program to check if a number is a palindrome in java?(121 is a palindrome, 321 is not)
               if a number is equal to the reverse of a number then that number is a palindrome number.*/

        System.out.print("Enter the number : ");
        int palindrome = sc.nextInt();
        if(ispalindrome(palindrome)) {
            System.out.println("Number : " + palindrome + " is a palindrome number");
        } else {
             System.out.println("Number : " + palindrome + " is not a palindrome number");
        }




         //Q4- write a java method to compute the sum of the digits in an integer.

        // System.out.print("Enter the number : ");
        // int num = sc.nextInt(); 
        // System.out.println("the sum of digits of " + num +" = " + sumofdigits(num));



         /*Q5- learn and use the following methods of the math class in java and also practice in code.
               (a) : Math.min()
               (b) : Math.max()
               (c) : Math.sqrt()
               (d) : Math.pow()
               (e) : Math.avg()
               (f) : Math.abs()
         */      
        //int n=5;





        
            
         
    }
}