public class TicTacToe {

    // UC9: Method to check if the current player has won
    public static boolean checkWin(char[][] board) {
        // Check Rows and Columns using a single loop
        for (int i = 0; i < 3; i++) {
            // Check Row i: [i][0], [i][1], [i][2]
            if (board[i][0] != '-' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return true;
            }
            // Check Column i: [0][i], [1][i], [2][i]
            if (board[0][i] != '-' && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return true;
            }
        }

        // Check Diagonal 1: [0][0], [1][1], [2][2]
        if (board[0][0] != '-' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return true;
        }

        // Check Diagonal 2: [0][2], [1][1], [2][0]
        if (board[0][2] != '-' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return true;
        }

        return false; // No winner found yet
    }
}