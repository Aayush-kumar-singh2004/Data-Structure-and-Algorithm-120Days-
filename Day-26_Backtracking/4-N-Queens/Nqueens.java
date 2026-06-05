/*
Right now we are placing a Queen in every column without checking if it is safe.
This means:
Queens will attack each other.
This is NOT a valid N-Queens solution.
It just prints all possible combinations.
*/
public class Nqueens{
    //function
    public static void nQueens(char board[][], int row){
        //base case
        if(row == board.length){
            printBoard(board);
            return;
        }
        //column
        for( int j=0; j<board.length; j++){
            board[row][j] = 'Q';
            nQueens(board, row+1); //function call
            board[row][j] = 'x'; //backtracking step
        }
    }
    //print function
    public static void printBoard(char board[][]){
          System.out.println("-------------------chess board----------------");
        for(int i=0; i<board.length; i++){
            for(int j=0; j<board.length; j++){
                System.out.print(board[i][j]+ " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n = 4;
        char board[][] = new char[n][n];

        //initialize
        for (int i=0; i<n; i++) {
            for(int j=0; j<n; j++){
                board[i][j] = 'x';
            }
        }
        nQueens(board, 0);
    }
}