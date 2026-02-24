import java.util.*;

public class Backtracking {

    public static void changedArr(int arr[], int i, int val) {
        if(i == arr.length) {
            System.out.println(java.util.Arrays.toString(arr));
            return;
        }

        arr[i] = val;
        changedArr(arr, i+1, val+1);
        arr[i] -= 2;
    }


    public static void findSubsets(String name, String ans, int i) {
        if(i == name.length()) {
            if(ans.length() == 0) {
                System.out.println("null");
            } else {
                System.out.println(ans);
            }
            return;
        }

        findSubsets(name, ans+name.charAt(i), i+1);
        findSubsets(name, ans, i+1);
    }


    public static void findPermutations(String name, String ans) {
        if(name.length() == 0) {
            System.out.println(ans);
            return;
        }
        
        for(int i=0; i<name.length(); i++) {
            char curr = name.charAt(i);
            String newname = name.substring(0, i) + name.substring(i+1);
            findPermutations(newname, ans+curr);
        }
    }

    
    public static int count = 0;
    public static  void nQueens(char board[][], int row) {
        if(row == board.length) {          //base case
            count++;
            printboard(board);
            return;
        }

        for(int j=0; j<board.length; j++) {      //column loop
            if(isSafe(board, row, j)) {
                board[row][j] = 'Q';
                nQueens(board, row+1);     //function call
                board[row][j] = 'X';       //backtracking step
            }
        }
    }
    public static boolean isSafe(char board[][], int row, int col) {    //Helper function  of nQueens problem
        for(int i=row-1; i>=0; i--) {     //vertical up
            if(board[i][col] == 'Q') {
                return false;
            }
        }

        for(int i=row-1, j=col-1; i>=0 && j>=0;  i--, j--) {   //diagonal left up
            if(board[i][j] == 'Q') {
                return false;
            }
        }

        for(int i=row-1, j=col+1; i>=0 && j<board.length;  i--, j++) {   //diagonal right up
            if(board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }
    public static void printboard(char board[][]) {    //Helper function 
        System.out.println("------CHESS BOARD------");
        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }


    public static int gridWays(int i, int j, int n, int m) {
        if(i == n-1 || j == m-1) {
            return 1;
        }
        if(i == n || j == m) {
            return 0;
        }

        int w1 = gridWays(i+1, j, n, m);
        int w2 = gridWays(i, j+1, n, m);

        return w1+w2;
    }
    public static int gridWays2(int row, int col) {     //optimized way to solve grid problem in O(n) time complexity
        return (fact((row-1)+(col-1))) / (fact(row-1)*fact(col-1));
    }
    public static int fact(int n) {       // function to return factorial of a number
        if(n == 0) {
            return 1;
        }
        return n*fact(n-1);
    }


    public static boolean sudokuSolver(int sudoku[][], int row, int col) {
        if(row == sudoku.length) {
            return true;
        }

        int nextRow = row, nextCol = col+1;
        if(nextCol == sudoku.length) {
            nextRow = row+1;
            nextCol = 0;
        }

        if(sudoku[row][col] != 0) {
            return sudokuSolver(sudoku, nextRow, nextCol);
        }

        for(int digit=1; digit <=9; digit++) {
            if(isSafe(sudoku, row, col, digit)) {
                sudoku[row][col] = digit;
                if(sudokuSolver(sudoku, nextRow, nextCol)) {
                    return true;
                }
                sudoku[row][col] = 0;
            }
        }

        return false;
    }
    public static boolean isSafe(int sudoku[][], int row, int col, int digit) {   //helper function of sudoku solver problem
        for(int i=0; i<9; i++) {           //column
            if(sudoku[i][col] == digit) {
                return false;
            }
        }

        for(int j=0; j<9; j++) {         //row
            if(sudoku[row][j] == digit) {
                return false;
            }
        }

        int sr = (row/3)*3, sc = (col/3)*3;   //grid of (3 X 3)
        for(int i=sr; i<sr+3; i++) {
            for(int j=sc; j<sc+3; j++) {
                if(sudoku[i][j] == digit) {
                    return false;
                }
            }
        }

        return true;
    }
    public static void printsudoku(int sudoku[][]) {
        for(int i=0; i<9; i++) {
            for(int j=0; j<9; j++) {
                System.out.print(sudoku[i][j] + " ");
            }
            System.out.println();
        }
    }
    

    public static void main (String args[]) {
        System.out.println("Hello Backtracking :) ");

        //modifying value of array at every index using Backtracking
        // int arr[] = {0, 0, 0, 0, 0};
        // changedArr(arr, 0, 1);
        // System.out.println(java.util.Arrays.toString(arr));



        // (Find Subsets)  find and print all subsets of a given String.
        // String name = "abc";
        // String ans = "";
        // findSubsets(name, ans, 0);
        // System.out.println();

        // (Find Permutations)  find and print all permutations of a String.
        // findPermutations(name, ans);
        // System.out.println();



        // (N-Queens)  place N queens on an N*N chessboard such that no 2 queens can attack each other.
        // char board[][] = new char[4][4];
        // for(int i=0; i<board.length; i++) {
        //     for(int j=0; j<board.length; j++) {
        //         board[i][j] = 'X';
        //     }
        // }
        // nQueens(board, 0);
        // System.out.println("Total number of ways to solve nQueens problem is : " + count);



        // (Grid Ways)  find number of ways to reach from (0,0) to (N-1,M-1) in a (N X M) grid.
        //              moves only allowed in right or down.
        // int row = 3, col = 3;
        // System.out.println("the total number of ways to reach destination is : " + gridWays(0, 0, row, col));
        // System.out.println("the total number of ways to reach destination is : " + gridWays2(row, col));



        // (Sudoku)  write a function to complete a sudoku
        int sudoku[][] = {{0, 0, 8, 0, 0, 0, 0, 0, 0},
                         {4, 9, 0, 1, 5, 7, 0, 0, 2},
                         {0, 0, 3, 0, 0, 4, 1, 9, 0},
                         {1, 8, 5, 0, 6, 0, 0, 2, 0},
                         {0, 0, 0, 0, 2, 0, 0, 6, 0},
                         {9, 6, 0, 4, 0, 5, 3, 0, 0},
                         {0, 3, 0, 0, 7, 2, 0, 0, 4},
                         {0, 4, 9, 0, 3, 0, 0, 5, 7},
                         {8, 2, 7, 0, 0, 9, 0, 1, 3}};

        if(sudokuSolver(sudoku, 0, 0)) {
            System.out.println("Solution exists ");
            printsudoku(sudoku);
        } else {
            System.out.println("Solution does not exist ");
        }



    }
}