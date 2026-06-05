import java.util.*;

public class Structure{
    static class Edge{
        int src; //Source
        int dest; // Destination
        int wt; //Weight

        public Edge( int s, int d, int w){
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    //Create Graph
    static void createGraph(ArrayList<Edge> graph[]){
          for( int i=0; i < graph.length; i++){
        graph[i] = new ArrayList<>(); // create new arry for edge;        
      }

      //0-vertex
      graph[0].add(new Edge(0, 1, 1));
       graph[0].add(new Edge(0, 2, 1));

        //1-vertex
      graph[1].add(new Edge(1, 0, 1));
      graph[1].add(new Edge(1, 3, 1));

        //2-vertex
      graph[2].add(new Edge(2, 0, 1));
      graph[2].add(new Edge(2, 4, 1));

        //3-vertex
      graph[3].add(new Edge(3, 1, 1));
      graph[3].add(new Edge(3, 4, 1));
      graph[3].add(new Edge(3, 5, 1));

        //4-vertex
      graph[4].add(new Edge(4, 2, 1));
      graph[4].add(new Edge(4, 3, 1));
      graph[4].add(new Edge(4, 5, 1));

      graph[5].add(new Edge(5, 3, 1));
      graph[5].add(new Edge(5, 4, 1));
      graph[5].add(new Edge(5, 6, 1));

      graph[6].add(new Edge(6, 5, 1));

    }

    // BFS main function
     public static void bfs(ArrayList<Edge>[] graph){
        boolean vis[] = new boolean[graph.length];
           for (int i = 0; i < graph.length; i++){
            if(!vis[i]){
                bfsUtil(graph, vis);
            }
           }
     }

  //helper BFS function 
    public static void bfsUtil(ArrayList<Edge>[] graph, boolean vis[]) {
        Queue<Integer> q = new LinkedList<>();
       // boolean vis[] = new boolean[graph.length];
        q.add(0);//source=0;

        while (!q.isEmpty()) {
            int curr = q.remove();
            //check  neighbour
            if (!vis[curr]) {
                System.out.print(curr + " ");
                vis[curr] = true;
                //find neighbor
                for (int i = 0; i < graph[curr].size(); i++) {
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
    }
     
    //DFS Main funnction
    public static void dfs(ArrayList<Edge>[] graph){
       boolean vis[] = new boolean[graph.length];
        for( int i=0; i < graph.length; i++){
          dfsUtil(graph, i, vis);
        }

    }
    //DFS Helper function
      public static void dfsUtil(ArrayList<Edge>[] graph, int curr, boolean vis[]){
        //vis
        System.out.print(curr + " ");
        vis[curr] = true;
        //visit for neighbor
        for( int i=0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]){
                dfsUtil(graph, e.dest, vis); //return
            }
        }
    }
    public static void main(String args[]){      

        /*
            1-------3\
           /        |  \
          /         |   5
        0           |  /  \
         \          |/     \
          \2--------4       6 

        */
        int V = 7;
        ArrayList<Edge> []graph = new ArrayList[V];
        createGraph(graph);
            
    }
}

