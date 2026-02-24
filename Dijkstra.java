//the file is related to graphs2.java file
import java.util.*;


public class Dijkstra {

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


    public static void createGraph(ArrayList<Edge>[]graph) {   //print all paths form source to destination(Directed graph)
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        //    1------->3
        //  ^/|   7   ^|\1
        // 2/ |        | \3>5
        // 0  |1      2|  5
       //  4\ |        | /^
       //    \|1>2     |/5
       //(0>2)2------->4
        //        3
        
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 2, 1));
        graph[1].add(new Edge(1, 3, 7));

        graph[2].add(new Edge(2, 4, 3));

        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 3, 2));
        graph[4].add(new Edge(4, 5, 5));
    }

    static class Pair implements Comparable<Pair> {
        int n;   //node(vertex)
        int path;

        public Pair(int n, int path) {
            this.n = n;
            this.path = path;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.path - p2.path;  //path based sorting for my pairs  (ascending order)
        }
    }

    public static void dijkstraAlgorithm(ArrayList<Edge>[] graph, int src) {   //TC = O(V + E log(V))
        int dist[] = new int[graph.length];   //dist[i]--> dist from src to i
        for(int i=0; i<graph.length; i++) {
            if(i != src) {
                dist[i] = Integer.MAX_VALUE;   //+infinity
            }
        }

        boolean vis[] = new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(src, 0));

        while(!pq.isEmpty()) {          //loop
            Pair curr = pq.remove();
            
            if(!vis[curr.n]) {
                vis[curr.n] = true;

                for(int i=0; i<graph[curr.n].size(); i++) {     //neighbours
                    Edge e = graph[curr.n].get(i);

                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;

                    if(dist[u] + wt < dist[v]) {     //update dist from src to v
                        dist[v] = dist[u] + wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }
        } 
        for(int i=0; i<dist.length; i++) {   //print all shortest dist from src to all vertices
            System.out.println(dist[i]);
        }
        System.out.println();
    }

    public static void main(String args[]) {
        System.out.println("Hello Dijkstra's Algorithm");


        int V = 6;                       //Dijkstra's Algorithm(shortest path from the source to all vertices(weighted graph))
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[V];
        //    1------->3
        //  ^/|   7   ^|\1
        // 2/ |        | \3>5
        // 0  |1      2|  5
       //  4\ |        | /^
       //    \|1>2     |/5
       //(0>2)2------->4
        //        3
        createGraph(graph);
        int src = 0;
        dijkstraAlgorithm(graph, src);



    }
}