import java.util.*;

public class matrices_assign{

    public static void FrequencyOfElem(int matrix[][], int element) {   //function to find the frequency of the element 
        int counter = 0;
        for(int i=0; i<matrix.length; i++) {
            for(int j=0; j<matrix[0].length; j++) {
                if(matrix[i][j] == element) {
                    counter++;
                }
            }
        }
        System.out.println("The count of number " + element +" is " + counter);
    }

    public static void SumOfRowNo(int array[][], int rowno) {   //Sum of elements of the given row no in the 2D array
        int sum = 0;
        for(int j=0; j<array[0].length; j++) {
            sum += array[rowno][j];
        }
        System.out.println("The sum of the elements of row number " + rowno + " is " + sum);
    }

    public static void Transpose(int matrix[][]) {   //transpose is the process of swapping the rows to columns

        int transpose[][] = new int[matrix[0].length][matrix.length];
        for(int i=0; i<matrix[0].length; i++) {
            for(int j=0; j<matrix.length; j++) {
                transpose[i][j] = matrix[j][i];
            }
        }

        for(int i=0; i<matrix[0].length; i++) {
            for(int j=0; j<matrix.length; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String args[]) {
        System.out.println("hello world ");


        /*Q1- Print the number of 7's that are in the given 2D array.
              int matrix[][] = {{4, 7, 8},
                                {8, 8, 7}};*/

        int matrix[][] = {{4, 7, 8},
                          {8, 8, 7},
                          {7, 2, 1}};

        //FrequencyOfElem(matrix, 7);



        /*Q2- Print out the sum of the numbers in the second row of the 2D array */
        // int array[][] = {{1, 4, 9},
        //                  {11, 4, 3},
        //                  {2, 2, 3}};                  
        // SumOfRowNo(array, 1);



        /*Q3- Write a program to find transpose of a matrix */
        Transpose(matrix);
    }
}