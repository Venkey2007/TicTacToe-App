import java.util.Scanner;

public class UC3_UserSlotInput {

    public static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter slot number (1-9): ");
        int slot = scanner.nextInt();

        return slot;
    }

    public static void main(String[] args) {
        int selectedSlot = getUserSlot();

        System.out.println("You selected slot: " + selectedSlot);
    }
}