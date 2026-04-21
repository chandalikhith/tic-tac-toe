public class MoveValidator {

    /**
     * Checks if a move is valid.
     * @param board The current 3x3 game board.
     * @param row The row index (0-2).
     * @param col The column index (0-2).
     * @return true if the move is valid and empty, false otherwise.
     */
    public static boolean isValidMove(char[][] board, int row, int col) {
        // 1. Boundary Checking (Are the indices within the 3x3 grid?)
        if (row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
            System.out.println("Error: Move out of bounds. Please choose between 0 and 2.");
            return false;
        }

        // 2. Occupancy Checking (Is the cell empty?)
        if (board[row][col] != ' ') {
            System.out.println("Error: This cell is already occupied. Try again.");
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        // Setup a mock board with a few moves
        char[][] board = {
                {'X', ' ', ' '},
                {' ', 'O', ' '},
                {' ', ' ', ' '}
        };

        // Test a valid move (Row 0, Col 1)
        System.out.println("Move (0, 1) valid? " + isValidMove(board, 0, 1));

        // Test an invalid move (Row 0, Col 0 - occupied by 'X')
        System.out.println("Move (0, 0) valid? " + isValidMove(board, 0, 0));

        // Test an out-of-bounds move
        System.out.println("Move (3, 3) valid? " + isValidMove(board, 3, 3));
    }
}