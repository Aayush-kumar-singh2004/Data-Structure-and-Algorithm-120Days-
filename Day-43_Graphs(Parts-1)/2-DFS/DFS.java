
import java.util.*;

public class DFS {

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
        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        // Vertex 1
        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        // Vertex 2
        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        // Vertex 3
        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        // Vertex 4
        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        // Vertex 5
        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        // Vertex 6
        graph[6].add(new Edge(6, 5, 1));
    }

    // DFS Traversal Function
    public static void dfs(ArrayList<Edge>[] graph, int curr, boolean vis[]) {

        // Print current vertex
        System.out.print(curr + " ");

        // Mark visited
        vis[curr] = true;

        // Visit neighbours
        for (int i = 0; i < graph[curr].size(); i++) {

            // Get edge
            Edge e = graph[curr].get(i);

            // Visit neighbour if not visited
            if (!vis[e.dest]) {

                // Recursive DFS call
                dfs(graph, e.dest, vis);
            }
        }
    }

    public static void main(String args[]) {

        /*
                 1 -------- 3
                /           | \
               /            |  \
              0             |   5
               \            |  / \
                \           | /   \
                 2 -------- 4      6
         */
        int V = 7;

        // Create graph array
        ArrayList<Edge>[] graph = new ArrayList[V];

        // Build graph
        createGraph(graph);

        // DFS call
        dfs(graph, 0, new boolean[V]);
    }
}
//
