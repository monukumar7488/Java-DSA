import java.util.*;
// import java.util.Arrays;      //for using inbuilt function to sort array in ascending order
// import java.util.Collections;  //for using inbuilt function to sort array in descending order

public class BasicSorting {

    public static void PrintArr(int arr[]) {         //for printing the elements of the array
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void Swap(int arr[], int j ,int k) {      //for swapping two numbers in array
        int temp = arr[j];
        arr[j] = arr[k];
        arr[k] = temp;
    }

    public static void BubbleSort(int arr[]) {
        for(int i=0; i<arr.length-1; i++) {
            for(int j=0; j<arr.length-1-i; j++) {
                if(arr[j] > arr[j+1]) {
                    Swap(arr, j, j+1);
                }
            }
        }
    }

    public static void SelectionSort(int arr[]) {
        for(int i=0; i<arr.length-1; i++) {
            int minpos = i;                     //it is the position of the minimum element in the unsorted array
            for(int j=i+1; j<arr.length; j++) {
                if(arr[minpos] > arr[j]) {
                    minpos = j;
                }
            }
            Swap(arr, minpos, i);
        }
    }

    public static void InsertionSort1(int arr[]) {    //first approach
        for(int i=1; i<arr.length; i++) {
            int curr = arr[i];
            int prev = i-1;
            while(prev >=0 && arr[prev] > curr) {    //finding out the correct position to insert
                arr[prev+1] = arr[prev];
                prev--;
            }
            arr[prev+1] = curr;       //insertion
        }
    }

    public static void InsertionSort2(int arr[]) {   //second approach
        for(int i=0; i<arr.length-1; i++) {
            for(int j=i+1; j>0; j--) {
                if(arr[j] < arr[j-1]) {
                    Swap(arr, j, j-1);
                } else {
                    break;
                }
            }
        }
    }

    public static void CountingSort(int arr[]) {
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++) {       //finding value of largest element in the array
            largest = Math.max(largest, arr[i]);
        }

        int count[] = new int[largest + 1];      //making new array size one more than largest element to include zero 
        for(int i=0; i<arr.length; i++) {     //checking the frequency of each element in the array
            count[ arr[i] ]++;
        }

        int j=0;
        for(int i=0; i<count.length; i++) {    //sorting
            while(count[i] > 0) {
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void main(String args[]) {
        System.out.println("hello world");

        int arr[] = {5, 4, 1, 3, 2};

        BubbleSort(arr);
        PrintArr(arr);

        // SelectionSort(arr);
        // PrintArr(arr);

        // InsertionSort1(arr);
        // PrintArr(arr);

        // InsertionSort2(arr);
        // PrintArr(arr);

        // CountingSort(arr);
        // PrintArr(arr);







        //here below we are using inbuilt function to sort array in ascending order

        // Arrays.sort(arr);     //you have to ( import java.util.Arrays ) package  to use this inbuilt function
        // Arrays.sort(arr, 0, 3);   //you can sort specific part of the array here 3 is ending index (that is not included)   
        // PrintArr(arr);  





        //here below we are using inbuilt function to sort array in descending order
        //below function will only work on objects of a class and    not work on primitive datatypes

        // Integer arr[] = {4, 2, 7,  8, 9, 6};        //arr is the object of Integer class
        // Arrays.sort(arr, Collections.reverseOrder());      //you have to ( import java.util.Collections) package to use this inbuilt function
        // Arrays.sort(arr, 0, 4, Collections.reverseOrder());   //4th index is not included





    }
}