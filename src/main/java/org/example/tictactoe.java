public class TicTacToe {

    public static void main(String[] args) {
        char[][] board = new char[3][3];
        // ... game initialization ...

        // Inside the game loop (UC8)
        if (checkWin(board)) {
            System.out.println(currentPlayer + " wins!");
            isGameRunning = false;
        } else if (isDraw(board)) {
            // UC10: Detect the draw
            displayBoard(board);
            System.out.println("It's a draw! No more moves possible.");
            isGameRunning = false;
        } else {
            switchTurn();
        }
    }

    /**
     * UC10: Checks if the board is completely filled.
     * @param board The 3x3 game grid
     * @return true if no '-' is found, false otherwise
     */
    public static boolean isDraw(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // If any cell still has a hyphen, it's not a draw yet
                if (board[i][i] == '-') {
                    return false;
                }
            }
        }
        // If the loops finish without finding a '-', the board is full
        return true;
    }
}