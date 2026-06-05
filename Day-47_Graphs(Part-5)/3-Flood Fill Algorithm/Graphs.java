import java.util.*;

public class Graphs {

    // DFS Function
    public static void helper(int image[][],
                              int sr,
                              int sc,
                              int color,
                              boolean vis[][],
                              int orgCol) {

        // Boundary Conditions
        if (sr < 0 || sc < 0
            || sr >= image.length
            || sc >= image[0].length
            || vis[sr][sc]
            || image[sr][sc] != orgCol) {

            return;
        }

        // Mark visited
        vis[sr][sc] = true;

        // Change color
        image[sr][sc] = color;

        // Left
        helper(image,
               sr,
               sc - 1,
               color,
               vis,
               orgCol);

        // Right
        helper(image,
               sr,
               sc + 1,
               color,
               vis,
               orgCol);

        // Up
        helper(image,
               sr - 1,
               sc,
               color,
               vis,
               orgCol);

        // Down
        helper(image,
               sr + 1,
               sc,
               color,
               vis,
               orgCol);
    }

    // Flood Fill Function
    public static int[][] floodFill(int image[][],
                                    int sr,
                                    int sc,
                                    int color) {

        boolean vis[][] =
            new boolean[image.length][image[0].length];

        helper(image,
               sr,
               sc,
               color,
               vis,
               image[sr][sc]);

        return image;
    }

    public static void main(String args[]) {

        int image[][] = {
            {1,1,1},
            {1,1,0},
            {1,0,1}
        };

        int sr = 1;
        int sc = 1;
        int color = 2;

        int ans[][] = floodFill(image,
                                sr,
                                sc,
                                color);

        // Print Answer
        for (int i = 0; i < ans.length; i++) {

            for (int j = 0; j < ans[0].length; j++) {

                System.out.print(ans[i][j] + " ");
            }

            System.out.println();
        }
    }
}