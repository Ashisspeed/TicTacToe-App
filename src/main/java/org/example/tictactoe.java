import java.util.Scanner;
import java.util.Random;

public class TicTacToe {
    static char playerSymbol;
    static char computerSymbol;
    static String currentPlayer;
    // Create a single scanner for the whole class
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        char[][] board = new char[3][3];
        initializeBoard(board);
        tossToStart();

        // UC3: Get user input if it's the user's turn
        if (currentPlayer.equals("User")) {
            int slot = getUserInput();
            System.out.println("You chose slot: " + slot);
        }
    }

    // UC3: Method to accept user input
    public static int getUserInput() {
        System.out.print("Enter a slot number (1-9) to place your move: ");
        int slot = scanner.nextInt();
        return slot;
    }

    public static void tossToStart() {
        Random random = new Random();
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