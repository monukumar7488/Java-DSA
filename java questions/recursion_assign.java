public class recursion_assign {

    public static void printOcc(int arr[], int key, int i) {
        if(i == arr.length) {
            return;
        }
        if(arr[i] == key) {
            System.out.print(i + " ");
        }
        printOcc(arr, key, i+1);
    }

    public static String words[] = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
    public static void numTowords(int num) {
        if( num == 0) {
            return;
        }
        numTowords(num/10);
        int n = num%10;
        System.out.print(words[n] + " ");
    }

    public static int lengthOfStr1(String str, int i) {   // need to understand the logic
        if(str.length() == i) {
            return 0;
        }
        return 1 + lengthOfStr1(str, i+1);
    }

    public static int lengthOfStr2(String str) {         //need to understand the logic
        if(str.length() == 0) {
            return 0;
        }
        return lengthOfStr2(str.substring(1)) + 1;
    }

    public static int countSubStr(String str, int i, int j, int n) {     //need to understand the logic 
        if(n == 1) {
            return 1;
        }
        if(n <= 0) {
            return 0;
        }
        int res = countSubStr(str, i+1, j, n-1) + countSubStr(str, i, j-1, n-1) - countSubStr(str, i+1, j-1, n-2);
        if(str.charAt(i) == str.charAt(j)) {
            res++;
        }
        return res;
    }

    public static void towerOfHanoi(int n, String src, String helper, String dest) {  // (Check the code )   need to understand the logic
        if(n == 1) {
            System.out.println("Transfer disk " + n + " from " + src + " to " + dest);
            return;
        }
        //transfer top(n-1) from src to helper using dest as 'helper'
        towerOfHanoi(n-1, src, dest, helper);

        //transfer nth from src to dest
        System.out.println("Transfer disk " + n + " from " + src + " to " + helper);

        //transfer (n-1) from helper to dest using src as 'helper'
        towerOfHanoi(n-1, helper, src, dest);
    }

    public static void main(String args[]) {
        System.out.println("hello recursion");

        //Q1- for a given integer array of size N. you have to find all the occurrence (indices) of a given elements (key) 
        //    and print them. Use a recursive function to solve this problem.
        // int arr[] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
        // int key = 2;
        // printOcc(arr, key, 0); 
        // System.out.println();



        //Q2- you are given a number(eg-2019), convert it into a String of english like "two zero one nine". use a
        //    recursive function to solve this problem.
        //  NOTE- last digit can't be zero
        // int number = 2019;
        // numTowords(number);
        // System.out.println();



        //Q3- Write a program to find length of a string using recursion.
        // String str = "monu";
        // System.out.println(lengthOfStr1(str, 0));
        // System.out.println(lengthOfStr2(str));
        // System.out.println();



        //Q4- you are given a String S, you need to find the count of all contiguous substrings starting and ending
        //    with the same characters. 

        // String str = "abcab";
        // int n = str.length();
        // System.out.println(countSubStr(str, 0, n-1, n));



        //Q5- Tower of Hanoi Problem
        int n =2;
        towerOfHanoi(n, "A", "B", "C");
        






    }
}