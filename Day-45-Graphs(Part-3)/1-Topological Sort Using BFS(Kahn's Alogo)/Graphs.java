import java.util.*;

public class Graphs {

    // Ed class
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

    // Helper function
    public static void calcIndeg(ArrayList<Edge> graph[], int indeg[]) {

        for (int i = 0; i < graph.length; i++) {

            int v = i;

            for (int j = 0; j < graph[v].size(); j++) {

                Edge e = graph[v].get(j);

                indeg[e.dest]++;
            }
        }
    }

    // Main Topological Sort Function
    public static void topSort(ArrayList<Edge> graph[]) {

        int indeg[] = new int[graph.length];

        calcIndeg(graph, indeg);

        Queue<Integer> q = new LinkedList<>();

        // Add all vertices with indegree 0
        for (int i = 0; i < indeg.length; i++) {

            if (indeg[i] == 0) {
                q.add(i);
            }
        }

        // BFS
        while (!q.isEmpty()) {

            int curr = q.remove();

            System.out.print(curr + " ");

            for (int i = 0; i < graph[curr].size(); i++) {

                Edge e = graph[curr].get(i);

                indeg[e.dest]--;

                if (indeg[e.dest] == 0) {
                    q.add(e.dest);
                }
            }
        }

        System.out.println();
    }

    public static void main(String args[]) {

        int V = 6;

        // Create graph array
        ArrayList<Edge>[] graph = new ArrayList[V];

        // Build graph
        createGraph(graph);

        topSort(graph);
    }
}