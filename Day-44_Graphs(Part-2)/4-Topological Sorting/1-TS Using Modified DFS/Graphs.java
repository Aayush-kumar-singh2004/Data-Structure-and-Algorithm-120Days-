import java.util.ArrayList;
import java.util.Stack;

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

        /*
        
0 ---- 1
|      |
|      |
2 ---- 3
        */
    }

    // Main DFS Function
    public static void topSort(ArrayList<Edge>[] graph) {

        boolean vis[] = new boolean[graph.length];

        Stack<Integer> s = new Stack<>();

        // Visit all vertices
        for (int i = 0; i < graph.length; i++) {

            if (!vis[i]) {
                topSortUtil(graph, i, vis, s);
            }
        }

        // Print stack
        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
    }

    // Helper DFS Function
    public static void topSortUtil(ArrayList<Edge>[] graph,
                                   int curr,
                                   boolean vis[],
                                   Stack<Integer> s) {

        vis[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {

            Edge e = graph[curr].get(i);

            if (!vis[e.dest]) {
                topSortUtil(graph, e.dest, vis, s);
            }
        }

        s.push(curr);
    }

    public static void main(String args[]) {

        int V = 6;

        // Create graph
        ArrayList<Edge>[] graph = new ArrayList[V];

        // Build graph
        createGraph(graph);

        // Topological Sort
        topSort(graph);
    }
}