import java.util.*;

public class DP2 {

    public static int unboundedKnapsack(int val[], int wt[], int W) {   //tabulation     TC = O(n*W)
        int n = val.length;
        int dp[][] = new int[n+1][W+1];

        for(int i=0; i<n+1; i++) {  //0th column
            dp[i][0] = 0;
        }
        for(int j=0; j<W+1; j++) {  //0th row
            dp[0][j] = 0;
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<W+1; j++) {
                if(wt[i-1] <= j) {
                    dp[i][j] = Math.max(val[i-1] + dp[i][j-wt[i-1]], dp[i-1][j]);
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][W];
    }


    public static int coinChange(int coins[], int sum) {   //tabulation     TC = O(n*sum)
        int n = coins.length;
        int dp[][] = new int[n+1][sum+1];

        for(int i=0; i<n+1; i++) {
            dp[i][0] = 1;    //i- coins, j- sum
        }
        for(int j=1; j<sum+1; j++) {
            dp[0][j] = 0;
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<sum+1; j++) {
                if(coins[i-1] <= j) {
                    dp[i][j] = dp[i][j-coins[i-1]] + dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }

    public static int rodCutting(int length[], int price[], int totRod) {  //tabulation   TC = O(n*totRod)
        int n = price.length;
        int dp[][] = new int[n+1][totRod+1];

        for(int i=0; i<n+1; i++) {
            dp[i][0] = 0;
        }
        for(int j=0; j<totRod+1; j++) {   //i- price, j- rod length
            dp[0][j] = 0;
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<totRod+1; j++) {
                if(length[i-1] <= j) {
                    dp[i][j] = Math.max(price[i-1] + dp[i][j-length[i-1]],  dp[i-1][j]);
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][totRod];
    }



    public static int lcs(String str1, String str2, int n, int m) {  //recursion
        if(n == 0 || m == 0) {
            return 0;
        }
        if(str1.charAt(n-1) == str2.charAt(m-1)) {  //same character
            return 1 + lcs(str1, str2, n-1, m-1);
        } else {                                   //different character
            int ans1 = lcs(str1, str2, n-1, m);
            int ans2 = lcs(str1, str2, n, m-1);
            return Math.max(ans1, ans2);
        }
    }
    public static int lcs2(String str1, String str2, int n, int m, int dp[][]) {  //recursion + memoization   TC = O(n*m)
        if(n == 0 || m == 0) {
            return 0;
        }
        if(dp[n][m] != -1) {
            return dp[n][m];
        }
        if(str1.charAt(n-1) == str2.charAt(m-1)) {  //same character
            return dp[n][m] = 1 + lcs2(str1, str2, n-1, m-1, dp);
        } else {                                   //different character
            int ans1 = lcs(str1, str2, n-1, m);
            int ans2 = lcs(str1, str2, n, m-1);
            return dp[n][m] = Math.max(ans1, ans2);
        }
    }
    public static int lcsTab(String str1, String str2) {    //tabulation    TC = O(n*m)
        int n = str1.length(), m = str2.length();
        int dp[][] = new int[n+1][m+1];

        for(int i=0; i<n+1; i++) {
            dp[i][0] = 0;      //i- str1 length
        }
        for(int j=0; j<m+1; j++) {
            dp[0][j] = 0;      //j- str2 length
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<m+1; j++) {
                if(str1.charAt(i-1) == str2.charAt(j-1)) {
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    int ans1 = dp[i-1][j];
                    int ans2 = dp[i][j-1];
                    dp[i][j] = Math.max(ans1, ans2);
                }
            }
        }
        return dp[n][m];
    }


    public static int longestCommonSubstring(String str1, String str2) {     //tabulation    TC = O(n*m)
        int n = str1.length(), m = str2.length();
        int ans = 0;
        int dp[][] = new int[n+1][m+1];

        for(int i=0; i<n+1; i++) {
            dp[i][0] = 0;      //i- str1 length
        }
        for(int j=0; j<m+1; j++) {
            dp[0][j] = 0;      //j- str2 length
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<m+1; j++) {
                if(str1.charAt(i-1) == str2.charAt(j-1)) {
                    dp[i][j] = 1 + dp[i-1][j-1];
                    ans = Math.max(ans, dp[i][j]);
                } else {
                    dp[i][j] = 0;
                }
            }
        }
        return ans;
    }

    public static int lis(int arr[]) {           //tabulation    TC = O(n*m)
        HashSet<Integer>set = new HashSet<>();
        for(int i=0; i<arr.length; i++) {
            set.add(arr[i]);
        }
        int arr2[] = new int[set.size()];  //store unique elements
        int i = 0;
        for(int num : set) {
            arr2[i] = num;
            i++;
        }
        java.util.Arrays.sort(arr2);  //ascending order

        return lcs(arr, arr2);
    }
    public static int lcs(int arr[], int arr2[]) {
        int n = arr.length;
        int m = arr2.length;
        int dp[][] = new int[n+1][m+1];

        for(int i=0; i<n+1; i++) {
            dp[i][0] = 0;
        }
        for(int j=0; j<m+1; j++) {
            dp[0][j] = 0;
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<m+1; j++) {
                if(arr[i-1] == arr2[j-1]) {
                    dp[i][j] = dp[i-1][j-1] + 1;
                } else {
                    int ans1 = dp[i-1][j];
                    int ans2 = dp[i][j-1];
                    dp[i][j] = Math.max(ans1, ans2);
                }
            }
        }
        return dp[n][m];
    }

    public static int editDistance(String str1, String str2) {   //tabulation  TC = O(n*m)
        int n = str1.length();
        int m = str2.length();
        int dp[][] = new int[n+1][m+1];  //create 2D array

        for(int i=0; i<n+1; i++) {   //initialization
            for(int j=0; j<m+1; j++) {
                if(i == 0) {
                    dp[i][j] = j;
                }
                if(j == 0) {
                    dp[i][j] = i;
                }
            }
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<m+1; j++) {
                if(str1.charAt(i-1) == str2.charAt(j-1)) {
                    dp[i][j] = dp[i-1][j-1];
                } else {
                    int add = dp[i][j-1] + 1;
                    int del = dp[i-1][j] + 1;
                    int rep = dp[i-1][j-1] + 1;

                    dp[i][j] = Math.min(add, Math.min(del, rep));
                }
            }
        }
        return dp[n][m];
    }

