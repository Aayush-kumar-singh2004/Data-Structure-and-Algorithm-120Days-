 import java.util.*;

public class Graphs {
    // Edge class
    static class Edge {
        int src;   // source vertex
        int dest;  // destination vertex
        // Constructor
        public Edge(int s, int d) {

            this.src = s;
            this.dest = d;

        }
    }

    // Function to create graph
    static void createGraph(ArrayList<Edge>[] graph) {

        // Initialize every ArrayList
        for (int i = 0; i < graph.length; i++) {

            graph[i] = new ArrayList<>();
        }

        // Vertex 0
        //graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));

        // Vertex 1
        //graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));

        // Vertex 2
        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));

        // Vertex 3
        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 4));
       

        // Vertex 4
        graph[4].add(new Edge(4, 3));
      
    }

    
    public static void main(String args[]) {

        
        int V = 7;

        // Create graph array
        ArrayList<Edge>[] graph = new ArrayList[V];

        // Build graph
        createGraph(graph);

    }
}
//
