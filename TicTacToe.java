import java.util.Scanner;

/**
 * TicTacToe
 * UC6 updates the game state by placing the player's symbol.
 */
public class TicTacToe {

    // Initialize 3x3 board with hyphens
    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    public static void main(String[] args) {
        // Example: Place 'X' at Row 0, Col 0
        System.out.println("Placing 'X' at (0,0)...");
        placeMove(0, 0, 'X');
        
        // Print the cell to verify
        System.out.println("Board at [0][0] now contains: " + board[0][0]);
    }

    /**
     * Updates the board array at the specific coordinates.
     */
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}