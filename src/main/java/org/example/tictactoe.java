import java.util.Random;

public class TicTacToe {
    // Game State Variables
    static char playerSymbol;
    static char computerSymbol;
    static String currentPlayer;

    public static void main(String[] args) {
        char[][] board = new char[3][3];
        initializeBoard(board);

        // UC2: Perform Toss
        tossToStart();

        System.out.println("Toss result: " + currentPlayer + " starts first.");
        System.out.println("User Symbol: " + playerSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }

    public static void tossToStart() {
        Random random = new Random();
        // Generates 0 or 1
        int toss = random.nextInt(2);

        if (toss == 0) {
            currentPlayer = "User";
            playerSymbol = 'X';
            computerSymbol = 'O';
        } else {
            currentPlayer = "Computer";
            computerSymbol = 'X';
            playerSymbol = 'O';
        }
    }

    public static void initializeBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }
}