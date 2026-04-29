public class UC4_SlotToBoardIndex {

    public static int[] convertSlotToIndex(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        return new int[]{row, col};
    }

    public static void main(String[] args) {
        int slot = 5; // Example input

        int[] index = convertSlotToIndex(slot);

        System.out.println("Slot: " + slot);
        System.out.println("Row Index: " + index[0]);
        System.out.println("Column Index: " + index[1]);
    }
}