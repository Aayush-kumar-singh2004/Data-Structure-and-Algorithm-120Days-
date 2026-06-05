
public class Nqueens1 {

    // Recursive function to place queens
    public static void nQueens(char chessBoard[][], int row) {
        int n = chessBoard.length;

        // 🔹 Base Case: If all rows are filled, print solution
        if (row == n) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(chessBoard[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println();
            return;
        }

        // 🔹 Try placing queen in every column of current row
        for (int j = 0; j < n; j++) {
            if (isSafe(chessBoard, row, j)) {

                chessBoard[row][j] = 'Q';   // place queen

                nQueens(chessBoard, row + 1); // recursive call for next row

                chessBoard[row][j] = 'X';   // backtracking (remove queen)
            }
        }
    }

    // Function to check if placing queen is safe
    public static boolean isSafe(char chessBoard[][], int row, int col) {

        int n = chessBoard.length;

        // 🔹 Check entire row
        for (int j = 0; j < n; j++) {
            if (chessBoard[row][j] == 'Q') {
                return false;
            }
        }

        // 🔹 Check entire column
        for (int i = 0; i < n; i++) {
            if (chessBoard[i][col] == 'Q') {
                return false;
            }
        }

        // 🔹 Check North-East diagonal
        int i = row;
        int j = col;
        while (i >= 0 && j < n) {
            if (chessBoard[i][j] == 'Q') {
                return false;
            }
            i--;
            j++;
        }

        // 🔹 Check South-East diagonal
        i = row;
        j = col;
        while (i < n && j < n) {
            if (chessBoard[i][j] == 'Q') {
                return false;
            }
            i++;
            j++;
        }

        // 🔹 Check South-West diagonal
        i = row;
        j = col;
        while (i < n && j >= 0) {
            if (chessBoard[i][j] == 'Q') {
                return false;
            }
            i++;
            j--;
        }

        // 🔹 Check North-West diagonal
        i = row;
        j = col;
        while (i >= 0 && j >= 0) {
            if (chessBoard[i][j] == 'Q') {
                return false;
            }
            i--;
            j--;
        }

        // If no queen found in any direction → safe
        return true;
    }

    public static void main(String args[]) {

        int n = 4;

        char chessBoard[][] = new char[n][n];

        // 🔹 Initialize board with 'X'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                chessBoard[i][j] = 'X';
            }
        }

        nQueens(chessBoard, 0);
    }
}
