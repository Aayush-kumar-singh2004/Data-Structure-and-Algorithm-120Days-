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

        // Initialize ArrayLists
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // Graph creation

        // Vertex 0
        graph[0].add(new Edge(0, 2));

        // Vertex 1
        graph[1].add(new Edge(1, 0));

        // Vertex 2
        graph[2].add(new Edge(2, 3));

        // Vertex 3
        graph[3].add(new Edge(3, 0));
    }

    // Main DFS Function
    public static boolean isCycle(ArrayList<Edge>[] graph) {

        boolean vis[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];

        // Visit all vertices
        for (int i = 0; i < graph.length; i++) {

            if (!vis[i]) {

                // Corrected function call
                if (isCycleUtil(graph, i, vis, stack)) {
                    return true;
                }
            }
        }

        return false;
    }

    // Helper DFS Function
    public static boolean isCycleUtil(ArrayList<Edge>[] graph,
                                      int curr,
                                      boolean vis[],
                                      boolean stack[]) {

        vis[curr] = true;
        stack[curr] = true;

        // Visit neighbors
        for (int i = 0; i < graph[curr].size(); i++) {

            Edge e = graph[curr].get(i);

            // Case 1 -> node already exists in recursion stack
            if (stack[e.dest]) {
                return true;
            }

            // Case 2 -> visit unvisited neighbor
            if (!vis[e.dest] &&
                isCycleUtil(graph, e.dest, vis, stack)) {

                return true;
            }
        }

        // Remove current node from stack
        stack[curr] = false;

        return false;
    }

    public static void main(String args[]) {
        int V = 7;
        // Create graph
        ArrayList<Edge>[] graph = new ArrayList[V];

        // Build graph
        createGraph(graph);

        // Detect cycle
        System.out.println(isCycle(graph));
    }
}