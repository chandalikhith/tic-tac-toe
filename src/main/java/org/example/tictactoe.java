import java.util.Random;

public class GameSetup {

    // Game State Variables
    private String player1Name;
    private String player2Name;
    private String currentPlayer;
    private char player1Symbol;
    private char player2Symbol;

    public GameSetup(String p1, String p2) {
        this.player1Name = p1;
        this.player2Name = p2;
    }

    /**
     * Performs the random toss, assigns symbols, and sets the starting player.
     */
    public void performInitialization() {
        System.out.println("Initiating toss...");

        // 1. Random Number Generation
        Random random = new Random();
        int tossResult = random.nextInt(2); // Generates 0 or 1

        // 2. Conditional Logic & State Assignment
        if (tossResult == 0) {
            // Player 1 wins the toss
            currentPlayer = player1Name;
            player1Symbol = 'X';
            player2Symbol = 'O';
            System.out.println("Result: " + player1Name + " won the toss.");
        } else {
            // Player 2 wins the toss
            currentPlayer = player2Name;
            player1Symbol = 'O';
            player2Symbol = 'X';
            System.out.println("Result: " + player2Name + " won the toss.");
        }

        displayGameStatus();
    }

    private void displayGameStatus() {
        System.out.println("-------------------------------------");
        System.out.println("Game Setup Complete:");
        System.out.println("Starting Player: " + currentPlayer);
        System.out.println(player1Name + " symbol: " + player1Symbol);
        System.out.println(player2Name + " symbol: " + player2Symbol);
        System.out.println("-------------------------------------");
    }

    // Getters to retrieve state for gameplay
    public String getCurrentPlayer() { return currentPlayer; }
    public char getPlayer1Symbol() { return player1Symbol; }
    public char getPlayer2Symbol() { return player2Symbol; }

    public static void main(String[] args) {
        // Simulation of the game system starting
        GameSetup game = new GameSetup("Alice", "Bob");
        game.performInitialization();
    }
}