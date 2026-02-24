import java.util.*;

public class Arrays {

    public static void update(int numbers[]) {
        for(int i=0; i<numbers.length; i++) {
            numbers[i] = numbers[i] + 1;       //changes will also reflect in main function because array call by reference
        }
    }

    public static int LinearSearch(int num[], int key) {    //we use the concept of function overloading in below function
        for(int i=0; i<num.length; i++) {
            if(num[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int LinearSearch(String name[], String keys) {    // return type here is int because it is returning index which is int not string
        for(int i=0; i<name.length; i++) {
            if (name[i] == (keys)) {             //or you can use [ .equals() ] to check string equality
                return i;
            }
        }
        return -1;
    }

    public static int get_largest(int numbers[]) {            //to find the largest and smallest element in array
        int largest = Integer.MIN_VALUE;     //minus infinity
        int smallest = Integer.MAX_VALUE;    //plus infinity
        for(int i=0; i<numbers.length; i++) {
            if(largest < numbers[i]) {
                largest = numbers[i];
            }
            if(smallest > numbers[i]) {
                smallest = numbers[i];
            }
        }
        System.out.println("the smallest value is : " + smallest);
        return largest;
    }

    public static int BinarySearch(int numbers[], int key) {
        int start = 0, end = numbers.length-1;         //end is arraylength - 1  (due to 0 based indexing)
        while(start <= end) {
            int mid = (start + end) / 2;
            if(numbers[mid] == key) {
                return mid;
            }
            if(numbers[mid] < key) {
                start = mid + 1;
            } else {
                end = mid-1;
            }
        }
        return -1;
    }

    public static void ReverseArray(int numbers[]) {        //to reverse an array
        int first = 0, last = numbers.length-1;
        while(first < last) {
            int temp = numbers[last];
            numbers[last] = numbers[first];
            numbers[first] = temp;
            first++;
            last--;
        }
    }

    public static void PrintPairs(int numbers[]) {      //print the pairs of an array and total no of pairs
        int totalpairs = 0;
        for(int i=0; i<numbers.length; i++) {
            int curr = numbers[i];
            for(int j=i+1; j<numbers.length; j++) {
                System.out.print("(" + curr + "," + numbers[j] + ")");
                totalpairs++;
            }
            System.out.println();
        }
        System.out.println("total number of pairs : " + totalpairs);
    }

    public static void PrintSubArray(int numbers[]) {    //print total subarrays and total no of subarrays
        int totalsubarray = 0;
        for(int i=0; i<numbers.length; i++) {
            int start = i;
            for(int j=i; j<numbers.length; j++) {
                int end = j;
                for(int k=start; k<=end; k++) {
                    System.out.print(numbers[k] + " ");
                }
                totalsubarray++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("total numbers of subarray is : " + totalsubarray);
    }

    public static void MaxSubArraySum(int numbers[]) {        //brute force or least optimized solution | time complexity is  O(n cube)
        int CurrSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0; i<numbers.length; i++) {
            for(int j=i; j<numbers.length; j++) {
                CurrSum = 0;
                for(int k=i; k<=j; k++) {
                    CurrSum += numbers[k];
                }
                System.out.println(CurrSum);
                if(maxSum < CurrSum) {
                    maxSum = CurrSum;
                }
            }
        }
        System.out.println("max sum = " + maxSum);

    }

    public static void maxsubarraysum(int numbers[]) {    // solve using prefix sum array and has better time complexity that is O(n square)
        int n = numbers.length;
        int maxsum = Integer.MIN_VALUE;

        int prefixarray[] = new int[n];
        prefixarray[0] = numbers[0];
        for(int i=1; i<n; i++) {
            prefixarray[i] = prefixarray[i-1] + numbers[i];
        }

        for(int i=0; i<n; i++) {
            int start = i;
            for(int j=i; j<n; j++) {
                int end = j;
                int currsum = (start == 0) ? prefixarray[end] : prefixarray[end] - prefixarray[start-1];
                maxsum = Math.max(maxsum, currsum);
            }
        }
        System.out.println("maxsum is : " + maxsum);
    }

    public static void kadanes(int numbers[]) {   //kadanes algorithm is the  most efficient way ( time complexity is O (n) )to find maxsubarraysum(only one edge case is if all the elements is negative then this algo do not valid then you have to print the smallest negative number)
        int maxsum = Integer.MIN_VALUE;   
        int currsum = 0;

        for(int i=0; i<numbers.length; i++) {
            currsum = currsum + numbers[i];
            if(currsum < 0) {
                currsum = 0;
            }
            maxsum = Math.max(maxsum, currsum);
        }
        System.out.println("the maximum sum of subarray is : " + maxsum);
    }

    public static void trappedrainwater(int[] height) {
        int n = height.length;

        int leftmax[] = new int[n];  //auxiliary array
        leftmax[0] = height[0];
        for(int i=1; i<n; i++) {
            leftmax[i] = Math.max(height[i], leftmax[i-1]);
        }

        int rightmax[] = new int[n];  //auxiliary array
        rightmax[n-1] = height[n-1];
        for(int i=n-2; i>=0; i--) {
            rightmax[i] = Math.max(height[i], rightmax[i+1]);
        }
        int trappedwater = 0;

        for(int i=0; i<n; i++) {
            int waterlevel = Math.min(leftmax[i], rightmax[i]);
            trappedwater +=  waterlevel - height[i];
        }
        System.out.println("the value of trapped rain water is : " + trappedwater);
        
    }

    public static void buyandsellstocks(int[] prices) {
        int buyprice = prices[0];
        //int profit = 0;
        int maxprofit = 0;

        for(int i=1; i<prices.length; i++) {  //i=1 because we cannot buy and sell on same day
            if( buyprice < prices[i] ) {
                int profit = prices[i] - buyprice;
                maxprofit = Math.max(profit, maxprofit);
            } else {
                buyprice = prices[i];
            }
        }
        System.out.println("the maximum profit is : " + maxprofit);
        
    }




    public static void main(String args[]) {
        //System.out.println("hello world");
        Scanner sc = new Scanner(System.in);

        // int marks[] = new int[10];                       //declared an array of size 10 named marks
            
        // marks[0] = sc.nextInt();  //hindi
        // marks[1] = sc.nextInt();  //english                  //input in array
        // marks[2] = sc.nextInt();  //math

        // System.out.println("hindi marks is : " + marks[0]);
        // System.out.println("english marks is : " + marks[1]);      //output in array
        // System.out.println("math marks is : " + marks[2]);

        // marks[2] = 99;
        // marks[0] = marks[0] + 1;
        // System.out.println("the updated marks of math is : " + marks[2]);           //array update
        // System.out.println("the updated marks of hindi is : " + marks[0]);

        //System.out.println("the length of array marks is : " + marks.length);       //length of array


            
        // int numbers[] = {5, 7, 15, 20};             //proved that array call by reference

        // for(int i=0; i<numbers.length; i++) {
        //     System.out.print(numbers[i] + " ");     //output is 5 7 15 20
        // }
        // System.out.println();

        // update(numbers);                       //after function call(changes in array in helper function also reflect in main function)

        // for(int i=0; i<numbers.length; i++) {
        //     System.out.print(numbers[i] + " ");   //output is 6 8 16 21(because array call by reference)
        // }
        // System.out.println();



           
        // int num[] = {5, 7, 8, 12, 10, 17, 1};       //linear search in array of int datatype
        // int key = 11;

        // int index = LinearSearch(num, key);       
        // if(index == -1) {
        //     System.out.println("key not found");
        // } else {
        //     System.out.println("key is at index : " + index);
        // }


           
        // String name[] = {"monu", "pari", "hello"};           //linear search in array of string datatype
        // String keys = "hello";

        // int indexx = LinearSearch(name, keys);           //used concept function overloading 
        // if(indexx == -1) {
        //     System.out.println("key not found");
        // } else {
        //     System.out.println("key is at index : " + indexx);
        // }



        // int numbers[] = {2, 5 ,1, 7, 15, 10};
        // System.out.println("the largest value is : " + get_largest(numbers)); //it also print smallest value



        // int numbers[] =  {2, 4, 6, 8 ,10, 12, 14};    //binary search concept
        // int key = 10;
        // System.out.println("the index for the key is : " + BinarySearch(numbers, key));



        // int numbers[] = {2, 4, 6, 8, 10};
        // ReverseArray(numbers);
        // for(int i=0; i<numbers.length; i++) {         //to reverse an array
        //     System.out.print(numbers[i] + " ");
        // }
        // System.out.println();



        // int numbers[] = {2, 4, 6, 8, 10};  
        // PrintPairs(numbers);    //print the pairs of an array and also the total no of pairs



        // int numbers[] = {2, 4, 6, 8, 10};
        // PrintSubArray(numbers);     //print total subarrays and total no of subarrays



        // int numbers[] = {1, -1, 6, -1, 3};
        // MaxSubArraySum(numbers);      //print the maximum sum of subarray  (brute force method) || time complexity is O(n cube)
        // maxsubarraysum(numbers);     // solve using prefix sum array || time complexity is O(n square)
        // kadanes(numbers);              //solve using kadanes algorithm || time complexity is O(n)



        //System.out.println("key is at index : " + index);




        /*Q1- trapping rainwater problem (learn about auxiliary array)
            given n non negative integers representing an elevation map where the width of each bar is 1, compute how much 
            water it can trap after raining.   height = [4, 2, 0, 6, 3, 2, 5]  */
        // int height[] = {4, 2, 0, 6, 3, 2, 5};
        // trappedrainwater(height); 




        /*Q2- best time to buy and sell stocks ( time complexity is O(n) )
            You are given an array prices where prices[i] is the price of a given stock on the ith day.
            You want to maximize your profit by choosing a single day to buy one stock and choosing a 
            different day in the future to sell that stock.
           Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
            prices = [7, 1, 5, 3, 6, 4]             */

        int prices[] = {7, 1, 5, 3, 6, 4};
        buyandsellstocks(prices);   


    

    }
}