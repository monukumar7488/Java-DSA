//This file contains questions about Loops.

import java.util.*;

public class assign4 {
    public static void main(String args[]) {
        System.out.println("hello world");
        Scanner sc = new Scanner(System.in);
        
        //  //Q1- how many times "hello" printed?
        // for(int i=0; i<=5; i++) {
        //     System.out.println("hello");    //solution is 2 times only
        //     i+=2;
        // }


        
         

         //Q2- write a program that reads a set of integers and then print the sum of the even and odd numbers.
        System.out.print("Enter the number of integers: ");
        int n = sc.nextInt();

        int sumEven = 0;
        int sumOdd = 0;

        
 





        //  //Q3- write a program to find the factorial of any number entered by the user.
        // System.out.println("Enter the number :");
        // int n = sc.nextInt();
        // int factorial = 1;
        // for(int i=1; i<=n ;i++) {
        //     factorial = (factorial * i);   //or factorial *= i;
        // }
        // System.out.println(factorial);


        




        //  //Q4- write a program to printthe multiplication table of a number N, entered by the user.
        // System.out.println("Enter the number :");
        // int N = sc.nextInt();
        // for(int i=1 ; i<=10; i++) {
        //     System.out.println(N + " * " + i + " = " + i*N);
        // }




        //  //Q5- what is wrong in the following program?
        // for(int i=0; i<=5; i++) {
        //     System.out.println("i = " + i);
        // }
        // System.out.println("i after the loop " + i); 
         /*solution of Q5-in this program variable i is declared in the FOR loop. So scope of a variable i is limited 
           to the FOR loop only that is between { and } of the FOR loop.There is a display statement after the FOR loop
           where variable i is used which means i is used out of scope.This leads to compilation errors.
            
           t
           The program given will not run and give an error instead.To correct the program, the variable i needs to be 
           declared outside the FOR loop.

           scope of variable is referred to the part of the program where the variable can be used.*/  




    }
}