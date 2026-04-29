public class TicTacToe {
    static boolean isGameRunning = true;

    public static void main(String[] args) {
        char[][] board = new char[3][3];
        initializeBoard(board);
        tossToStart();

        // UC8: The Main Game Loop
        while (isGameRunning) {
            displayBoard(board);
            System.out.println("\nIt's " + currentPlayer + "'s turn.");

            if (currentPlayer.equals("User")) {
                int slot = getUserInput();
                // Ensure move is valid (UC5)
                while (!isValidMove(board, slot)) {
                    System.out.println("Invalid move, try again.");
                    slot = getUserInput();
                }
                placeMove(board, slot, playerSymbol);
            } else {
                computerMove(board); // From UC7
            }

            // Check for Win or Draw
            if (checkWin(board)) {
                displayBoard(board);
                System.out.println("Congratulations! " + currentPlayer + " wins!");
                isGameRunning = false;
            } else if (isBoardFull(board)) {
                displayBoard(board);
                System.out.println("It's a draw!");
                isGameRunning = false;
            } else {
                // UC8: Switch turn if game continues
                switchTurn();
            }
        }
    }

    // UC8: Turn Switching Logic
    public static void switchTurn() {
        if (currentPlayer.equals("User")) {
            currentPlayer = "Computer";
        } else {
            currentPlayer = "User";
        }
    }

    // UC8: Placeholder for Full Board Check
    public static boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') return false;
            }
        }
        return true;
    }

    // Note: checkWin(board) logic will be detailed in UC9
}