    public static void main(String args[]) {
        System.out.println("Hello DP part 2 :)");

        //Unbounded  Knapsack
        int val[] = {15, 14, 10, 45, 30};
        int wt[] =  { 2,  5,  1,  3,  4};
        int W = 7; //maximum allowed weight     find maximum profit
        //System.out.println(unboundedKnapsack(val, wt, W));




        //Q- Coin Change (unbounded knapsack variation)
        int coins[] = {2, 5, 3, 6};
        int sum = 10;  //find total ways to give the sum amount using available coins.
        //System.out.println(coinChange(coins, sum));




        //Q- Rod Cutting (unbounded knapsack variation)
        // Given a rod of length n inches and an array of prices that includes prices of all pieces of size smaller 
        // than n. Determine the maximum value obtainable by cutting  up the rod and selling the pieces.
        int length[] = {1, 2, 3, 4, 5, 6, 7, 8};
        int price[] = {1, 5, 8, 9, 10, 17, 17, 20};
        int totRod = 8;
        //System.out.println(rodCutting(length, price, totRod));





        // Longest Common Subsequence (LCS)
        // A subsequence of a string is a new string generated from the original string with some characters(can be none)
        // deleted without changing the relative order of the remaining characters.
        String str1 = "abcdge";
        String str2 = "abedg";
        int n = str1.length();
        int m = str2.length();
        //System.out.println(lcs(str1, str2, n, m));   //recursion

        int dp[][] = new int[n+1][m+1];
        for(int i=0; i<n+1; i++) {
            for(int j=0; j<m+1; j++) {
                dp[i][j] = -1;
            }
        }
        //System.out.println(lcs2(str1, str2, n, m, dp));  //recursion + memoization
        //System.out.println(lcsTab(str1, str2));  //tabulation







        //Q- Longest Common Substring  (LCS variation)
        //A substring is a contiguous sequence of characters within a string.
        String s1 = "ABCDGH";
        String s2 = "ACDGHR";
        //System.out.println(longestCommonSubstring(s1, s2));




        //Q- Longest Increasing Subsequence (LIS)  (LCS variation)
        int arr[] = {50, 3, 10, 7, 40, 80};   //length if LIS = ?
        //System.out.println(lis(arr));    





        //Q- Edit Distance     (LCS Variation)
        /*Given two strings word1 ans word2, return the minimum number of operations required to convert word1 to word2.
        you have the following three operations permitted on a word
        ~ insert a character
        ~ delete a character
        ~ replace a character */
        String word1 = "intention";
        String word2 = "execution";
        System.out.println(editDistance(word1, word2));





        //Q- String conversion  (similar to edit distance problem  only difference is only 2 operations(delete, insert) allowed)
        String str3 = "pear";
        String str4 = "sea";





        

    }
}