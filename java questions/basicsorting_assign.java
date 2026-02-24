public class basicsorting_assign {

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

    public static void bubblesort(int arr[]) {   //(a) solution  ||  sorting in descending order using bubblesort
        for(int i=0; i<arr.length-1; i++) {
            for(int j=1; j<arr.length-i; j++) {
                if(arr[j] > arr[j-1]) {
                    Swap(arr, j, j-1);
                }
            }
        }
    }

    public static void selectionsort(int arr[]) {   //(b) solution   || sorting in descending order using selection sort
        for(int i=0; i<arr.length-1; i++) {
            int maxpos = i;
            for(int j=i; j<arr.length-1; j++) {
                if(arr[maxpos] < arr[j]) {
                    maxpos = j;
                }
            }
            Swap(arr, maxpos, i);
        }
    }

    public static void insertionsort1(int arr[]) {   //(c) solution  || sorting in descending order
        for(int i=1; i<arr.length; i++) {
            int curr = arr[i];
            int prev = i-1;

            while (prev >=0 && arr[prev] < curr) {   //finding out the correct position to insert
                arr[prev+1] = arr[prev];
                prev--;
            }
            arr[prev+1] = curr;     //insertion
        }
    }

    public static void insertionsort2(int arr[]) {    //(c) solution (another approach)  || sorting in descending order
        for(int i=0; i<arr.length-1; i++) {    //here we assume that till i(th) turn the elements are sorted
            for(int j=i+1; j>0; j--) {
                if(arr[j] > arr[j-1] ) {      //here if the condition not satisfied then we need not check to other previous elements (j-1) as they are already sorted so we break the loop 
                    Swap(arr, j, j-1);
                } else {
                    break;
                }
            }
        }
    }

    public static void countingsort(int arr[]) {   //(d) solution   || sorting in descending order
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++) {        //finding the value of largest element 
            largest = Math.max(largest, arr[i]);
        }

        int count[] = new int[largest + 1];    //make count array to check the frequency of the elements in original array
        for(int i=0; i<arr.length; i++) {
            count[ arr[i] ]++;
        }

        int j= 0;
        for(int i=count.length-1; i>=0; i--) {   //sorting in descending order
            while(count[i] > 0) {
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void main(String args[]) {
        System.out.println("Hello World");

        /*Q-sort the given array in descending order using all the mentioned method below
        (a) - bubblesort
        (b) - selectionsort
        (c) - insertionsort 
        (d) - countingsort 
        */
        int arr[] = {6, 2, 8, 7, 4, 5, 3, 1};


        // bubblesort(arr);   //(a) solution
        // PrintArr(arr);


        // selectionsort(arr);   //(b) solution
        // PrintArr(arr);

        // insertionsort1(arr);    //(c) solution
        // insertionsort2(arr);   //another approach
        // PrintArr(arr);


        countingsort(arr);      //(d) solution
        PrintArr(arr);




    }
}