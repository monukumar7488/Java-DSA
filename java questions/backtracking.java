import java.util.*;

public class backtracking {

    public static boolean solveMaze(int maze[][]) {
        int n = maze.length;
        int sol[][] = new int [n][n];
        if(solveMazeUtil(maze, 0, 0, sol) == false) {
            System.out.println("Solution does not exist");
            return false;
        }
        printSolution(sol);
        return true;
    }
    public static boolean solveMazeUtil(int maze[][], int x, int y, int sol[][]) {
        if(x==maze.length-1 && y==maze.length-1 && maze[x][y]==1) {
            sol[x][y] = 1;
            return true;
        }
        if(isSafe(maze, x, y)==true) {
            if(sol[x][y]==1) {
                return false;
            }
            sol[x][y]=1;

            if(solveMazeUtil(maze, x+1, y, sol)) {
                return true;
            }
            if(solveMazeUtil(maze, x, y+1, sol)) {
                return true;
            }
            sol[x][y] = 0;
            return false;
        }
        return false;
    }
    public static boolean isSafe(int maze[][], int x, int y) {
        return (x>=0 && x<maze.length && y>=0 && y<maze.length && maze[x][y]==1);
    }
    public static void printSolution(int sol[][]) {
        for(int i=0; i<sol.length; i++) {
            for(int j=0; j<sol.length; j++) {
                System.out.print(sol[i][j] + " ");
            }
            System.out.println();
        }
    }

    final static char[][] l = {{}, {}, {'a', 'b', 'c'},{'d', 'e', 'f'},{'g', 'h', 'i'},{'j', 'k', 'l'},{'m', 'n', 'o'},{'p', 'q', 'r', 's'},{'t', 'u', 'v'},{'w','x', 'y', 'z'}};
    public static void letterCombinations(String d) {
        int len = d.length();
        if(len == 0) {
            System.out.print("");
            return;
        }
        bfs(0, len, new StringBuilder(), d);
    } 
    public static void bfs(int pos, int len, StringBuilder sb, String d) {
        if(pos == len) {
            System.out.print(sb.toString()+" ");
        } else {
            char[] letters = l[Character.getNumericValue(d.charAt(pos))];
            for(int i=0; i<letters.length; i++) {
                bfs(pos+1, len, new StringBuilder(sb).append(letters[i]), d);
            }
        }
    }

    static int N = 8;     
    public static boolean solveKt() {
        int sol[][] = new int[N][N];
        for(int x=0; x<N; x++) {
            for(int y=0; y<N; y++) {
                sol[x][y]=-1;
            }
        }
        int xMove[] = {2, 1, -1, -2, -2, -1, 1, 2};
        int yMove[] = {1, 2, 2, 1, -1, -2, -2, -1};
        sol[0][0] = 0;

        if(!solveKtUtil(0, 0, 1, sol, xMove, yMove)) {
            System.out.println("Solution does not exist");
        } else {
            printSolution(sol);
        }
        return true;
    }
    public static boolean solveKtUtil(int x, int y, int moveI, int sol[][], int xMove[], int yMove[]) {
        int k, next_x, next_y;
        if(moveI == N * N) {
            return true;
        }
        for(k=0; k<N; k++) {
            next_x = x + xMove[k];
            next_y = y + yMove[k];
            if(isSafe(next_x, next_y, sol)) {
                sol[next_x][next_y] = moveI;
                if(solveKtUtil(next_x, next_y, moveI+1, sol, xMove, yMove)) {
                    return true;
                } else {
                    sol[next_x][next_y] = -1;    //backtracking step
                }
            }
        }
        return false;
    }
    public static boolean isSafe(int x, int y, int sol[][]) {
        return (x>=0 && x<N && y>=0 && y<N && sol[x][y]== -1);
    }


    public static void main(String args[]) {
        System.out.println("hello");


        /*Q1- (Rat in a Maze) You are given a starting position for a rat which is stuck in a maze at an initial point(0,0)
        (the maze can be thought of as a 2-dimensional plane). The maze would be given in the form of a square matrix of
        order N X N where the cells with value 0 represent the maze's blocked locations while value 1 is the open/available
        path that the rat can take to reach its destination. The rat's destination is at (N-1, N-1).
        Your task is to find all the possible paths that the rat can take to reach from source to destination in the maze.
        The possible directions that can take to move in the maze are 'up' , 'down', 'left', 'right' */

        int maze[][] ={{1,0,0,0},
                      {1,1,0,1},
                      {0,1,0,0},
                      {1,1,1,1}};
        //solveMaze(maze); 







        /*Q2-(Keypad Combinations) Given a String containing digits from 2-9 inclusive. print all possible letter 
             combinations that the number could represent. You can print the answer in any order.
             A mapping of digits to letters(just like on the telephone buttons)
             NOTE- 1 does not map to any letters.*/ 
        //letterCombinations("26");                  //need to understand the logic in this question






        /*Q3-(Knight's Tour) Given N X N board with the knight placed on the first block of an empty board, moving according 
           to the rules of chess , Knights must visit each square exactly one. print the order of each cell in which they are 
           visited.*/
        //solveKt();




    }
}