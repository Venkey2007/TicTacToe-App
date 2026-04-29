public class UC5_ValidateUserMove {

    public static boolean validateMove(char[][] board, int row, int col) {

        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        if (board[row][col] != ' ') {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        char[][] board = {
            {'X', ' ', 'O'},
            {' ', 'X', ' '},
            {'O', ' ', ' '}
        };

        int row = 1;
        int col = 0;

        if (validateMove(board, row, col)) {
            System.out.println("Valid Move");
        } else {
            System.out.println("Invalid Move");
        }
    }
}

