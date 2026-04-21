public class GridMapper {

    /**
     * Converts a slot number (1-9) to 2D array coordinates.
     * @param slot The input from the user (1-9).
     * @return An int array where index 0 is the row and index 1 is the column.
     */
    public static int[] getCoordinates(int slot) {
        // Adjust slot to 0-8 range
        int adjustedSlot = slot - 1;

        int row = adjustedSlot / 3;
        int col = adjustedSlot % 3;

        return new int[]{row, col};
    }

    public static void main(String[] args) {
        // Example Usage:
        int userChoice = 5; // User selects center slot
        int[] coords = getCoordinates(userChoice);

        System.out.println("Slot " + userChoice + " maps to: ["
                + coords[0] + "][" + coords[1] + "]");
    }
}