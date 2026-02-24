import java.util.*;

public class divandconq{

    public static String[] mergeSort(String[] arr, int lo, int hi) {
        if(lo == hi) {
            String[] a = {arr[lo]};
            return a;
        }
        int mid = lo + (hi-lo)/2;
        String[] arr1 = mergeSort(arr, lo, mid);
        String[] arr2 = mergeSort(arr, mid+1, hi);
        String[] arr3 = merge(arr1, arr2);
        return arr3;
    }
    public static String[] merge(String[] arr1, String[] arr2) {
        int m = arr1.length;
        int n = arr2.length;
        String[] arr3 = new String[m+n];
        int idx = 0;
        int i = 0;
        int j = 0;
        while(i < m && j < n) {
            if(isAlphabeticallySmaller(arr1[i], arr2[j])) {
                arr3[idx] = arr1[i];
                i++;
                idx++;
            } else {
                arr3[idx] = arr2[j];
                j++;
                idx++;
            }
        }
        while(i < m ) {
            arr3[idx] = arr1[i];
            i++;
            idx++;
        }
        while(j < n) {
            arr3[idx] = arr2[j];
            j++;
            idx++; 
        }
        return arr3;
    }
    public static boolean isAlphabeticallySmaller(String str1, String str2) {
        if(str1.compareTo(str2) < 0) {
            return true;   //return true if str1 appears before str2 in alphabetical order
        }
        return false;
    }
    
    public static int majorityElement(int[] nums) {
        return majorityElementRec(nums, 0, nums.length-1);
    }
    public static int majorityElementRec(int[] nums, int lo, int hi) {
        if(lo == hi) {    //the only element in an array of size 1 is the majority element
            return nums[lo];
        }
        int mid = lo + (hi - lo) / 2;
        int left = majorityElementRec(nums, lo, mid);
        int right = majorityElementRec(nums, mid+1, hi);
        if(left == right) {   //if the two halves agree on the majority element then return it
            return left;
        }
        int leftCount = countInRange(nums, left, lo, hi);  //otherwise count each element and return the winner
        int rightCount = countInRange(nums, right, lo, hi);
        return leftCount > rightCount ? left : right;
    }
    public static int countInRange(int[] nums, int num, int lo, int hi) {
        int count = 0;
        for(int i=lo; i<=hi; i++) {
            if(nums[i] == num) {
                count++;
            }
        }
        return count;
    }

    public static int getInversions(int  arr[]) {
        int n = arr.length;
        return mergeSort(arr, 0, n-1);
    }
    public static int mergeSort(int arr[], int left, int right) {
        int invCount = 0;
        if(right > left) {
            int mid = (right + left) / 2;

            invCount = mergeSort(arr, left, mid);
            invCount += mergeSort(arr, mid+1, right);
            invCount += merge(arr, left, mid+1, right);
        }
        return invCount;
    }
    public static int merge(int arr[], int left, int mid, int right) {
        int i =left, j = mid, k = 0;
        int invCount = 0;
        int temp[] = new int[(right - left + 1)];
        while( (i<mid) && (j<=right) ) {
            if(arr[i] <= arr[j]) {
                temp[k] = arr[i];
                k++;
                i++;
            } else {
                temp[k] = arr[j];
                invCount += (mid-i);
                k++;
                j++;
            }
        }
        while(i < mid) {
            temp[k] = arr[i];
            k++;
            i++;
        }
        while(j<=right) {
            temp[k] = arr[j];
            k++;
            j++;
        }
        for(i=left, k=0; i<=right; i++, k++) {
            arr[i] = temp[k];
        }
        return invCount;
    }


    public static void main(String args[]) {
        System.out.println("hello world");

        /*Q1-Apply mergeSort to sort an array of Strings. (Assume that all the characters in all the Strings are in lowercase).
        input : {"sun", "earth", "mars", "mercury"} |  output : {"earth", "mars", "mercury", "sun"} */
        String arr[] = {"sun", "earth", "mars", "mercury"};
        //String ans[] = mergeSort(arr, 0, arr.length-1);
        //System.out.println(Arrays.toString(ans));



        /*Q2-Given an array nums of size n, return the majority element.  majority element is that appears more than n/2 times
            you may assume that the majority element  always exists in the array.  (LeetCode - 169)
        input : [3, 2, 3]  |  output : 3  */
        int nums[] = {3, 2, 3};
        //brute force approach is to find the count the occurrence of all the elements in the arr using nested loop and
        // compare to majority element count.   TC = O(n * 2)

        //another approach using divide and conquer concept(mergeSort)
        //System.out.println(majorityElement(nums));   //TC = O( n * log(n) ) 





        /*Q3-Given an array of integers. Find the inversion count in the array 
        Inversion count-for an array, inversion count indicates how far(or close) the array is from being sorted. If 
        the array is already sorted then the inversion count is zero. If an array is sorted in reverse order the inversion
        count is the maximum. Formerly two elements a[i] and a[j] form an inversion if a[i] > a[j] and i<j.
        input : arr[]={2,4,1,3,5}  | output : 3 ( (2,1), (4,1), (4,3) ) */
        int arr1[] = {2, 4, 1, 3, 5};
        //brute force is to count the inversion of each element using nested loop  TC = O(n*2)

        //another approach is to use modified mergeSort
        //System.out.println(getInversions(arr1));   //TC = O( n * log(n) )




        
    }
}