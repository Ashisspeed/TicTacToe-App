import java.util.Random;

public class TicTacToe {
    static char computerSymbol;
    static Random random = new Random();

    public static void main(String[] args) {
        char[][] board = new char[3][3];
        initializeBoard(board);

        // Assume it's the computer's turn
        computerMove(board);

        displayBoard(board);
    }

    // UC7: Computer's Random Move Logic
    public static void computerMove(char[][] board) {
        int computerSlot;
        boolean moved = false;

        System.out.println("Computer is thinking...");

        // Loop until a valid (empty) slot is found
        do {
            // nextInt(9) gives 0-8, so we add 1 to get 1-9
            computerSlot = random.nextInt(9) + 1;

            if (isValidMove(board, computerSlot)) {
                placeMove(board, computerSlot, computerSymbol);
                moved = true;
            }
            // If isValidMove is false, the loop runs again
        } while (!moved);
    }

    // Reuse UC5 logic
    public static boolean isValidMove(char[][] board, int slot) {
        if (slot < 1 || slot > 9) return false;
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return board[row][col] == '-';
    }

    // Reuse UC6 logic
    public static void placeMove(char[][] board, int slot, char symbol) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        board[row][col] = symbol;
        System.out.println("Computer placed " + symbol + " in slot " + slot);
    }

    // ... other methods ...
}