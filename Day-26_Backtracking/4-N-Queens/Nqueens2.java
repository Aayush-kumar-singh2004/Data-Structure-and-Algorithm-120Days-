public class Nqueens2{

    public static void nQueens(char chessBoard[][], int row) {
        int n = chessBoard.length;

        // Base case: if all rows are filled
        if (row == n) {
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    System.out.print(chessBoard[r][c] + " ");
                }
                System.out.println();
            }
            System.out.println();
            return;
        }

        // Try placing queen in every column of current row
        for (int col = 0; col < n; col++) {
            if (isSafe(chessBoard, row, col)) {

                chessBoard[row][col] = 'Q';   // place queen

                nQueens(chessBoard, row + 1); // move to next row

                chessBoard[row][col] = 'X';   // backtracking
            }
        }
    }

    public static boolean isSafe(char chessBoard[][], int row, int col) {
        int n = chessBoard.length;

        // 🔹 Check entire column
        for (int r = 0; r < n; r++) {
            if (chessBoard[r][col] == 'Q') {
                return false;
            }
        }

        // 🔹 Check North-East diagonal
        int r = row;
        int c = col;
        while (r >= 0 && c < n) {
            if (chessBoard[r][c] == 'Q') {
                return false;
            }
            r--;
            c++;
        }

        // 🔹 Check South-East diagonal
        r = row;
        c = col;
        while (r < n && c < n) {
            if (chessBoard[r][c] == 'Q') {
                return false;
            }
            r++;
            c++;
        }

        // 🔹 Check South-West diagonal
        r = row;
        c = col;
        while (r < n && c >= 0) {
            if (chessBoard[r][c] == 'Q') {
                return false;
            }
            r++;
            c--;
        }

        // 🔹 Check North-West diagonal
        r = row;
        c = col;
        while (r >= 0 && c >= 0) {
            if (chessBoard[r][c] == 'Q') {
                return false;
            }
            r--;
            c--;
        }

        return true;
    }

    public static void main(String args[]) {
        int n = 4;

        char chessBoard[][] = new char[n][n];

        // Initialize board
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                chessBoard[row][col] = 'X';
            }
        }

        nQueens(chessBoard, 0);
    }
}
