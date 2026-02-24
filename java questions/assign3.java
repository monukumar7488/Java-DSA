//This file contains questions about conditional statements.

import java.util.*;

public class assign3 {
    public static void main(String args[]) {
        System.out.println("hello");

        //  //Q1- write a java program to get a number from the user and print whether it is positive or negative.
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number :");
        // int number = sc.nextInt();
        // if(number<0) {
        //     System.out.println("number is negative");
        // } else {
        //     System.out.println("number is positive");
        // }


        //  //Q2- write a program that prints you have a fever if your temp is above 100 and otherwise prints healthy.
        // double temp = 103.5;
        // if(temp>100) {
        //     System.out.println("you have a fever");
        // } else {
        //     System.out.println("you don't have a fever");
        // }


        //  //Q3- write a program to input a week number(1-7) and print day of week name using switch case.
        // Scanner sc = new Scanner(System.in); 
        // System.out.println("Enter week number :");
        // int number = sc.nextInt();
        // switch(number) {
        //     case 1 : System.out.println("sunday");
        //      break;
        //     case 2 : System.out.println("monday");
        //      break;
        //     case 3 : System.out.println("tuesday");
        //      break;
        //     case 4 : System.out.println("wednesday");
        //      break;
        //     case 5 : System.out.println("thrusday");
        //      break;
        //     case 6 : System.out.println("friday");
        //      break;
        //     case 7 : System.out.println("saturday");
        //      break;
        //      default : System.out.println("you have given the wrong input");      
        // }


        //  //Q4- what will be the value of x and y in the program?
        // int a = 63;
        // int b = 36;
        // boolean x = (a < b) ? true : false;
        // int y = (a > b) ? a : b;              //solution is that the value of x = false and y = 63
        // System.out.println(x);
        // System.out.println(y);


         //Q5- write a java program that takes a year from the user and print whether that year is a leap year or not.
        // Scanner sc = new Scanner(System.in); 
        // System.out.println("Enter the year :");
        // int year = sc.nextInt();
        // if(year%4 != 0) {
        //     System.out.println("not a leap year");
        // }
        // else if(year%100 !=0 ) {
        //     System.out.println("leap year");          //correct but less efficient and less readability
        // }
        // else if(year%400 !=0) {
        //     System.out.println("not a leap year");
        // } else {
        //      System.out.println("leap year");
        // }
     

        // Scanner sc = new Scanner(System.in); 
        // System.out.println("Enter the year :");
        // int year = sc.nextInt();
        // if(year%4 != 0) {
        //     System.out.println("not a leap year");      //correct and efficient but bess readability only
        // }
        // else if(year%100 !=0 || year%400 ==0) {
        //     System.out.println("leap year");
        // } else {
        //     System.out.println("not a leap year");
        // }



        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the year :");         //correct and efficient and also more readability
        // int year = sc.nextInt();
        // if((year%4 == 0) && ((year%100 != 0) || (year%400 == 0))) {             
        //     System.out.println("leap year");                  
        // } else {
        //     System.out.println("not a leap year");
        // }

        
        // Scanner sc = new Scanner(System.in);             // another approach by solving using ternary operator
        // System.out.println("Enter the year:");
        // int year = sc.nextInt();

        // String leapYear = (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) ? "leap year" : "not a leap year";
        // System.out.println(leapYear);
       








    }
}