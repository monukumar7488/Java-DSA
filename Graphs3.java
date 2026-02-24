import java.util.*;
import java.util.LinkedList;

public class Graphs3 {

    static class Edge {   //creating a graph (Adjacency List)
        int src;
        int dest;
        int wt;
        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    /*public static void createGraph(ArrayList<Edge>[] graph) {   // directed weighted graph(-ve weight also included)
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        //       1<-------- 4
        //    2/^|    -1    ^
        //    0  |-4        |4
        //    4\ |(1>2)     |
        //  (0>2)2--------->3
        //            2

        graph[0].add(new Edge(0, 1, 2));   
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 2, -4));

        graph[2].add(new Edge(2, 3, 2));

        graph[3].add(new Edge(3, 4, 4));

        graph[4].add(new Edge(4, 1, -1));

    }*/
    public static void bellmanFord(ArrayList<Edge> graph[], int src) {
        int dist[] = new int[graph.length];
        for(int i=0; i<dist.length; i++) {
            if(i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }
        int V = graph.length;
        for(int i=0; i<V-1; i++) {
            for(int j=0; j<graph.length; j++) {     //vertices
                for(int k=0; k<graph[j].size(); k++) {  //edges
                    Edge e = graph[j].get(k);

                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;

                    if(dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) {  //relaxation step
                        dist[v] = dist[u] + wt;
                    }
                }
            }
        }
        for(int i=0; i<dist.length; i++) {
            System.out.print(dist[i] + " ");
        }
        System.out.println();
    }


    public static void createGraph(ArrayList<Edge>[] graph) {   // undirected weighted graph
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        //       15
        //  0----------2
        //  | \        |
        //10|   \30    |50
        //  |      \   |
        //  |        \ |
        //  1----------3
        //      40


        graph[0].add(new Edge(0, 1, 10));   
        graph[0].add(new Edge(0, 2, 15));
        graph[0].add(new Edge(0, 3, 30));

        graph[1].add(new Edge(1, 0, 10));
        graph[1].add(new Edge(1, 3, 40));

        graph[2].add(new Edge(2, 0, 15));
        graph[2].add(new Edge(2, 3, 50));

        graph[3].add(new Edge(3, 0, 30));
        graph[3].add(new Edge(3, 1, 40));
        graph[3].add(new Edge(3, 2, 50));

    }
    static class Pair implements Comparable<Pair> {
        int v;
        int cost;
        public Pair(int v, int c) {
            this.v = v;
            this.cost = c;
        }
        @Override
        public int compareTo(Pair p2) {
            return this.cost - p2.cost;   //sort in ascending order
        }
    }
    public static void prims(ArrayList<Edge>graph[]) {
        boolean vis[] = new boolean[graph.length];
        PriorityQueue<Pair>pq = new PriorityQueue<>();
        pq.add(new Pair(0, 0));
        int finalCost = 0;

        while(!pq.isEmpty()) {
            Pair curr = pq.remove();

            if(!vis[curr.v]) {
                vis[curr.v] = true;
                finalCost += curr.cost;

                for(int i=0; i<graph[curr.v].size(); i++) {
                    Edge e = graph[curr.v].get(i);
                    pq.add(new Pair(e.dest, e.wt));
                }
            }
        }
        System.out.println("final(Minimum) cost of MST = " + finalCost);
    }


    public static void createGraph1(int flights[][], ArrayList<Edge>graph[]) {
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        for(int i=0; i<flights.length; i++) {
            int src = flights[i][0];
            int dest = flights[i][1];
            int wt = flights[i][2];

            Edge e = new Edge(src, dest, wt);

            graph[src].add(e);
        }
    }
    static class Info {
        int v;
        int cost;
        int stops;

        public Info(int v, int c, int s) {
            this.v = v;
            this.cost = c;
            this.stops = s;
        }
    }
    public static int cheapestFlights(int n, int flights[][], int src, int dest, int k) {
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[n];
        createGraph1(flights, graph);
        
        int dist[] = new int[n];
        for(int i=0; i<n; i++) {
            if( i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        Queue<Info>q = new LinkedList<>();
        q.add(new Info(src, 0, 0));
        while(!q.isEmpty()) {
            Info curr = q.remove();
            if(curr.stops > k) {
                break;
            }

            for(int i=0; i<graph[curr.v].size(); i++) {
                Edge e = graph[curr.v].get(i);

                int u = e.src;
                int v = e.dest;
                int wt = e.wt;

                if(curr.cost + wt < dist[v] && curr.stops <= k) {   //here is the catch (we do not use dist[u]+wt < dist[v])
                    dist[v] = curr.cost + wt;
                    q.add(new Info(v, dist[v], curr.stops + 1));
                }
            }
        }
        if(dist[dest] == Integer.MAX_VALUE) {
            return -1;
        } else {
            return dist[dest];
        }
    }


    static class Edge1 implements Comparable<Edge1> {
        int dest;
        int cost;

        public Edge1(int d, int c) {
            this.dest = d;
            this.cost = c;
        }

        @Override
        public int compareTo(Edge1 e2) {
            return this.cost - e2.cost;   //sort in ascending order
        }
    }
    public static int connectCities(int cities[][]) {
        PriorityQueue<Edge1> pq = new PriorityQueue<>();
        boolean vis[] = new boolean[cities.length];

        pq.add(new Edge1(0, 0));
        int finalCost = 0;

        while(!pq.isEmpty()) {
            Edge1 curr = pq.remove();
            if(!vis[curr.dest]) {
                vis[curr.dest] = true;
                finalCost += curr.cost;

                for(int i=0; i<cities[curr.dest].length; i++) {
                    if(cities[curr.dest][i] != 0) {
                        pq.add(new Edge1(i, cities[curr.dest][i]));
                    }
                }
            }
        }

        return finalCost;
    }

    public static void main(String args[]) {
        System.out.println("Hello Graphs part 3");



        //(BellmanFord Algorithm) shortest paths from the src to all vertices( for negative edges also)
        // int V = 5;                                             
        // @SuppressWarnings("unchecked")
        // ArrayList<Edge>[] graph = new ArrayList[V];
        // createGraph(graph);
        // //     1<-------- 4
        // //  2/^|    -1    ^
        // //  0  |-4        |4
        // //  4\ |(1>2)     |
        // //(0>2)2--------->3
        // //          2

        // int src = 0;
        // bellmanFord(graph, src);    //output :- 0 2 -2 0 4






        //Prim's Algorithm--->based on the concept of MST(Minimum Spanning Tree)
        // int V = 4;                                             
        // @SuppressWarnings("unchecked")
        // ArrayList<Edge>[] graph = new ArrayList[V];
        // createGraph(graph);
        // //       15
        // //  0----------2
        // //  | \        |
        // //10|   \30    |50
        // //  |      \   |
        // //  |        \ |
        // //  1----------3
        // //      40
        // prims(graph);   //print the minimum possible total edge weight   ||  output :-55





        //Q-(cheapest flights within k stops)  leetCode :- 787
        /*There are n cities connected by some number of flights. You are given an array flights where 
        flights[i] = [from, to, price] indicates that there is a flight.
        You are also given three integers src, dst, and k, return the cheapest price from src to dst with at most k stops.
        If there is no such route, return -1.*/
        int flights[][] = {{0, 1, 10},
                           {0, 4, 100},
                           {1, 2, 20},
                           {2, 3, 10},
                           {4, 3, 200}};
        // int src = 0, dest = 3, k = 2;

        // int n = 5;                                             
        // //    100
        // // 0------>4
        // // |        \200
        // // |10       \(4>3)
        // // |          3
        // // |         ^ 
        // // |(0>1)   /10
        // // 1------>2
        // //    20
        // System.out.println(cheapestFlights(n, flights, src, dest, k));    || ans = 40 





        //Q-(connecting cities with minimum cost) find the minimum cost for connecting all cities on the map.(application of MST)
        int cities[][] = {{0, 1, 2, 3, 4},
                          {1, 0, 5, 0, 7},
                          {2, 5, 0, 6, 0},
                          {3, 0, 6, 0, 0},
                          {4, 7, 0, 0, 0}};
        System.out.println(connectCities(cities));         //ans = 10           




    }
}