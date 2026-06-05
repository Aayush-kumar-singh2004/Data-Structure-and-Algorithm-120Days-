// import java.util.*;

// public class Graphs{
//     static class Edge{
//         int src; //Source
//         int dest; // Destination
//         int wt; //Weight

//         public Edge( int s, int d, int w){
//             this.src = s;
//             this.dest = d;
//             this.wt = w;
//         }
//     }

//     //Create Graph
//     static void createGraph(ArrayList<Edge> graph[]){
//           for( int i=0; i < graph.length; i++){
//         graph[i] = new ArrayList<>(); // create new arry for edge;        
//       }

//       //0-vertex
//       graph[0].add(new Edge(0, 1, 1));
//        graph[0].add(new Edge(0, 2, 1));

//         //1-vertex
//       graph[1].add(new Edge(1, 0, 1));
//       graph[1].add(new Edge(1, 3, 1));

//         //2-vertex
//       graph[2].add(new Edge(2, 0, 1));
//       graph[2].add(new Edge(2, 4, 1));

//         //3-vertex
//       graph[3].add(new Edge(3, 1, 1));
//       graph[3].add(new Edge(3, 4, 1));
//       graph[3].add(new Edge(3, 5, 1));

//         //4-vertex
//       graph[4].add(new Edge(4, 2, 1));
//       graph[4].add(new Edge(4, 3, 1));
//       graph[4].add(new Edge(4, 5, 1));

//       graph[5].add(new Edge(5, 3, 1));
//       graph[5].add(new Edge(5, 4, 1));
//       graph[5].add(new Edge(5, 6, 1));

//       graph[6].add(new Edge(6, 5, 1));

//     }

//     //create recursion function for has Path

//     public static boolean hasPath( ArrayList<Edge> []graph, int src, int dest, boolean vis[]){
//         if(src == dest){
//             return true;
//         }
//         vis[src] = true;

//         //find neighbour
//         for(int i=0; i<graph[src].size(); i++){
//             Edge e = graph[src].get(i);
//             //e.dest = neighbour
//             if(!vis[e.dest] && hasPath(graph, e.dest, dest, vis)){
//                 return true;
//             }
//         }
//         return false;
//     }
//     //

//     public static void main(String args[]){      

//         /*
//             1-------3\
//            /        |  \
//           /         |   5
//         0           |  /  \
//          \          |/     \
//           \2--------4       6 

//         */
//         int V = 7;
//         ArrayList<Edge> []graph = new ArrayList[V];
//         createGraph(graph);

//         System.out.println(hasPath(graph, 0, 5, new boolean[V]));
            
//     }
// }


import java.util.*;

// Main class
public class Graphs {

    // Edge class
    // Stores information about one edge
    static class Edge {

        int src;   // source vertex
        int dest;  // destination vertex
        int wt;    // weight of edge

        // Constructor
        public Edge(int s, int d, int w) {

            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    // Function to create graph
    static void createGraph(ArrayList<Edge>[] graph) {

        // Initialize every index with empty ArrayList
        // Because each vertex stores its neighbours
        for (int i = 0; i < graph.length; i++) {

            graph[i] = new ArrayList<>();
        }

        // ----------- GRAPH CREATION -----------

        // Vertex 0 connections
        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        // Vertex 1 connections
        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        // Vertex 2 connections
        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        // Vertex 3 connections
        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        // Vertex 4 connections
        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        // Vertex 5 connections
        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        // Vertex 6 connections
        graph[6].add(new Edge(6, 5, 1));
    }

    // DFS function to check whether path exists or not
    public static boolean hasPath(ArrayList<Edge>[] graph,
                                  int src,
                                  int dest,
                                  boolean[] vis) {

        // -------- BASE CASE --------
        // If source becomes destination
        // Path is found
        if (src == dest) {
            return true;
        }

        // Mark current node as visited
        // So we do not visit again
        vis[src] = true;

        // Traverse all neighbours of current vertex
        /*
        //find neighbour
//         for(int i=0; i<graph[src].size(); i++){
//             Edge e = graph[src].get(i);
//             //e.dest = neighbour
//             if(!vis[e.dest] && hasPath(graph, e.dest, dest, vis)){
//                 return true;
//             }
//         }
//         return false;
        */
        for (int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i); // Get edge object

            // Check neighbour is not visited
            if (!vis[e.dest]) {
                // Recursive DFS call
                // Go to neighbour node
                boolean foundPath =
                        hasPath(graph, e.dest, dest, vis);
                // If path found
                if (foundPath) {
                    return true;
                }
            }
        }

        // No path found
        return false;
    }

    // Main function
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

        // Total number of vertices
        int V = 7;

        // Create graph array
        // Each index stores neighbours
        ArrayList<Edge>[] graph = new ArrayList[V];

        // Create graph
        createGraph(graph);

        // Visited array
        // Initially all values are false
        boolean[] vis = new boolean[V];

        // Check path from 0 to 6
        boolean ans = hasPath(graph, 0, 6, vis);

        // Print result
        System.out.println(ans);
    }
}