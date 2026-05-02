public class TicTacToe {
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        // Test: Fill board manually to simulate a draw
        // (Assuming all spots are filled with something other than '-')
        System.out.println("Is the game a draw? " + isDraw());
    }

    /**
     * UC10: Traverses the board to check for any remaining empty cells.
     * @return true if board is full (Draw), false if empty cells exist.
     */
    static boolean isDraw() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                // If we find an empty cell, it's NOT a draw yet
                if (board[r][c] == '-') {
                    return false;
                }
            }
        }
        // If we checked every cell and found no '-', it's a draw
        return true;
    }
}