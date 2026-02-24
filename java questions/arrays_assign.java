import java.util.*;

public class arrays_assign {

    public static boolean scan_duplicate(int nums[]) {     //Q1 solution    //leetcode = 217
        for(int i=0; i<nums.length-1; i++) {
            for(int j=i+1; j<nums.length; j++) {
                if(nums[j]==nums[i]) {
                    return true;
                }
            }
        }
        return false;

    }

    public static void search_Element_Index(int[] nums, int target) {   //Q2 solution  //leetcode  = 33
        int start = 0;
        int end = nums.length - 1;

        while(start<=end) {
            int mid = start + (end - start) / 2;    //to control overflow 
            if(nums[mid] == target) {
                System.out.println("The index of the target element is : " + mid); //mid;
                break;
            } else if(nums[mid] >= nums[start]) {
                if(nums[mid] > target && nums[start] <= target) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if(nums[mid] < target && nums[end] >= target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
        System.out.println("The target element does not exist in the given array");
        
    }

    public static void buyandsellstocks(int[] prices) {     //Q3 solution  //leetcode = 121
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

    public static void trappedrainwater(int[] height) {     //Q4 solution  // leetcode = 42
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

    public static void main(String args[]) {
        System.out.println("Hello World, Welcome To DSA");


        /*Q1- given an integer array nums, return true if any value appears at least twice in the array, and return false 
        if every element is distinct. */
        // int nums[] = {1, 2, 3, 4};
        // System.out.println( scan_duplicate(nums) );



        /*Q2-There is an integer array nums sorted in ascending order (with distinct values). prior to being passed to your 
        function, nums is possibly rotated at an unknown pivot index k (1 <= k < nums.length) such that the resulting 
        array is [nums[k], nums[k+1],..nums[n-1], nums[0],..nums[k-1]] (0-indexed). For example, [0,1,2,4,5,6,7]
         might be rotated at pivot index 3 and become [4,5,6,7,0,1,2]. Given the array nums after the possible rotation 
         and an integer target, return the index of target if it is in nums.or -1 if it is not in nums, 
         You must write an algorithm with O(log.n)] runtime complexity.*/ 

        // int nums[] = {4, 5, 6, 7, 0, 1, 2};    //if target=0 then output will be 4.
        // search_Element_Index(nums, 0);



        /*Q3- best time to buy and sell stocks ( time complexity is O(n) )
            You are given an array prices where prices[i] is the price of a given stock on the ith day.
            You want to maximize your profit by choosing a single day to buy one stock and choosing a 
            different day in the future to sell that stock.
           Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
            prices = [7, 1, 5, 3, 6, 4]             */

        // int prices[] = {7, 1, 5, 3, 6, 4};
        // buyandsellstocks(prices);



        /*Q4- trapping rainwater problem (learn about auxiliary array)
            given n non negative integers representing an elevation map where the width of each bar is 1, compute how much 
            water it can trap after raining. 
            height = [4, 2, 0, 6, 3, 2, 5]  */

        int height[] = {4, 2, 0, 6, 3, 2, 5};
        trappedrainwater(height);


        /*Q5- (this problem use list to return the numbers and hashsets to store them .these data structures are new so we 
             will learn them later)
        Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] 
        such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.
        Notice that the solution set must not contain duplicate triplets.   */







        int a = 10;

    }
}