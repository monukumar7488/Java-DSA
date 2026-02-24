import java.util.*;
import java.util.LinkedList;

public class Graphs2 {

    static class Edge {   //creating a graph (Adjacency List)
        int src;
        int dest;
        //int wt;
        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
            //this.wt = w;
        }
    }


    /*public static void createGraph(ArrayList<Edge>[] graph) {   //for cycle detection (Undirected Graph)
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }


        //    0-----3
        //   /|     |
        //  / |     | 
        // 1  |     |  
        //  \ |     | 
        //   \|     |     
        //    2     4 
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));

        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 3));
    }*/
    public static boolean detectCycle(ArrayList<Edge>[] graph) {  //detect cycle in Undirected Graph
        boolean vis[] = new boolean[graph.length];

        for(int i=0; i<graph.length; i++) {
            if(!vis[i]) {
                if(detectCycleUtil(graph, vis, i, -1)) {
                    return true;  //cycle exists in one of the parts of the graph
                }
            }
        }
        return false;
    }
    public static boolean detectCycleUtil(ArrayList<Edge>[] graph, boolean vis[], int curr, int par) {
        vis[curr] = true;
        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            if(!vis[e.dest]) {                                     //case 3
                if(detectCycleUtil(graph, vis, e.dest, curr)) {
                    return true;
                }
            }
            else if(vis[e.dest] && e.dest != par) {     //case 1  
                return true;
            }
            // case 2  ---> do nothing(continue)
        }
        return false;
    }


    /*public static void createGraph(ArrayList<Edge>[] graph) {   // to check bipartite 
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        //         0
        //       /  \
        //     /      \
        //    1        2
        //     \      /
        //      \    /
        //       3--4

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
    }*/
    public static boolean isBipartite(ArrayList<Edge>[] graph) {
        int col[] = new int[graph.length];  //to track color
        for(int i=0; i<graph.length; i++) {
            col[i] = -1;   //no color
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<graph.length; i++) {
            if(col[i] == -1) {                    //BFS
                q.add(i);
                col[i] = 0;                  //yellow

                while(!q.isEmpty()) {
                    int curr = q.remove();
                    for(int j=0; j<graph[curr].size(); j++) {
                        Edge e = graph[curr].get(j);

                        if(col[e.dest] == -1) {
                            int nextCol = col[curr] == 0 ? 1 : 0;
                            col[e.dest] = nextCol;
                            q.add(e.dest);
                        }
                        else if(col[e.dest] == col[curr]) {
                            return false;             //not bipartite
                        }
                    }
                }
            }
        }
        return true;
    }


    /*public static void createGraph(ArrayList<Edge>[] graph) {   //to check if the cycle exist or not  ( Directed Graph )
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));   //no cycle (false case)   V=4
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 3));



        // graph[0].add(new Edge(0, 2));   // cycle (true case)   V=4

        // graph[1].add(new Edge(1, 0));

        // graph[2].add(new Edge(2, 3));

        // graph[3].add(new Edge(3, 0));



    }*/
    public static boolean isCycle(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];

        for(int i=0; i<graph.length; i++) {
            if(!vis[i]) {
                if(isCycleUtil(graph, i, vis, stack)) {
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean isCycleUtil(ArrayList<Edge>[] graph, int curr, boolean vis[], boolean stack[]) {
        vis[curr] = true;
        stack[curr] = true;

        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            if(stack[e.dest]) {   //cycle exist
                return true;   
            }
            if(!vis[e.dest] && isCycleUtil(graph, e.dest, vis, stack)) {
                return true;
            }
        }
        stack[curr] = false;
        return false;
    }


    /*public static void createGraph(ArrayList<Edge>[]graph) {   //topological sort (only for directed acyclic graph(DAG))
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        //  5----->0<-----4
        //  |             |
        //  |             |
        //  |5>2          |4>1
        //  2----->3----->1

        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 1));

        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));

        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }*/
    public static void topSort(ArrayList<Edge>[]graph) {    // (topological sort) using DFS
        boolean vis[] = new boolean[graph.length];
        Stack<Integer>s = new Stack<>();

        for(int i=0; i<graph.length; i++) {
            if(!vis[i]) {
                topSortUtil(graph, i, vis, s);   // modified DFS
            }
        }
        while(!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
        System.out.println();
    }
    public static void topSortUtil(ArrayList<Edge>[] graph, int curr, boolean[] vis, Stack<Integer>s) {
        vis[curr] = true;
        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]) {
                topSortUtil(graph, e.dest, vis, s);
            }
        }
        s.push(curr);
    }

    public static void topSort2(ArrayList<Edge>[] graph) {  //(topological sort) using BFS --- Kahn's Algorithm
        int inDegree[] = new int[graph.length];
        calcInDegree(graph, inDegree);

        Queue<Integer>q = new LinkedList<>();

        for(int i=0; i<graph.length; i++) {
            if(inDegree[i] == 0) {
                q.add(i);
            }
        }

        while(!q.isEmpty()) {      //BFS
            int curr = q.remove();
            System.out.print(curr + " ");   //topological sort print

            for(int i=0; i<graph[curr].size(); i++) {
                Edge e = graph[curr].get(i);
                inDegree[e.dest]--;

                if(inDegree[e.dest] == 0) {
                    q.add(e.dest);
                }
            }
        }
        System.out.println();
    }
    public static void calcInDegree(ArrayList<Edge>[] graph, int inDegree[]) {   //calculate inDegree value of each vertex in graph
        for(int i=0; i<graph.length; i++) {
            int vertex = i;
            for(int j=0; j<graph[vertex].size(); j++) {
                Edge e = graph[vertex].get(j);

                inDegree[e.dest]++;
            }
        }
    }

    
    public static void createGraph(ArrayList<Edge>[]graph) {   //print all paths form source to destination(Directed graph)
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        //  5------>0<------4
        //  |      |        |
        //  |      |        |
        //  |5>2   |0>3     |4>1
        //  2------>3------>1
        
        graph[0].add(new Edge(0, 3));

        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 1));

        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));

        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }
    public static void printAllPath(ArrayList<Edge>[] graph, int src, int dest, String path) {//print all paths(directed graph)
        if(src == dest) {
            System.out.println(path + dest + " ");
            return;
        }

        for(int i=0; i<graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            printAllPath(graph, e.dest, dest, path + src);
        }
    }



    public static void main(String args[]) {
        System.out.println("Hello graph --> (part 2)");


        // int V = 5;                                         //detect cycle in Undirected graph
        // @SuppressWarnings("unchecked")
        // ArrayList<Edge>[] graph = new ArrayList[V];
        // //    0-----3
        // //   /|     |
        // //  / |     | 
        // // 1  |     |  
        // //  \ |     | 
        // //   \|     |     
        // //    2     4
        // createGraph(graph);
        // System.out.println(detectCycle(graph));  




                                                        
        // int V = 5;                                         //Bipartite graph
        // @SuppressWarnings("unchecked")
        // ArrayList<Edge>[] graph = new ArrayList[V];
        // createGraph(graph);
        // //         0
        // //       /  \
        // //     /      \
        // //    1        2
        // //     \      /
        // //      \    /
        // //       3--4
        // System.out.println(isBipartite(graph));





        // int V = 4;                                             //Cycle Detection  ( Directed Graph )
        // @SuppressWarnings("unchecked")
        // ArrayList<Edge>[] graph = new ArrayList[V];
        // createGraph(graph);
        // //   
        // //     two graphs are in the function
        // //           one will return false
        // //           other one will return true
        // //
        // //
        // System.out.println(isCycle(graph));





        // int V = 6;                                     //Topological Sort   (  Both Using DFS  and BFS(Kahn's Algorithm))
        // @SuppressWarnings("unchecked")
        // ArrayList<Edge>[] graph = new ArrayList[V];
        // createGraph(graph);
        // //  5----->0<-----4
        // //  |             |
        // //  |             |
        // //  |5>2          |4>1
        // //  2----->3----->1
        // topSort(graph);      //output :- 5 4 2 3 1 0     //using DFS
        // topSort2(graph);    //output :-  4 5 0 2 3 1    //using BFS (Kahn's Algorithm)




        int V = 6;                          //print all paths from src to dest(directed graph)   TC = O(v*v(exponential))
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        //  5------>0<------4
        //  |      |        |
        //  |      |        |
        //  |5>2   |0>3     |4>1
        //  2------>3------>1
        int src = 5, dest = 1;
        printAllPath(graph, src, dest, "");








        // int V = 6;                       //Dijkstra's Algorithm(shortest path from the source to all vertices(weighted graph))
        // @SuppressWarnings("unchecked")
        // ArrayList<Edge>[] graph = new ArrayList[V];
        //     1------->3
        //   ^/|   7   ^|\1
        //  2/ |        | \3>5
        //  0  |1      2|  5
        //  4\ |        | /^
        //    \|1>2     |/5
        //(0>2)2------->4
        //         3

        //above graph is weighted directed graph (we solve this problem in another file named Dijkstra)
        





    }
}