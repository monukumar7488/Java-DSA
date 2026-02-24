import java.util.*;

public class DP3 {

    public static boolean isMatch(String s, String p) {    //tabulation     TC = O(n*m)
        int n = s.length();
        int m = p.length();
        boolean dp[][] = new boolean[n+1][m+1];  //create table

        dp[0][0] = true;                    //initialization
        for(int i=1; i<n+1; i++) {
            dp[i][0] = false;
        }
        for(int j=1; j<m+1; j++) {
            if(p.charAt(j-1) == '*') {
                dp[0][j] = dp[0][j-1];
            }
        }

        for(int i=1; i<n+1; i++) {     //fill bottom up
            for(int j=1; j<m+1; j++) {
                if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?') {
                    dp[i][j]= dp[i-1][j-1];
                }
                else if(p.charAt(j-1) == '*') {
                    dp[i][j] = dp[i-1][j] || dp[i][j-1];
                }
                else {
                    dp[i][j] = false;
                }
            }
        }
        return dp[n][m];
    }

    public static int catalanRec(int n) {    //recursion
        if(n == 0 || n == 1) {
            return 1;
        }
        int ans = 0;
        for(int i=0; i<=n-1; i++) {
            ans += catalanRec(i) * catalanRec(n-i-1);
        }
        return ans;
    }
    public static int catalanMemo(int n, int dp[]) {   //recursion + memoization   
        if(n == 0 || n == 1) {
            return 1;
        }
        if(dp[n] != -1) {
            return dp[n];
        }
        int ans = 0;
        for(int i=0; i<=n-1; i++) {
            ans += catalanMemo(i, dp) * catalanMemo(n-i-1, dp);
        }
        return dp[n] = ans;
    }
    public static int catalanTab(int n) {   //tabulation    TC = O(n*2)
        int dp[] = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;
        
        for(int i=2; i<=n; i++) {
            for(int j=0; j<=i-1; j++) {
                dp[i] += dp[j] * dp[i-j-1];
            }
        }
        return dp[n];
    }

    public static int countBST(int n) {   //tabulation    TC = O(n*2)
        int dp[] = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;
        
        for(int i=2; i<=n; i++) {
            for(int j=0; j<=i-1; j++) {
                int left = dp[j];
                int right = dp[i-j-1];
                dp[i] += left * right;
            }
        }
        return dp[n];
    }

    public static int mountainRanges(int n) {      //tabulation    TC = O(n*2)
        int dp[] = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;
        
        for(int i=2; i<=n; i++) {
            for(int j=0; j<=i-1; j++) {
                int inside = dp[j];
                int outside = dp[i-j-1];
                dp[i] += inside * outside;
            }
        }
        return dp[n];
    }

    public static int mcm(int arr[], int i, int j) {   //recursion
        if(i == j) {
            return 0;   //single matrix case
        }
        int minCost = Integer.MAX_VALUE;
        for(int k=i; k<=j-1; k++) {
            int cost1 = mcm(arr, i, k);   //A1*.....*Ak
            int cost2 = mcm(arr, k+1, j);  //AK+1*......*Aj

            int cost3 = arr[i-1] * arr[k] * arr[j];

            int finalCost = cost1 + cost2 + cost3;

            minCost = Math.min(finalCost, minCost);
        }
        return minCost;
    }
    public static int mcmMemo(int arr[], int i, int j, int dp1[][]) { //recursion + memoization    TC = O(n*2)
        if(i == j) {
            return 0;
        }
        if(dp1[i][j] != -1) {
            return dp1[i][j];
        }
        int ans = Integer.MAX_VALUE;
        for(int k=i; k<=j-1; k++) {
            int cost1 = mcmMemo(arr, i, k, dp1);
            int cost2 = mcmMemo(arr, k+1, j, dp1);

            int cost3 = arr[i-1] * arr[k] * arr[j];
            
            int finalCost = cost1 + cost2 + cost3;

            ans = Math.min(finalCost, ans);
        }
        return dp1[i][j] = ans;
    }
    public static int mcmTab(int arr[]) {     //tabulation
        int n = arr.length;
        int dp[][] = new int[n][n];
        for(int i=0; i<n; i++) {
            dp[i][i] = 0;
        }

        for(int len=2; len<=n-1; len++) {
            for(int i = 1; i<=n-len; i++) {  //row
                int j = i + len - 1;  //column
                dp[i][j] = Integer.MAX_VALUE;

                for(int k=i; k<=j-1; k++) {
                    int cost1 = dp[i][k];
                    int cost2 = dp[k+1][j];
                    int cost3 = arr[i-1] * arr[k] * arr[j];

                    dp[i][j] = Math.min(dp[i][j], cost1+cost2+cost3);
                }
            }
        }
        return dp[1][n-1];
    }

    public static int minPartition(int num[]) {   //tabulation    TC = O(n*W)
        int n = num.length;
        int sum = 0;
        for(int i=0; i<num.length; i++) {
            sum += num[i];
        }
        int W = sum / 2;
        int dp[][] = new int[n+1][W+1];

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<W+1; j++) {
                if(num[i-1] <= j) {
                    dp[i][j] = Math.max(num[i-1]+dp[i-1][j-num[i-1]], dp[i-1][j]);
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        int sum1 = dp[n][W];  //subset 1
        int sum2 = sum - sum1;  //subset 2
        return Math.abs(sum1 - sum2);
    }

    public static int minJumps(int nums[]) {    
        int n = nums.length;
        int dp[] = new int[n];
        java.util.Arrays.fill(dp, -1);
        
        dp[n-1] = 0;

        for(int i=n-2; i>=0; i--) {
            int steps = nums[i];
            int ans = Integer.MAX_VALUE;
            for(int j=i+1; j<=i+steps && j<n; j++) {
                if(dp[j] != -1) {
                    ans = Math.min(ans, dp[j]+1);
                }
            }
            if(ans != Integer.MAX_VALUE) {
                dp[i] = ans;
            }
        }
        return dp[0];
    }

    public static void main(String args[]) {
        System.out.println("Hello DP part 3 ");





        //Q- Wildcard Matching
        /*Given a text and a wildcard pattern, implement wildcard pattern matching algorithm that finds if wildcard
          pattern is matched with text. The matching should cover the entire text(not partial text). The wildcard
          pattern  can include the characters '?' and '*'.
          '?' ~ matches any single character
          '*' ~ matches any sequence of characters(including the empty sequence) */

        String text = "baaabab";
        String pattern = "*****ba*****ab";
        //System.out.println(isMatch(text, pattern));




        // Catalan's Number   (1, 1, 2, 5, 14, 42, 132, ......)
        int n = 6;
        //System.out.println(catalanRec(n));  //recursion

        int dp[] = new int[n+1];
        java.util.Arrays.fill(dp, -1);
        //System.out.println(catalanMemo(n, dp));   //recursion + memoization
        //System.out.println(catalanTab(n));    //tabulation




        //Q- Count BSTs  (catalans variation)
        //find number of all possible BSTs with given n nodes
        int m = 3;
        //System.out.println(countBST(m));




        //Q- Mountain Ranges or Mountains & valleys    (catalans variation)
        //At any moment the number of down strokes cannot be more or less than number of up strokes.   (/)-> up,  (\)-> down
        int pairs = 4;  //  (/\, /\, /\, /\)   find number of mountain ranges = ?
        //System.out.println(mountainRanges(pairs));






        // Matrix Chain Multiplication (MCM)    (DP on grid)
        int arr[] = {1, 2, 3, 4, 3};   //find minimum cost = ?
        //System.out.println(mcm(arr, 1, arr.length-1));    //recursion

        int dp1[][] = new int[arr.length][arr.length];
        for(int i=0; i<dp1.length; i++) {
            java.util.Arrays.fill(dp1[i], -1);
        }
        //System.out.println(mcmMemo(arr, 1, arr.length-1, dp1));  //recursion + memoization
        //System.out.println(mcmTab(arr));   //tabulation





        //Q- minimum partitioning / minimum subset sum difference / partitioning subsets  (0-1 knapsack variation)
        int num[] = {1, 6, 11, 5};   //minimum difference = ?
        //System.out.println(minPartition(num));





        //Q- Minimum Array Jumps
        int nums[] = {2, 3, 1, 1, 4};  //minimum jumps = ?
        System.out.println(minJumps(nums));   //kadanes algorithm(arrays)


    }
}