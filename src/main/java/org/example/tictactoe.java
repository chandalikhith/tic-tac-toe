import java.util.Scanner;

public class GameInputHandler {

    /**
     * Prompts the user to enter a slot number and validates the input.
     * * @param scanner The shared Scanner object for reading input.
     * @return A validated integer between 1 and 9.
     */
    public static int getSlotChoice(Scanner scanner) {
        int slot = -1;
        boolean isValid = false;

        while (!isValid) {
            System.out.print("Enter your slot choice (1-9): ");

            // Check if the input is an integer
            if (scanner.hasNextInt()) {
                slot = scanner.nextInt();

                // Validate the range
                if (slot >= 1 && slot <= 9) {
                    isValid = true;
                } else {
                    System.out.println("Error: Please choose a number between 1 and 9.");
                }
            } else {
                // Clear the invalid input from the buffer
                System.out.println("Error: Invalid input. Please enter a numeric value.");
                scanner.next();
            }
        }
        return slot;
    }

    public static void main(String[] args) {
        // Usage example:
        Scanner scanner = new Scanner(System.in);
        int chosenSlot = getSlotChoice(scanner);

        System.out.println("Slot " + chosenSlot + " recorded successfully.");

        // Close scanner when application finishes
        scanner.close();
    }
}