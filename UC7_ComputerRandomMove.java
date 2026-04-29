import java.util.Random;

public class UC7_ComputerRandomMove {

    public static void computerMove(char[][] board) {
        Random random = new Random();

        while (true) {
            int slot = random.nextInt(9) + 1; // 1 to 9

            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            if (board[row][col] == ' ') {
                board[row][col] = 'O';
                System.out.println("Computer placed O at slot: " + slot);
                break;
            }
        }
    }

    public static void displayBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        char[][] board = {
            {'X', ' ', 'O'},
            {' ', 'X', ' '},
            {' ', ' ', ' '}
        };

        computerMove(board);

        System.out.println("Updated Board:");
        displayBoard(board);
    }
}

