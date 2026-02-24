import java.util.*;

public class Graphs4 {

    //static int n = 7;   //for union find
    static int n = 4;   //for kruskal's algorithm
    static int par[] = new int[n];
    static int rank[] = new int[n];

    public static void init() {     //initialize parent
        for(int i=0; i<n; i++) {
            par[i] = i;
        }
    }

    /*public static int find(int x) {
        if(x == par[x]) {
            return x;
        }
        return find(par[x]);
    }*/
    public static int find(int x) {   //path compression optimization in union find
        if(x == par[x]) {
            return x;
        }
        return par[x] = find(par[x]);
    }

    public static void union(int a, int b) {
        int parA = find(a);
        int parB = find(b);

        if(rank[parA] == rank[parB]) {
            par[parB] = parA;
            rank[parA]++;
        }
        else if(rank[parA] < rank[parB]) {
            par[parA] = parB;
        } else {
            par[parB] = parA;
        }
    }


    static class Edge implements Comparable<Edge> {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
        @Override
        public int compareTo(Edge e2) {
            return this.wt - e2.wt;
        }
    }
    static void createGraph(ArrayList<Edge> edges) {
        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 15));
        edges.add(new Edge(0, 3, 30));
        edges.add(new Edge(1, 3, 40));
        edges.add(new Edge(2, 3, 50));
    }
    public static void kruskalMST(ArrayList<Edge>edges, int V) {  //T.C = O(V + E logE)
        init(); //initializing parent

        Collections.sort(edges);   //tc = O(E logE)

        int mstCost = 0;
        int count = 0;

        for(int i=0; count < V-1; i++) {
            Edge e = edges.get(i);

            int parA = find(e.src);
            int parB = find(e.dest);

            if(parA != parB) {
                union(e.src, e.dest);
                mstCost += e.wt;
                count++;
            }
        }
        System.out.println(mstCost);
    }

    public static int[][] floodFill(int image[][], int sr, int sc, int color) {   //T.C= O(n*m)
        boolean vis[][] = new boolean[image.length][image[0].length];

        helper(image, sr, sc, color, vis, image[sr][sc]);

        return image; 
    }
    public static void helper(int[][] image, int sr, int sc, int color, boolean[][] vis, int orgCol) {
        if(sr < 0 || sr >= image.length || sc < 0 || sc >= image[0].length || vis[sr][sc] || image[sr][sc] != orgCol) {
            return;
        }

        image[sr][sc] = color;
        vis[sr][sc] = true;   //check this as it is not mentioned in video solution
        helper(image, sr, sc-1, color, vis, orgCol);   //left
        helper(image, sr, sc+1, color, vis, orgCol);   //right
        helper(image, sr-1, sc, color, vis, orgCol);   //up
        helper(image, sr+1, sc, color, vis, orgCol);   //down
    }

    public static void main(String args[]) {
        System.out.println("Hello graphs part 4");

        //  Disjoint set data structure / union find DS/ merge DS

        // init();  //initializing parent
        // System.out.println(find(3));    //ans = 3
        // union(1, 3);
        // System.out.println(find(3));    //ans = 1
        // union(2, 4);
        // union(3, 6);
        // union(1, 4);
        // System.out.println(find(3));    //ans = 1
        // System.out.println(find(4));    //ans = 1
        // union(1, 5);





        //Kruskal's Algorithm
        int V = 4;
        ArrayList<Edge> edges = new ArrayList<>();
        createGraph(edges);
        kruskalMST(edges, V);    // ans = 55






        //Q- (Flood Fill Algorithm)  || leetCode = 733
        /*You are given an image represented by an m x n grid of integers image, where image[i][j] represents the pixel 
        value of the image. You are also given three integers sr, sc, and color. Your task is to perform a flood fill 
        on the image starting from the pixel image[sr][sc].

        To perform a flood fill:

        Begin with the starting pixel and change its color to color.
        Perform the same process for each pixel that is directly adjacent (pixels that share a side with the original pixel,
        either horizontally or vertically) and shares the same color as the starting pixel.
        Keep repeating this process by checking neighboring pixels of the updated pixels and modifying their color if
        it matches the original color of the starting pixel.
        The process stops when there are no more adjacent pixels of the original color to update.
        Return the modified image after performing the flood fill.*/
        int image[][] = {{1, 1, 1},
                         {1, 1, 0},      //here we use implicit graph concept
                         {1, 0, 1}};
        int sr = 1; //starting row
        int sc = 1; //starting column
        int color = 2;
        floodFill(image, sr, sc, color);
        for(int i = 0; i<image.length; i++) {
            for(int j=0; j<image[0].length; j++) {
                System.out.print(image[i][j] + " ");
            }
            System.out.println();
        }

    }
}