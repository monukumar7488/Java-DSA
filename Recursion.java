public class Recursion {

    public static void printDecOrder(int n) {   //print numbers  in decreasing order
        if(n == 0) {
            return;
        }
        System.out.print(n + " ");
        printDecOrder(n-1);
    }

    public static void printIncOrder(int n) {   //print numbers in increasing order
        if(n == 0) {
            return;
        }
        printIncOrder(n-1);
        System.out.print(n + " ");
    }

    public static int factorial(int n) {       //return factorial of a number
        if(n == 0) {
            return 1;
        }
        return n*factorial(n-1);
    }

    public static int calSum(int n) {          //return sum fo first n natural numbers
        if(n == 1) {
            return 1;
        }
        return n+calSum(n-1);
    }

    public static int fibonacci(int n) {       //return the nth fibonacci number
        if(n < 2) {
            return n;
        }
        return fibonacci(n-1)+fibonacci(n-2);
    }

    public static boolean isSorted(int arr[], int i) {    //checking the array is sorted in increasing order or not. 
        if(i == arr.length-1) {
            return true;
        }
        if(arr[i] < arr[i+1]) {
            return isSorted(arr, i+1);
        }
        return false;
    }

    public static int firstOcc(int arr[], int key, int i) {  //return index of first occurrence of element in array. 
        if(i == arr.length) {
            return -1;
        }
        if(arr[i] == key) {
            return i;
        }
        return firstOcc(arr, key, i+1);
    }

    public static int lastOcc(int arr[], int key, int i) {  //return index of last occurrence of element in array. 
        if(i == arr.length) {
            return -1;
        }
        if(arr[i] == key) {
            return Math.max(i, lastOcc(arr, key, i+1));
        }
        return lastOcc(arr, key, i+1);
    }

    public static int power(int x, int n) {      //return the value of x^n (x to the power n).
        if(n == 0) {
            return 1;
        }
        return x*power(x,n-1);
    }
    public static int optimizedPower(int x, int n) {    //return the value of(x^n) optimized solution
        if(n == 0) {
            return 1;
        }
        int halfpower = optimizedPower(x, n/2);  
        int halfpowersq = halfpower * halfpower;

        if(n % 2 != 0) {
            halfpowersq = x*halfpowersq;
        }
        return halfpowersq;
    }

    public static int tilingProblem(int n) {
        if(n == 0 || n == 1) {
            return 1;
        }
        int fnm1 = tilingProblem(n-1);  //vertically choice
        int fnm2 = tilingProblem(n-2);  //horizontally choice
        int totways = fnm1 + fnm2;
        return totways;
    }
    
    public static void removeDuplicates(String str, int i, StringBuilder newstr, boolean map[]) {
        if(i == str.length()) {
            System.out.print(newstr);
            return;
        }
        char currchar = str.charAt(i);
        if(map[currchar-'a'] == true) {
            removeDuplicates(str, i+1, newstr, map);
        } else {
            map[currchar-'a'] = true;
            removeDuplicates(str, i+1, newstr.append(currchar), map);
        }
    }

    public static int friendsPairing(int n) {
        if(n == 1 || n == 2) {
            return n;
        }
        int fnm1 = friendsPairing(n-1);
        int fnm2 = friendsPairing(n-2);
        int pairways = (n-1) * fnm2;
        int totways = fnm1 + pairways;
        return totways;
    }

    public static void printBinStrings(int n, int lastplace, String str) {
        if(n == 0) {
            System.out.println(str);
            return;
        }
        printBinStrings(n-1, 0, str+"0");
        if(lastplace == 0) {
            printBinStrings(n-1, 1, str+"1");
        }
    }


    public static void main(String args[]) {
        System.out.println("hello Recursion");

        // int n = 15;              
        // printDecOrder(n);        //Print numbers from n to 1.
        // System.out.println();

        // printIncOrder(n);        //Print numbers from 1 to n.
        // System.out.println();

        //System.out.println(factorial(5));   //print the factorial of a number.

        //System.out.println(calSum(11));     //print the sum of first n natural numbers.

        //System.out.println(fibonacci(5));     //print the Nth fibonacci number.

        int arr[] = {1, 4, 0, 9, 7, 9, 0, 15, 18, 1}; 
        //System.out.println(isSorted(arr, 0));   //checking the array is sorted in increasing order or not.

        //System.out.println(firstOcc(arr, 11, 0));   //print index of first occurrence of element in array.

        //System.out.println(lastOcc(arr, 1, 0));      //print index of last occurrence of element in array.


        //System.out.println(power(2,5));         //print the value of x^n (x=2 to the power n=5).
        //System.out.println(optimizedPower(2,5));   //optimized solution to calculate power.


        //Q- (Tiling Problem) Given a "2 * n" board and tiles of size "2 * 1" , count the number of ways to tile 
        //   the given board using "2 * 1" tiles.   (a tile can either be placed vertically or horizontally).
        // int n = 3;
        // System.out.println(tilingProblem(n));



        //Q- Remove Duplicates in a String.
        // String name = "moonnnuuuukkuummaarr";
        // StringBuilder newstr = new StringBuilder("");
        // boolean map[] = new boolean[25];
        // removeDuplicates(name, 0, newstr, map);
    




        //Q- (Friends Pairing problem) Given n friends, each one can remain single or can be paired up with some other 
        //    friend. Each friend can be paired only once. Find out the total number of ways in which friends can remain
        //    single or can be paired up.
        // int n = 4;
        // System.out.println(friendsPairing(n));



        //Q- (Binary String Problem) Print all binary Strings of size N without consecutive ones(1).
        String str = "";
        printBinStrings(2, 0, str);
        



















    }
}