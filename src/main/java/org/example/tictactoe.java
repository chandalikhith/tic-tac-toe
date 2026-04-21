public class tictactoe {
    public static void main(String[] args) {

        // 2D array to represent the board
        char[][] board = new char[3][3];

        // Initialization: fill board with '-'
        for (int i = 0; i < 3; i++) {          // rows
            for (int j = 0; j < 3; j++) {      // columns
                board[i][j] = '-';
            }
        }

        // Display the board
        System.out.println("Tic-Tac-Toe Board:\n");
        for (int i = 0; i < 3; i++) {          // rows
            for (int j = 0; j < 3; j++) {      // columns
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}