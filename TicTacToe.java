public class TicTacToe {
    
    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    public static void main(String[] args) {
        // Testing Row 1, Col 1 (The center of the board)
        System.out.println("Is move (1,1) valid? " + isValidMove(1, 1));
    }

    
    static boolean isValidMove(int row, int col) {
        
        if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {
            
            return board[row][col] == '-';
        }
        
        
        return false;
    }
}