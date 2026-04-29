public class TicTacToe {
    // ... existing variables (board, symbols, etc.) ...

    public static void main(String[] args) {
        char[][] board = new char[3][3];
        initializeBoard(board);

        // Example of a game loop snippet
        boolean moveMade = false;
        while (!moveMade) {
            int slot = getUserInput();

            // UC5: Validate the move before placing it
            if (isValidMove(board, slot)) {
                placeMove(board, slot, playerSymbol);
                moveMade = true;
            } else {
                System.out.println("Invalid move! Slot " + slot + " is out of bounds or already taken.");
            }
        }
        displayBoard(board);
    }

    // UC5: The Validation Method
    public static boolean isValidMove(char[][] board, int slot) {
        // 1. Check if slot is within the 1-9 range
        if (slot < 1 || slot > 9) {
            return false;
        }

        // Convert slot to indices to check the actual board
        int index = slot - 1;
        int row = index / 3;
        int col = index % 3;

        // 2. Check if the cell is empty (contains '-')
        return board[row][col] == '-';
    }

    // ... placeMove and other methods ...
}