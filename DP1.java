import java.util.*;

public class DP1 {

    public static int fib(int n) {   //Recursion    TC = O(2*n)      Nth Fibonacci Number
        if(n == 0 || n == 1) {
            return n;
        }
        return fib(n-1) + fib(n-2);
    }
    public static int fib(int n, int dp[]) {   //Recursion + memoization   TC = O(n)
        if(n == 0 || n == 1) {
            return n;
        }

        if(dp[n] != 0) {
            return dp[n];
        }
        dp[n] = fib(n-1, dp) + fib(n-2, dp);

        return dp[n];
    }
    public static int fibTabulation(int n) {   //Recursion + Tabulation   TC = O(n)
        int dp[] = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;

        for(int i=2; i<=n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }


    public static int countWays(int s) {  //recursion
        if(s == 0) {
            return 1;
        }
        if(s < 0) {
            return 0;
        }
        return countWays(s-1) + countWays(s-2);
    }
    public static int countWays(int s, int dp1[]) {  //recursion + memoization
        if(s == 0) {
            return 1;
        }
        if(s < 0) {
            return 0;
        }
        if(dp1[s] != 0) {
            return dp1[s];
        }
        dp1[s] = countWays(s-1, dp1) + countWays(s-2, dp1);
        return dp1[s];
    }
    public static int countWaysTab(int s) {    //recursion + tabulation
        int dp[] = new int[s+1];
        dp[0] = 1;
        
        for(int i=1; i<=s; i++) {
            if(i == 1) {
                dp[i] = dp[i-1] + 0;
            } else {
                dp[i] = dp[i-1] + dp[i-2];
            }
        }
        return dp[s];
    }


    public static int knapSack(int val[], int wt[], int W, int n) {  //recursion     TC = O(2*n) 
        if(W == 0 || n == 0) {
            return 0;
        }
        if(wt[n-1] <= W) {  //valid
            int ans1 = val[n-1] + knapSack(val, wt, W-wt[n-1], n-1);  //include
            int ans2 = knapSack(val, wt, W, n-1);   //exclude

            return Math.max(ans1, ans2);
        } else {    //not valid
            return knapSack(val, wt, W, n-1);  //exclude
        }
    }
    public static int knapSack(int val[], int wt[], int W, int n, int dp2[][]) {  //recursion + memoization     TC = O(n*W) 
        if(W == 0 || n == 0) {
            return 0;
        }
        if(dp2[n][W] != -1) {
            return dp2[n][W];
        }
        if(wt[n-1] <= W) {  //valid
            int ans1 = val[n-1] + knapSack(val, wt, W-wt[n-1], n-1, dp2);  //include
            int ans2 = knapSack(val, wt, W, n-1, dp2);   //exclude

            dp2[n][W] = Math.max(ans1, ans2);
            return dp2[n][W];
        } else {    //not valid
            dp2[n][W] = knapSack(val, wt, W, n-1, dp2);  //exclude
            return dp2[n][W];
        }
    }
    public static int  knapSackTab(int val[], int wt[], int W) {  //recursion + tabulation        TC = O(n*W)
        int n = val.length;
        int dp[][] = new int[n+1][W+1];

        for(int i=0; i<dp.length; i++) {  //0th col
            dp[i][0] = 0;
        }
        for(int j=0; j<dp[0].length; j++) {  //0th row
            dp[0][j] = 0;
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<W+1; j++) {
                int v = val[i-1]; //ith item value
                int w = wt[i-1];  //ith item weight

                if(w <= j) {   //valid
                    int incProfit = v + dp[i-1][j-w];
                    int excProfit = dp[i-1][j];

                    dp[i][j] = Math.max(incProfit, excProfit);
                } else {    //invalid
                    int excProfit = dp[i-1][j];
                    dp[i][j] = excProfit;
                }
            }
        }
        return dp[n][W];
    }


    public static boolean targetSumSubset(int arr[], int sum) {    //tabulation    TC = O(n*sum)
        int n = arr.length;
        boolean dp[][] = new boolean[n+1][sum+1];

        for(int i=0; i<n+1; i++) {  //initialization  (i- items, j- target sum)
            dp[i][0] = true;
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<sum+1; j++) {
                int v = arr[i-1];
                if(v <= j && dp[i-1][j-v] == true) {  //include
                    dp[i][j] = true;
                } else {                       //exclude
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }

    public static void main(String args[]) {
        System.out.println("Hello Dynamic Programming :)");

        int n = 7;
        System.out.println(fib(n)); //nth fibonacci number starting with 0th fibonacci number (recursion)  TC = O(2*n)

        int dp[] = new int[n+1];
        System.out.println(fib(n, dp));   //recursion + memoization     TC = O(n)
        System.out.println(fibTabulation(n));   //Recursion + Tabulation   TC = O(n)





        //Q- Climbing Stairs (Fibonacci concept variation)
        //   Count ways to reach the nth stair. The person can climb either 1 stair or 2 stairs at a time.
        int s = 5;
        System.out.println(countWays(s));     //recursion

        int dp1[] = new int[s+1];
        System.out.println(countWays(s, dp1));  //recursion + memoization
        System.out.println(countWaysTab(s));    //recursion + tabulation






        //Q- 0-1 KnapSack Problem
        int val[] = {15, 14, 10, 45, 30};
        int wt[] =   {2, 5, 1, 3, 4};
        int W = 7; //total allowed weight     now find maximum profit
        System.out.println(knapSack(val, wt, W, val.length));  //recursion
        
        int dp2[][] = new int[val.length+1][W+1];
        for(int i=0; i<dp2.length; i++) {
            for(int j=0; j<dp2[0].length; j++) {
                dp2[i][j] = -1;
            }
        } 
        System.out.println(knapSack(val, wt, W, val.length, dp2)); //recursion + memoization
        System.out.println(knapSackTab(val, wt, W));           //recursion + tabulation





        //Q- Target Sum Subset (0-1 knapsack variation)
        int arr[] = {4, 2, 7, 1, 3};
        int sum = 10;
        System.out.println(targetSumSubset(arr, sum));  //tabulation


    }
}