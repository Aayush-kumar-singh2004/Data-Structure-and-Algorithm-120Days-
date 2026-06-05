
import java.util.*;

public class Graphs {

    // Edge class
    static class Edge {

        int src;   // source vertex
        int dest;  // destination vertex
        int wt;    // edge weight

        // Constructor
        public Edge(int s, int d, int w) {

            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    // Function to create graph
    static void createGraph(ArrayList<Edge>[] graph) {

        // Initialize every ArrayList
        for (int i = 0; i < graph.length; i++) {

            graph[i] = new ArrayList<>();
        }

        // Vertex 0
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        // Vertex 1
        graph[1].add(new Edge(1, 3, 7));
        graph[1].add(new Edge(1, 2, 1));

        // Vertex 2
        graph[2].add(new Edge(2, 4, 3));

        // Vertex 3
        graph[3].add(new Edge(3, 5, 1));

        // Vertex 4
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 5));
    }

    //
    static class Pair implements Comparable<Pair>{
        int n;
        int path;

        public Pair(int n, int path){
            this.n = n;
            this.path = path;
        }

        @Override
        public int compareTo(Pair p2){
            return this.path - p2.path; // parh based sorting forming pairs
        }
    }

    public static void dijkstra(ArrayList<Edge>[] graph, int src){
        int dist[] = new int[graph.length];// dist[i] -> src to i
        
        for(int i=0; i< graph.length;i++){
            if(i != src){
                dist[i] = Integer.MAX_VALUE;
            }
        }
        

        boolean vis[] = new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        //loops on BFS
        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            if(!vis[curr.n]){
                vis[curr.n] = true;

                //neighbours
                for( int i=0; i < graph[curr.n].size(); i++){
                    Edge e = graph[curr.n].get(i);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;

                    if(dist[u] + wt < dist[v]){
                        dist[v] = dist[u] + wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }
        }

        //Print all source to vertices shortest path
        for( int i=0; i < dist.length; i++){
            System.out.print(dist[i]+ " ");
        }
           System.out.println();
    }
    public static void main(String args[]) {

        int V = 6;

        // Create graph array
        ArrayList<Edge>[] graph = new ArrayList[V];

        // Build graph
        createGraph(graph);

        // call
        int src =0;
        dijkstra(graph, src);
    
    }
}
//
