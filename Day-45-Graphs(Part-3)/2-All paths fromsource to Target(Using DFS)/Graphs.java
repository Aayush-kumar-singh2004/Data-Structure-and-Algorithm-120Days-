import java.util.*;

public class Graphs {

    // Edge class
    static class Edge {

        int src;
        int dest;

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
        graph[0].add(new Edge(0, 3));

        // Vertex 2
        graph[2].add(new Edge(2, 3));

        // Vertex 3
        graph[3].add(new Edge(3, 1));

        // Vertex 4
        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));

        // Vertex 5
        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }

    // Print All Paths using DFS
    public static void printPathAll(ArrayList<Edge>[] graph,
                                    int src,
                                    int dest,
                                    String path) {

        // Base Case
        if (src == dest) {

            System.out.println(path + dest);
            return;
        }

        // Visit neighbours
        for (int i = 0; i < graph[src].size(); i++) {

            Edge e = graph[src].get(i);

            printPathAll(graph,
                         e.dest,
                         dest,
                         path + src);
        }
    }

    public static void main(String args[]) {

        int V = 6;

        // Create graph array
        ArrayList<Edge>[] graph = new ArrayList[V];

        // Build graph
        createGraph(graph);

        int src = 5;
        int dest = 1;

        printPathAll(graph, src, dest, "");
    }
}