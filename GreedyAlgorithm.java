import java.util.*;
import java.util.Arrays;

public class GreedyAlgorithm {

    static class Job {
        int deadline;
        int profit;
        int id;
        public Job(int i, int d, int p) {
            id = i;
            deadline = d;
            profit = p;
        }
    }

    public static void main(String args[]) {
        System.out.println("Hello Greedy Algorithm");


        //Activity Selection Problem
        /*You are given n activities with their start and end times. Select the maximum number of activities that can be
        performed by a single person, assuming that a person can only work on a single activity at a time.
        Activities are sorted according to end time. */
        int start[] = {1, 3, 0, 5, 8, 5};
        int  end[] =  {2, 4, 6, 7, 9, 9};
        
        // int maxAct = 0;
        // ArrayList<Integer>ans =  new ArrayList<>();
        // maxAct = 1; 
        // ans.add(0);
        // int lastEnd = end[0];

        // for(int i=1; i<end.length; i++) {
        //     if(start[i] >= lastEnd) {
        //         maxAct++;
        //         ans.add(i);
        //         lastEnd = end[i];
        //     }
        // }
        // System.out.println("maximum activities = " + maxAct);
        // for(int i=0; i<ans.size(); i++) {
        //     System.out.print("A"+ans.get(i)+" ");
        // }
        // System.out.println();




        //Another case is if we have to do the endTime basis sorting.

        // int start[] = {0, 1, 3, 5, 5, 8};
        // int end[] = {6, 2, 4, 7, 9, 9};
        // int activities[][] = new int[start.length][3];
        // for(int i=0; i<start.length; i++) {
        //     activities[i][0] = i;
        //     activities[i][1] = start[i];
        //     activities[i][2] = end[i];
        // }

        // java.util.Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));  //lambda function(short form)

        // int maxAct = 0;
        // ArrayList<Integer>ans = new ArrayList<>();
        // maxAct = 1;
        // ans.add(activities[0][0]);
        // int lastEnd = activities[0][2];
        // for(int i=1; i<end.length; i++) {
        //     if(activities[i][1] >= lastEnd) {
        //         maxAct++;
        //         ans.add(activities[i][0]);
        //         lastEnd = activities[i][2];
        //     }
        // }
        // System.out.println("max activities = " + maxAct);
        // for(int i=0; i<ans.size(); i++) {
        //     System.out.print("A"+ans.get(i)+" ");
        // }
        // System.out.println();







        //Fractional KnapSack Problem (Classical Problem)
        /*Given the weights and values of N items, put these items in a knapsack of capacity W to get the maximum total
        value in the knapsack. */
        // int val[] = {60, 100, 120};
        // int weight[] = {10, 20, 30};
        // int w = 50;

        // double ratio[][] = new double[val.length][2];
        // for(int i=0; i<val.length; i++) {
        //     ratio[i][0] = i;
        //     ratio[i][1] = val[i] / (double)weight[i];
        // }
        // java.util.Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        // int capacity = w;
        // int finalVal = 0;
        // for(int i=ratio.length-1; i>=0; i--) {
        //     int idx = (int)ratio[i][0];
        //     if(capacity >= weight[idx]) {   //include full item
        //         finalVal += val[idx];
        //         capacity -= weight[idx];
        //     } else {                         //include fractional part of item
        //         finalVal += (ratio[i][1] * capacity);
        //         capacity = 0;
        //         break;
        //     }
        // }
        // System.out.println("max total value in the knapsack = " + finalVal);
        // System.out.println();







        //Minimum Absolute Difference Pairs Problem
        /*Given two arrays A and B of equal length n. Pair each element of array A to an element in array B, such that
        sum S of absolute differences of all the pairs is minimum. */
        // int A[] = {4, 1, 8, 7};
        // int B[] = {2, 3, 6, 5};

        // Arrays.sort(A);
        // Arrays.sort(B);

        // int S = 0;
        // for(int i=0; i<A.length; i++) {
        //     S += Math.abs(A[i] - B[i]);    //inbuilt function to calculate absolute value
        // }
        // System.out.println("min absolute diff of pairs = " + S);
        // System.out.println();






        //Maximum Length Chain Of Pairs
        /*You are given n pairs of numbers. In every pair, the first number is always smaller than the second number.
        A pair(c,d) can come after pair(a,b) if b<c.
        find the longest chain which can be formed from a given set of pairs. */
        int pairs[][] = { {5,24}, {39,60}, {5,28}, {27,40}, {50,90} };
        // Arrays.sort(pairs, Comparator.comparingDouble(o -> o[1]));
        // int chainLen = 1;
        // int chainEnd = pairs[0][1];
        // for(int i=1; i<pairs.length; i++) {
        //     if(pairs[i][0] > chainEnd) {
        //         chainLen++;
        //         chainEnd = pairs[i][1];
        //     }
        // }
        // System.out.println("max length of chain = " + chainLen);
        // System.out.println();






        //Indian Coins Problem (Only for canonical number system)
        /*We are given an infinite supply of denominations[1, 2, 5, 10, 20, 50, 100, 500, 2000]. Find minimum number
        of coins/notes to make change for a value V. */
        Integer coins[] = {1, 2, 5, 10, 20, 50, 100, 500, 2000};
        // Arrays.sort(coins, Comparator.reverseOrder());
        // int countOfCoins = 0;
        // int amount = 590;
        // ArrayList<Integer>ans = new ArrayList<>();
        // for(int i=0; i<coins.length; i++) {
        //     if(coins[i] <= amount) {
        //         while(coins[i] <= amount) {
        //             countOfCoins++;
        //             ans.add(coins[i]);
        //             amount -= coins[i];
        //         }
        //     }
        // }
        // System.out.println("Total minimum coins used = " + countOfCoins);
        // for(int i=0; i<ans.size(); i++) {
        //     System.out.print(ans.get(i) + " ");
        // }
        // System.out.println();




        //Job Sequencing Problem
        /*Given an array of jobs where every job has a deadline and profit if the job is finished before the deadline.
        It is also given that every job takes a single unit of time, so the minimum possible deadline for any job is 1.
        Maximize the total profit if only one job can be scheduled at a time. */
        int jobsInfo[][] = { {4,20}, {1,10}, {1,40}, {1, 30} };
        // ArrayList<Job> jobs = new ArrayList<>();
        // for(int i=0; i<jobsInfo.length; i++) {
        //     jobs.add(new Job(i, jobsInfo[i][0], jobsInfo[i][1]));
        // }
        // Collections.sort(jobs, (obj1, obj2) -> obj2.profit - obj1.profit);   //descending order profit

        // ArrayList<Integer>seq = new ArrayList<>();
        // int time = 0;
        // for(int i=0; i<jobs.size(); i++) {
        //     Job curr = jobs.get(i);
        //     if(curr.deadline > time) {
        //         seq.add(curr.id);
        //         time++;
        //     }
        // }
        // System.out.println("max jobs = " + seq.size());
        // for(int i=0; i<seq.size(); i++) {
        //     System.out.print(seq.get(i) + " ");
        // }
        // System.out.println();





        //Chocola Problem / minimum cost to cut board into squares problem
        /*We are given a bar of chocolate composed of m X n square pieces. One should break the chocolate into single 
        squares. Each break of a part of the chocolate is charged a cost expressed by a positive integer. This cost does
        not depend on the size of the part that is being broken but only depends on the line the break goes along. Let us
        denote the costs of breaking along consecutive vertical lines with x1,x2,....x(M-1) and along horizontal lines 
        with y1,y2,....y(N-1).
        Compute the minimal cost of breaking the whole chocolate into single squares. */
        int n = 4, m = 6;
        Integer costVer[] = {2, 1, 3, 1, 4};
        Integer costHor[] = {4, 1, 2};

        Arrays.sort(costVer, Collections.reverseOrder());
        Arrays.sort(costHor, Collections.reverseOrder());

        int h = 0, v = 0;
        int hp = 1, vp = 1;   //hp and vp =number of horizontal and vertical parts
        int cost = 0;

        while(h < costHor.length && v < costVer.length) {
            if(costVer[v] <= costHor[h]) {     //horizontal cut
                cost += (costHor[h] * vp);
                hp++;
                h++;
            } else {                         //vertical cut
                cost += (costVer[v] * hp);
                vp++;
                v++;
            }
        }
        while(h < costHor.length) {
            cost += (costHor[h] * vp);
            hp++;
            h++;
        }
        while(v < costVer.length) {
            cost += (costVer[v] * hp);
            vp++;
            v++;
        }
        System.out.println("minimum cost of cuts = " + cost);
        System.out.println();

        
    }
}