import java.util.*;

public class Matrices {

    public static void searchelement(int matrix[][], int key) {    //to search element and also find maximum and minimum element
        int maximum = Integer.MIN_VALUE , minimum = Integer.MAX_VALUE;
        for(int i=0; i<matrix.length; i++) {
            for(int j=0; j<matrix[0].length; j++) {
                if(key == matrix[i][j]) {
                    System.out.println("The key is at index : (" + i + "," + j +")");
                    
                }
                if(maximum < matrix[i][j]) {
                    maximum = matrix[i][j];
                }
                if(minimum > matrix[i][j]) {
                    minimum = matrix[i][j];
                }
            }
        }
        System.out.println("The maximum element is : " + maximum);
        System.out.println("The minimum element is : " + minimum);
    }

    public static void PrintColNo(int matrix[][], int colno) {    //print all elements in the given column number
        for(int i=0; i<matrix.length; i++) {
            System.out.print( matrix[i][colno] + " ");
        }
        System.out.println();
    }

    public static void PrintRowNo(int matrix[][], int rowno) {   //print all elements in the given row number
        for(int j=0; j<matrix[0].length; j++) {
            System.out.print( matrix[rowno][j] + " ");
        }
        System.out.println();
    }

    public static void PrintSpiral(int matrix[][]) {     // Classical Questions  || Asked in multiple companies
        int startrow = 0, endrow = matrix.length-1, startcol = 0, endcol = matrix[0].length-1;

        while(startrow <= endrow && startcol <= endcol) {

            for(int j=startcol; j<=endcol; j++) {    //Top Boundary
                System.out.print(matrix[startrow][j] + " ");
            }

            for(int i=startrow+1; i<=endrow; i++) {   //Right Boundary
                System.out.print(matrix[i][endcol] + " ");
            }

            for(int j=endcol-1; j>=startcol; j--) {   //Bottom Boundary
                if(startrow == endrow) {
                    break;
                }
                System.out.print(matrix[endrow][j] + " ");
            }

            for(int i=endrow-1; i>=startrow+1; i--) {  //Left Boundary
                if(startcol == endcol) {
                    break;
                }
                System.out.print(matrix[i][startcol] + " ");
            }

            startrow++;   //updating after printing outer boundary
            endrow--;
            startcol++;
            endcol--;
        }
        System.out.println();
    }

    public  static int DiagonalSum1(int matrix[][]) {   //Brute force approach  || time complexity is  O(n*2)
        int sum = 0;
        for(int i=0; i<matrix.length; i++) {
            for(int j=0; j<matrix[0].length; j++) {
                if(i == j) {                // Primary diagonal sum
                    sum += matrix[i][j];
                }
                else if(i + j == matrix.length-1) {    // Secondary diagonal sum
                    sum += matrix[i][j];
                }
            }
        }
        return sum;
    }

    public static int DiagonalSum2(int matrix[][]) {   //Optimized approach  || time complexity is O(n)
        int sum = 0;
        for(int i=0; i<matrix.length; i++) {
            sum += matrix[i][i];       //Primary diagonal sum

            if(i != matrix.length-1-i) {    //Secondary diagonal sum   
                sum += matrix[i][matrix.length-1-i];
            }
        }
        return sum;
    }

    public static boolean Element_SortedMatrix1(int matrix[][], int key) {   //brute force  || time complexity is O(n*2)
        for(int i=0; i<matrix.length; i++) {
            for(int j=0; j<matrix[0].length; j++) {
                if(key == matrix[i][j]) {
                    System.out.println("the key is at index : ( " + i + "," + j +" )");
                    return true;
                }
            }
        }
        System.out.println("the key is not found");
        return false;
    }

    public static boolean Element_SortedMatrix2(int matrix[][], int key) {  //using row wise sorted property and applying binary search || T.C is O( n(log n) ) 
        for(int i=0; i<matrix.length; i++) {
            int start = 0, end = matrix[0].length-1;

            while(start <= end) {
                int mid = (start + end) / 2;
                if(key == matrix[i][mid]) {
                    System.out.println("the key is at index : ( " + i + "," + mid +" )");
                    return true;
                }
                if(key > matrix[i][mid]) {
                    start = mid + 1; 
                } else {
                    end = mid - 1;
                }

            }
        }
        System.out.println("the key is not found!");
        return false;
    }

    public static boolean StairCaseSearch1(int matrix[][], int key) {    //Optimized approach to find element in sorted matrix  || T.C is O(n + m)
        int row = 0, col = matrix[0].length-1;
        while(row <= matrix.length-1 && col >=0) {
            if(key == matrix[row][col]) {
                System.out.println("The index of the key is : (" + row + "," + col + ")");
                return true;
            }
            else if(key < matrix[row][col]) {
                col--;
            }
            else {
                row++;
            }
        }
        System.out.println("The key is not found ! ");
        return false;
    }

    public static boolean StairCaseSearch2(int matrix[][], int key) {
        int row = matrix.length-1, col = 0;
        while(row >= 0 && col <= matrix[0].length-1) {
            if(key == matrix[row][col])  {
                System.out.println("The index of the key is : (" + row + "," + col + ")");
                return true;
            }
            else if(key > matrix[row][col]) {
                col++;
            }
            else {
                row--;
            }
        }
        System.out.println("The key is not found ! ");
        return false;
    }


    public static void main(String args[]) {
        System.out.println("hello matrix (2D Array)");

        // int matrix[][] = new int [3][3];      //n = row(matrix.length)   ||  m = column(matrix[0].length)

        // Scanner sc = new Scanner(System.in);
        // for(int i=0; i<matrix.length; i++) {         //input array
        //     for(int j=0; j<matrix[0].length; j++) {
        //         matrix[i][j] = sc.nextInt();
        //     }
        // }

        // for(int i=0; i<matrix.length; i++) {        //output array
        //     for(int j=0; j<matrix[0].length; j++) {
        //         System.out.print(matrix[i][j] + " ");
        //     } 
        //     System.out.println();
        // }



        // int matrix[][] = {{1, 2, 3},
        //                   {4, 5, 6},
        //                   {7, 8, 9}};

        // int key = 8;
        // searchelement(matrix, key);    // also find minimum and maximum element in the array




        // Spiral Matrix Concept
        int matrix[][] = { {1, 2, 3, 4},
                           {5, 6, 7, 8},
                           {9, 10, 11, 12},
                           {13, 14, 15, 16} };              
        
        //PrintSpiral(matrix);       //asked in various companies  (classical question)




        //Diagonal Sum Concept  (Only for rows = columns)

        //System.out.println("The sum of the diagonal of the matrix is :" + DiagonalSum1(matrix));
        //System.out.println("The sum of the diagonal of the matrix is :" + DiagonalSum2(matrix));



        //Search element in sorted matrix
        
        // Element_SortedMatrix1(matrix, 5);   //brute force approach
        // Element_SortedMatrix2(matrix, 9);  //using row wise sorted property so using binary search 

        // StairCaseSearch1(matrix, 15);    //optimized approach to search element in sorted matrix 
        // StairCaseSearch2(matrix, 16);




        //print specific row or column
        PrintColNo(matrix, 2);
        PrintRowNo(matrix, 3);


    }
}