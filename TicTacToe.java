import java.util.Random;

public class TicTacToe {
    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };
    static char computerSymbol = 'O';

    public static void main(String[] args) {
        computerMove();
    }

    /**
     * UC7: Generates random slot values until a valid move is found,
     * then places the computer symbol on the board.
     */
    static void computerMove() {
        Random random = new Random();
        boolean moved = false;

        while (!moved) {
            // Generate random slot 1-9
            int slot = random.nextInt(9) + 1;
            
            // Reuse UC4 logic to get indices
            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            // Reuse UC5/UC6 logic
            if (board[row][col] == '-') {
                board[row][col] = computerSymbol;
                System.out.println("Computer placed " + computerSymbol + " at slot " + slot);
                moved = true; // Exit the loop
            }
        }
    }
}