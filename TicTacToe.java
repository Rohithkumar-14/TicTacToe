public class TicTacToe {
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        // Test: Fill the top row with 'X'
        board[0][0] = 'X'; board[0][1] = 'X'; board[0][2] = 'X';
        System.out.println("Has 'X' won? " + hasWon('X'));
    }

    /**
     * UC9: Checks all possible winning patterns for the given symbol.
     */
    static boolean hasWon(char symbol) {
        // 1. Check Rows and Columns using a loop
        for (int i = 0; i < 3; i++) {
            // Horizontal check
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true;
            }
            // Vertical check
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) {
                return true;
            }
        }

        // 2. Check Diagonals
        // Main diagonal (top-left to bottom-right)
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }
        // Anti-diagonal (top-right to bottom-left)
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }

        return false;
    }
}