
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
        graph[0].add(new Edge(0, 1, 10));
        graph[0].add(new Edge(0, 2, 15));
         graph[0].add(new Edge(0, 3, 30));

        // Vertex 1
        graph[1].add(new Edge(1, 0, 10));
        graph[1].add(new Edge(1, 3, 40));

        // Vertex 2
        graph[2].add(new Edge(2, 0, 15));
        graph[2].add(new Edge(2, 3, 50));

        // Vertex 3
        graph[3].add(new Edge(3, 1, 40));
         graph[3].add(new Edge(3, 2, 50));

        
    }

    //
    static class Pair implements Comparable<Pair>{
        int v;
        int cost;

        public Pair(int v, int cost){
            this.v = v;
            this.cost = cost;
        }

        @Override
        public int compareTo(Pair p2){
            return this.cost - p2.cost; // parh based sorting forming pairs
        }
    }

    public static void prims(ArrayList<Edge>[] graph){
       boolean vis[] = new boolean[graph.length];
       PriorityQueue<Pair> pq = new PriorityQueue<>();
       pq.add(new Pair(0, 0));
       int finalCost = 0;//MST cost/total in weight

       //jab tk pq khali na ho ja
       while(!pq.isEmpty()){
        Pair curr = pq.remove();
        if(!vis[curr.v]){
            vis[curr.v] = true;
            finalCost += curr.cost;
            
            
            for( int i = 0; i < graph[curr.v].size(); i++){
                Edge e = graph[curr.v].get(i);
                pq.add(new Pair(e.dest, e.wt));
            }
        }
       }
       System.err.println("Final(min) cost of MST= " +finalCost );
    }
    public static void main(String args[]) {

        int V = 5;

        // Create graph array
        ArrayList<Edge>[] graph = new ArrayList[V];

        // Build graph
        createGraph(graph);

        // call
       prims(graph);
    
    }
}
//
